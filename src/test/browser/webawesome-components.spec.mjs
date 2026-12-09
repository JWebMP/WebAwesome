import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;
// Web Awesome is plain custom elements: no jw framework script (which needs jQuery) is involved. The browser asks for a
// favicon once the page settles; answer it so a real missing file is the only 404 that can fail a clean-load check.
const OPTIONS = { jwScript: false, extraRoutes: { '/favicon.ico': (req, res) => { res.writeHead(204); res.end(); return true; } } };
const FIXTURE = 'webawesome-components';

test.after(closeBrowser);

/** Opens the fixture and waits until every wa-* element is defined and has finished its first render. */
async function open(extra = {}) {
  const f = await openFixture(dir, FIXTURE, { ...OPTIONS, ...extra });
  await f.page.waitForFunction(() => {
    const els = [...document.querySelectorAll('*')].filter((e) => e.localName.startsWith('wa-'));
    return els.length > 0 && els.every((e) => customElements.get(e.localName));
  }, undefined, { timeout: 20000 });
  await f.page.evaluate(() => Promise.all([...document.querySelectorAll('*')].filter((e) => e.localName.startsWith('wa-')).map((e) => e.updateComplete)));
  return f;
}

/** Records the named events of an element in window.__log as "selector:event". */
async function record(page, selector, events) {
  await page.evaluate(([s, evs]) => {
    window.__log ??= [];
    const el = document.querySelector(s);
    for (const e of evs) el.addEventListener(e, () => window.__log.push(s + ':' + e));
  }, [selector, events]);
}
const log = (page) => page.evaluate(() => window.__log ?? []);

test('the page loads cleanly, every element is upgraded and the configurator assets are served', async () => {
  const f = await open();
  try {
    assertCleanLoad(f);
    const paths = f.site.requests.map((r) => r.path);
    assert.ok(paths.includes('/node_modules/@awesome.me/webawesome/dist-cdn/webawesome.loader.js'), 'the configured loader must be requested');
    assert.ok(paths.includes('/node_modules/@awesome.me/webawesome/dist-cdn/styles/webawesome.css'), 'the stylesheet must be requested');
    assert.ok(await f.page.evaluate(() => document.body.classList.contains('wa-theme-default')));
    // the theme stylesheet really applies: its custom properties resolve on the root
    assert.notEqual(await f.page.evaluate(() => getComputedStyle(document.documentElement).getPropertyValue('--wa-color-brand-fill-loud').trim()), '');
    const notUpgraded = await f.page.evaluate(() => [...document.querySelectorAll('*')].filter((e) => e.localName.startsWith('wa-') && !e.shadowRoot).map((e) => e.id || e.localName));
    assert.deepEqual(notUpgraded.filter((n) => !['wa-tab-panel'].includes(n)), []);
  } finally { await f.close(); }
});

test('button configuration reaches the element: variant, appearance, size, pill, disabled and loading', async () => {
  const f = await open();
  try {
    const props = await f.page.evaluate(() => Object.fromEntries(['save', 'styled', 'off', 'busy', 'plain'].map((id) => {
      const b = document.getElementById(id); return [id, { variant: b.variant, appearance: b.appearance, size: b.size, pill: b.pill, disabled: b.disabled, loading: b.loading }];
    })));
    assert.equal(props.save.variant, 'brand');
    assert.deepEqual([props.styled.variant, props.styled.appearance, props.styled.size, props.styled.pill], ['danger', 'outlined', 'large', true]);
    assert.equal(props.off.disabled, true);
    assert.equal(props.busy.loading, true);
    assert.equal(props.plain.disabled, false);
    // defaults are not forced by the plugin
    assert.equal(props.plain.pill, false);
    // shadow DOM parts: the base part is the real <button> and reflects disabled / loading state
    assert.equal(await f.page.evaluate(() => document.getElementById('off').shadowRoot.querySelector('[part~=base]').disabled), true);
    assert.equal(await f.page.evaluate(() => !!document.getElementById('busy').shadowRoot.querySelector('wa-spinner, [part~=spinner]')), true);
    assert.equal(await f.page.evaluate(() => !!document.getElementById('plain').shadowRoot.querySelector('wa-spinner, [part~=spinner]')), false);
    // an outside stylesheet reaches the part through ::part(base)
    await f.page.addStyleTag({ content: 'wa-button#save::part(base){outline:4px solid rgb(1, 2, 3)}' });
    assert.equal(await f.page.evaluate(() => getComputedStyle(document.getElementById('save').shadowRoot.querySelector('[part~=base]')).outlineWidth), '4px');
  } finally { await f.close(); }
});

test('button interaction: click, Enter and Space activate an enabled button; a disabled one neither activates nor takes focus', async () => {
  const f = await open();
  try {
    await f.page.evaluate(() => {
      window.__clicks = { save: 0, off: 0, busy: 0 };
      for (const id of ['save', 'off', 'busy']) document.getElementById(id).addEventListener('click', () => window.__clicks[id]++);
    });
    await f.page.locator('#save').click();
    await f.page.locator('#save').focus();
    await f.page.keyboard.press('Enter');
    await f.page.keyboard.press('Space');
    assert.equal(await f.page.evaluate(() => window.__clicks.save), 3);
    await f.page.locator('#off').click({ force: true });
    assert.equal(await f.page.evaluate(() => window.__clicks.off), 0, 'a disabled button must not emit click');
    // Tab order skips the disabled button
    await f.page.locator('#plain').focus();
    await f.page.keyboard.press('Tab');
    const active = await f.page.evaluate(() => document.activeElement.id);
    assert.notEqual(active, 'off');
    assert.equal(active, 'busy', 'focus continues to the next enabled button');
    // a loading button is not clickable either
    await f.page.locator('#busy').click({ force: true });
    assert.equal(await f.page.evaluate(() => window.__clicks.busy), 0, 'a loading button must not emit click');
  } finally { await f.close(); }
});

test('input: typing emits input and change, the value is reflected, clear works and wa-clear is emitted', async () => {
  const f = await open();
  try {
    assert.equal(await f.page.evaluate(() => document.getElementById('name').value), 'Ada');
    await record(f.page, '#name', ['input', 'change', 'wa-clear']);
    await f.page.locator('#name input').fill('Grace');
    await f.page.locator('#name input').press('Tab'); // blur commits the change
    assert.equal(await f.page.evaluate(() => document.getElementById('name').value), 'Grace');
    let events = await log(f.page);
    assert.ok(events.includes('#name:input') && events.includes('#name:change'), JSON.stringify(events));
    // with-clear (the attribute the plugin renders for setClearable) shows the clear button, which empties the field
    await f.page.locator('#name').scrollIntoViewIfNeeded();
    await f.page.locator('#name [part~=clear-button]').click();
    assert.equal(await f.page.evaluate(() => document.getElementById('name').value), '');
    events = await log(f.page);
    assert.ok(events.includes('#name:wa-clear'), JSON.stringify(events));
  } finally { await f.close(); }
});

test('input states: disabled cannot be focused, read-only can but cannot be edited, required validates and reports wa-invalid', async () => {
  const f = await open();
  try {
    assert.equal(await f.page.evaluate(() => document.getElementById('locked').disabled), true);
    await f.page.locator('#locked input').click({ force: true });
    assert.notEqual(await f.page.evaluate(() => document.activeElement.id), 'locked');
    await f.page.locator('#readonly input').focus();
    await f.page.keyboard.type('zzz');
    assert.equal(await f.page.evaluate(() => document.getElementById('readonly').value), 'view');
    assert.equal(await f.page.evaluate(() => document.activeElement.id), 'readonly');
    // required + minlength
    await record(f.page, '#required', ['wa-invalid']);
    assert.equal(await f.page.evaluate(() => document.getElementById('required').checkValidity()), false);
    assert.ok((await log(f.page)).includes('#required:wa-invalid'), 'wa-invalid must be emitted for an invalid field');
    await f.page.locator('#required input').fill('ab');
    assert.equal(await f.page.evaluate(() => document.getElementById('required').validity.tooShort), true);
    await f.page.locator('#required input').fill('abc');
    assert.equal(await f.page.evaluate(() => document.getElementById('required').checkValidity()), true);
  } finally { await f.close(); }
});

test('checkbox and switch: click and Space toggle, change is emitted, disabled and the initial state are honoured', async () => {
  const f = await open();
  try {
    assert.deepEqual(await f.page.evaluate(() => ['agree', 'ticked', 'frozen', 'toggle'].map((id) => [document.getElementById(id).checked, document.getElementById(id).disabled])),
      [[false, false], [true, false], [false, true], [false, false]]);
    await record(f.page, '#agree', ['change']);
    await f.page.locator('#agree').click();
    assert.equal(await f.page.evaluate(() => document.getElementById('agree').checked), true);
    await f.page.keyboard.press('Space');
    assert.equal(await f.page.evaluate(() => document.getElementById('agree').checked), false, 'Space toggles the focused checkbox');
    assert.deepEqual(await log(f.page), ['#agree:change', '#agree:change']);
    await f.page.locator('#frozen').click({ force: true });
    assert.equal(await f.page.evaluate(() => document.getElementById('frozen').checked), false, 'a disabled checkbox stays as configured');
    await record(f.page, '#toggle', ['change']);
    await f.page.locator('#toggle').click();
    assert.equal(await f.page.evaluate(() => document.getElementById('toggle').checked), true);
    await f.page.keyboard.press('Space');
    assert.equal(await f.page.evaluate(() => document.getElementById('toggle').checked), false);
  } finally { await f.close(); }
});

test('details: click and keyboard toggle it with show/hide events in order; a disabled one never opens', async () => {
  const f = await open();
  try {
    await record(f.page, '#details', ['wa-show', 'wa-after-show', 'wa-hide', 'wa-after-hide']);
    assert.equal(await f.page.evaluate(() => document.getElementById('details').open), false);
    await f.page.locator('#details [part~=header], #details summary').first().click();
    await f.page.waitForFunction(() => window.__log.includes('#details:wa-after-show'));
    assert.equal(await f.page.evaluate(() => document.getElementById('details').open), true);
    await f.page.locator('#details [part~=header], #details summary').first().focus();
    await f.page.keyboard.press('Enter');
    await f.page.waitForFunction(() => window.__log.includes('#details:wa-after-hide'));
    assert.deepEqual(await log(f.page), ['#details:wa-show', '#details:wa-after-show', '#details:wa-hide', '#details:wa-after-hide']);
    await f.page.locator('#details-off [part~=header], #details-off summary').first().click({ force: true });
    assert.equal(await f.page.evaluate(() => document.getElementById('details-off').open), false);
  } finally { await f.close(); }
});

test('tab group: click selects a panel, arrows move between tabs, the disabled tab is skipped, active reflects the selection', async () => {
  const f = await open();
  try {
    assert.equal(await f.page.evaluate(() => document.getElementById('tabs').active), 'one');
    await record(f.page, '#tabs', ['wa-tab-show']);
    await f.page.locator('wa-tab[panel=two]').click();
    await f.page.waitForFunction(() => window.__log.includes('#tabs:wa-tab-show'));
    assert.equal(await f.page.evaluate(() => document.getElementById('tabs').active), 'two');
    assert.equal(await f.page.locator('wa-tab-panel[name=two]').isVisible(), true);
    assert.equal(await f.page.locator('wa-tab-panel[name=one]').isVisible(), false);
    // keyboard: from the second tab the next enabled tab is the first again (the third is disabled)
    await f.page.locator('wa-tab[panel=two]').focus();
    await f.page.keyboard.press('ArrowRight');
    const focused = await f.page.evaluate(() => document.activeElement.getAttribute('panel'));
    assert.notEqual(focused, 'three', 'a disabled tab must be skipped by the arrow keys');
    // clicking the disabled tab does nothing
    await f.page.locator('wa-tab[panel=three]').click({ force: true });
    assert.notEqual(await f.page.evaluate(() => document.getElementById('tabs').active), 'three');
  } finally { await f.close(); }
});

test('dialog: opened by its opener, focus moves in and stays trapped, events fire in order, the footer button closes it and focus returns', async () => {
  const f = await open();
  try {
    await record(f.page, '#dialog', ['wa-show', 'wa-after-show', 'wa-hide', 'wa-after-hide']);
    assert.equal(await f.page.evaluate(() => document.getElementById('dialog').open), false, 'closed by default');
    await f.page.locator('#open-dialog').click();
    await f.page.waitForFunction(() => window.__log.includes('#dialog:wa-after-show'));
    assert.equal(await f.page.evaluate(() => document.getElementById('dialog').open), true);
    assert.equal(await f.page.evaluate(() => document.getElementById('dialog').shadowRoot.querySelector('[part~=title]').textContent.trim()), 'Edit order');
    // modal: focus is inside the dialog and Tab cannot leave it
    for (let i = 0; i < 6; i++) {
      await f.page.keyboard.press('Tab');
      // focus may leave to the browser's own UI (document.body), but never to a control of the page behind the modal
      assert.ok(await f.page.evaluate(() => document.getElementById('dialog').contains(document.activeElement)
          || document.activeElement === document.getElementById('dialog') || document.activeElement === document.body),
        'focus escaped the modal dialog after Tab #' + (i + 1) + ': ' + await f.page.evaluate(() => document.activeElement.id || document.activeElement.localName));
    }
    // the page behind does not receive pointer events while the modal is open
    assert.equal(await f.page.evaluate(() => { const r = document.getElementById('save').getBoundingClientRect(); return document.elementFromPoint(r.x + 5, r.y + 5)?.id !== 'save'; }), true);
    await f.page.locator('#dialog-close').click();
    await f.page.waitForFunction(() => window.__log.includes('#dialog:wa-after-hide'));
    assert.deepEqual(await log(f.page), ['#dialog:wa-show', '#dialog:wa-after-show', '#dialog:wa-hide', '#dialog:wa-after-hide']);
    assert.equal(await f.page.evaluate(() => document.getElementById('dialog').open), false);
    assert.equal(await f.page.evaluate(() => document.activeElement.id), 'open-dialog', 'focus returns to the opener');
  } finally { await f.close(); }
});

test('dialog: the header close button closes it, a plain dialog ignores a click on the backdrop, a light-dismiss one closes', async () => {
  const f = await open();
  try {
    // header close button (part close-button)
    await f.page.locator('#open-dialog').click();
    await f.page.waitForFunction(() => document.getElementById('dialog').open);
    await f.page.locator('#dialog [part~=close-button]').click();
    await f.page.waitForFunction(() => !document.getElementById('dialog').open);
    // backdrop click on a normal dialog does nothing
    await f.page.locator('#open-dialog').click();
    await f.page.waitForFunction(() => document.getElementById('dialog').open);
    await f.page.mouse.click(3, 3);
    await f.page.waitForTimeout(300);
    assert.equal(await f.page.evaluate(() => document.getElementById('dialog').open), true, 'no light-dismiss: the backdrop must not close it');
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('dialog').open);
    // light-dismiss dialog closes on a backdrop click
    await f.page.locator('#open-light').click();
    await f.page.waitForFunction(() => document.getElementById('light').open);
    await f.page.mouse.click(3, 3);
    await f.page.waitForFunction(() => !document.getElementById('light').open, undefined, { timeout: 5000 });
  } finally { await f.close(); }
});

test('dialog without a header renders no header part (without-header), the default one does', async () => {
  const f = await open();
  try {
    assert.equal(await f.page.evaluate(() => !!document.getElementById('bare').shadowRoot.querySelector('[part~=header]')), false);
    assert.equal(await f.page.evaluate(() => !!document.getElementById('dialog').shadowRoot.querySelector('[part~=header]')), true);
    await f.page.locator('#open-bare').click();
    await f.page.waitForFunction(() => document.getElementById('bare').open);
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('bare').open);
  } finally { await f.close(); }
});

test('drawer: opened by data-drawer, closed with Escape, defaults to the end side', async () => {
  const f = await open();
  try {
    assert.equal(await f.page.evaluate(() => document.getElementById('drawer').placement), 'end');
    await f.page.locator('#open-drawer').click();
    await f.page.waitForFunction(() => document.getElementById('drawer').open);
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('drawer').open);
  } finally { await f.close(); }
});

test('teardown: removing an open dialog releases the page, and elements added later are upgraded', async () => {
  const f = await open();
  try {
    await f.page.locator('#open-dialog').click();
    await f.page.waitForFunction(() => document.getElementById('dialog').open);
    await f.page.evaluate(() => document.getElementById('dialog').remove());
    await f.page.waitForTimeout(300);
    // the page is usable again: a click reaches the button that was behind the modal
    await f.page.evaluate(() => { window.__after = 0; document.getElementById('save').addEventListener('click', () => window.__after++); });
    await f.page.locator('#save').click();
    assert.equal(await f.page.evaluate(() => window.__after), 1);
    // a component created after load is upgraded by the loader's observer
    await f.page.evaluate(() => { const b = document.createElement('wa-button'); b.id = 'late'; b.textContent = 'Late'; b.setAttribute('variant', 'success'); document.body.append(b); });
    await f.page.waitForFunction(() => document.getElementById('late').shadowRoot !== null);
    assert.equal(await f.page.evaluate(() => document.getElementById('late').variant), 'success');
    assert.deepEqual(f.pageErrors, []);
    assertCleanLoad(f);
  } finally { await f.close(); }
});

test('without the configured loader script nothing is upgraded and the page fails loudly (regression guard)', async () => {
  const f = await openFixture(dir, FIXTURE, {
    ...OPTIONS,
    extraRoutes: { ...OPTIONS.extraRoutes, '/node_modules/@awesome.me/webawesome/dist-cdn/webawesome.loader.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    await f.page.waitForLoadState('networkidle');
    assert.ok(f.failedRequests.some((r) => /webawesome\.loader\.js\?? HTTP 404/.test(r)), JSON.stringify(f.failedRequests));
    assert.equal(await f.page.evaluate(() => customElements.get('wa-button')), undefined);
    assert.equal(await f.page.evaluate(() => document.getElementById('save').shadowRoot), null);
  } finally { await f.close(); }
});

test('without the dialog component chunk the dialog is never upgraded but the other components still are (regression guard)', async () => {
  const f = await openFixture(dir, FIXTURE, {
    ...OPTIONS,
    extraRoutes: { ...OPTIONS.extraRoutes, '/node_modules/@awesome.me/webawesome/dist-cdn/components/dialog/dialog.js': (req, res) => { res.writeHead(404); res.end('gone'); return true; } },
  });
  try {
    await f.page.waitForFunction(() => customElements.get('wa-button'), undefined, { timeout: 20000 });
    await f.page.waitForLoadState('networkidle');
    assert.ok(f.failedRequests.some((r) => /dialog\.js HTTP 404/.test(r)), JSON.stringify(f.failedRequests));
    assert.equal(await f.page.evaluate(() => customElements.get('wa-dialog')), undefined);
    assert.ok(await f.page.evaluate(() => !!customElements.get('wa-button')));
  } finally { await f.close(); }
});
