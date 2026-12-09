import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';

const { openFixture, closeBrowser, readFixture } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;
// Web Awesome is plain custom elements: no jw framework script (which needs jQuery) is involved
const OPTIONS = { jwScript: false, extraRoutes: { '/favicon.ico': (req, res) => { res.writeHead(204); res.end(); return true; } } };

test.after(closeBrowser);

/**
 * Attributes a setter renders that the Web Awesome 3.15 element does not have (checked against the live element and the
 * package's own custom-elements manifest). Each is a known gap in the wrapper, kept here so a NEW mismatch fails the build and
 * a fixed one has to be removed from the list. Format: "Component.setter attribute".
 */
const KNOWN_STALE_ATTRIBUTES = [
  'WaAccordionItem.<baseline> appearance', 'WaAccordionItem.<baseline> heading-level', 'WaAccordionItem.<baseline> icon-placement',
  'WaButtonGroup.setSize size', 'WaButtonGroup.setVariant variant',
  'WaCard.setSize size',
  'WaDialog.setDialogHeaderDenyClose dialog-deny-close', 'WaDialog.setScrolling scrolling',
  'WaDrawer.setDialogHeaderDenyClose drawer-deny-close', 'WaDrawer.setScrolling scrolling',
  'WaDropDown.setDisabled disabled', 'WaDropDown.setHoist hoist', 'WaDropDown.setStayOpenOnSelect stay-open-on-select',
  'WaDropDown.setSync sync', 'WaDropDown.setValue value',
  'WaDropdownItem.<baseline> size', 'WaDropdownItem.setSubmenuOpen submenu-open',
  'WaImageCompare.setDisabled disabled',
  'WaPagination.setSize size',
  'WaPopup.setStrategy strategy',
  'WaProgressBar.setMax max',
  'WaRadio.setAsPill as-pill', 'WaRadio.setWithEnd with-end', 'WaRadio.setWithStart with-start',
  'WaRange.setRequired required',
  'WaRating.setColor color',
  'WaSplitButton.setDisabled disabled', 'WaSplitButton.setHoist hoist', 'WaSplitButton.setStayOpenOnSelect stay-open-on-select',
  'WaSplitButton.setSync sync', 'WaSplitButton.setValue value',
  'WaTagInput.setInputValue input-value',
  'WaTooltip.setHoist hoist',
  'WaZoomableFrame.setDisabled disabled', 'WaZoomableFrame.setMaxZoom max-zoom', 'WaZoomableFrame.setMinZoom min-zoom',
  'WaZoomableFrame.setPanX pan-x', 'WaZoomableFrame.setPanY pan-y',
].sort();

const isEventName = (a) => /^(wa-[a-z-]+|blur|focus|input|change)$/.test(a);

async function harvest(f) {
  const manifest = JSON.parse(fs.readFileSync(path.join(f.site.nodeModules, '@awesome.me/webawesome/dist/custom-elements.json'), 'utf8'));
  const byTag = {};
  for (const m of manifest.modules) for (const d of (m.declarations ?? [])) {
    if (d.tagName) byTag[d.tagName] = { attrs: (d.attributes ?? []).map((a) => a.name.toLowerCase()), events: (d.events ?? []).map((e) => e.name) };
  }
  const tags = await f.page.evaluate(() => [...new Set([...document.querySelectorAll('[data-wa-setter]')].map((e) => e.localName))].filter((t) => t.includes('-')));
  await f.page.waitForFunction((ts) => ts.every((t) => customElements.get(t)), tags, { timeout: 30000 });
  const rendered = await f.page.evaluate((byTag) => {
    const GLOBAL = new Set(['id', 'class', 'style', 'slot', 'hidden', 'title', 'lang', 'dir', 'tabindex', 'role', 'part', 'draggable',
      'translate', 'contenteditable', 'inert', 'popover', 'autofocus', 'spellcheck', 'nonce', 'is']);
    const out = [];
    for (const e of document.querySelectorAll('[data-wa-setter]')) {
      if (!e.localName.includes('-')) continue; // Angular directive attributes on plain elements
      const C = customElements.get(e.localName); const m = byTag[e.localName];
      for (const a of e.getAttributeNames()) {
        if (a === 'data-wa-setter' || GLOBAL.has(a) || a.startsWith('data-') || a.startsWith('aria-') || /^[\[\(#*@]/.test(a)) continue;
        if (a === 'form' && C && C.formAssociated) continue; // form-associated custom elements take the form attribute
        if (a === 'formcontrolname') continue; // Angular reactive forms directive
        if (m && m.attrs.includes(a)) continue;
        out.push({ setter: e.dataset.waSetter, tag: e.localName, attr: a });
      }
    }
    return out;
  }, byTag);
  // attributes a component renders by default are reported once, against its <baseline>, not against every setter
  const baselineAttrs = new Set(rendered.filter((r) => r.setter.endsWith('.<baseline>')).map((r) => r.setter.split('.')[0] + ' ' + r.attr));
  const reported = rendered.filter((r) => r.setter.endsWith('.<baseline>') || !baselineAttrs.has(r.setter.split('.')[0] + ' ' + r.attr));
  return { tags, rendered: reported, byTag };
}

test('every component the plugin wraps renders a tag that Web Awesome defines as a custom element', async () => {
  const f = await openFixture(dir, 'webawesome-setters', OPTIONS);
  try {
    const { tags } = await harvest(f);
    assert.ok(tags.length >= 70, 'expected the wrapped components, got ' + tags.length);
    const undefinedTags = await f.page.evaluate((ts) => ts.filter((t) => !customElements.get(t)), tags);
    assert.deepEqual(undefinedTags, []);
    // the elements were upgraded: each defined element has its shadow root
    const flat = await f.page.evaluate(() => [...document.querySelectorAll('[data-wa-setter]')].filter((e) => e.localName.includes('-') && !e.shadowRoot).map((e) => e.localName));
    assert.deepEqual([...new Set(flat)].filter((t) => !['wa-accordion', 'wa-tab', 'wa-tab-panel'].includes(t)).slice(0, 5), [], 'elements without a shadow root were not upgraded');
  } finally { await f.close(); }
});

test('the attributes every setter renders exist on the Web Awesome 3.15 element (known gaps are pinned)', async () => {
  const f = await openFixture(dir, 'webawesome-setters', OPTIONS);
  try {
    const { rendered } = await harvest(f);
    const stale = [...new Set(rendered.filter((r) => !isEventName(r.attr)).map((r) => r.setter + ' ' + r.attr))].sort();
    assert.deepEqual(stale, KNOWN_STALE_ATTRIBUTES,
      'attribute drift: the first list is what the browser found, the second the pinned known gaps');
  } finally { await f.close(); }
});

test('the setters that were renamed for Web Awesome 3 render the attribute the element reads', async () => {
  // the rendered markup is checked as served: some elements (wa-card with-media) rewrite their own state attributes once upgraded
  const { html } = readFixture(dir, 'webawesome-setters');
  const expected = {
    'WaInput.setClearable': 'with-clear', 'WaSelect.setClearable': 'with-clear', 'WaNumberInput.setNoSpinButtons': 'without-steppers',
    'WaColorPicker.setNoFormatToggle': 'without-format-toggle', 'WaTabGroup.setNoScrollControls': 'without-scroll-controls',
    'WaCard.setWithImage': 'with-media', 'WaBadge.setPulse': 'attention="pulse"', 'WaDivider.setVertical': 'orientation="vertical"',
  };
  for (const [setter, attr] of Object.entries(expected)) {
    const tag = html.match(new RegExp(`<[a-z-]+ [^>]*data-wa-setter="${setter}"[^>]*>`))?.[0];
    assert.ok(tag, setter + ' is missing from the fixture');
    assert.ok(tag.includes(' ' + attr.split('=')[0]) && (!attr.includes('=') || tag.includes(attr)), `${setter} must render ${attr}: ${tag}`);
  }
  // and the names themselves are accepted by the live elements
  const f = await openFixture(dir, 'webawesome-setters', OPTIONS);
  try {
    const { byTag } = await harvest(f);
    for (const [tag, attr] of [['wa-input', 'with-clear'], ['wa-select', 'with-clear'], ['wa-number-input', 'without-steppers'],
      ['wa-color-picker', 'without-format-toggle'], ['wa-tab-group', 'without-scroll-controls'], ['wa-card', 'with-media'],
      ['wa-badge', 'attention'], ['wa-divider', 'orientation']]) {
      assert.ok(byTag[tag].attrs.includes(attr), `${tag} has no ${attr} attribute in Web Awesome 3.15`);
    }
  } finally { await f.close(); }
});

test('event setters render the event name as a plain attribute, which is not a binding (known gap, pinned)', async () => {
  const f = await openFixture(dir, 'webawesome-setters', OPTIONS);
  try {
    const { rendered } = await harvest(f);
    const events = [...new Set(rendered.filter((r) => isEventName(r.attr)).map((r) => r.setter))];
    // plain attribute "wa-show=handler" does not subscribe to anything on the element: pin how many setters are affected
    assert.equal(events.length, 59, 'the number of setters that render an event name as a plain attribute changed: ' + events.length);
  } finally { await f.close(); }
});
