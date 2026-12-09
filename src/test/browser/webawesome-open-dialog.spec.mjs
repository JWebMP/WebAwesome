import test from 'node:test';
import assert from 'node:assert/strict';

const { openFixture, assertCleanLoad, closeBrowser } = await import(process.env.JWEBMP_BROWSER_HARNESS);
const dir = process.env.PLUGIN_DIR;
const OPTIONS = { jwScript: false, extraRoutes: { '/favicon.ico': (req, res) => { res.writeHead(204); res.end(); return true; } } };

test.after(closeBrowser);

async function open() {
  const f = await openFixture(dir, 'webawesome-open-dialog', OPTIONS);
  await f.page.waitForFunction(() => customElements.get('wa-dialog') && customElements.get('wa-button'), undefined, { timeout: 20000 });
  await f.page.evaluate(() => document.getElementById('startup').updateComplete);
  return f;
}

test('a dialog configured open is open on load, labelled, and holds focus inside', async () => {
  const f = await open();
  try {
    assertCleanLoad(f);
    assert.equal(await f.page.evaluate(() => document.getElementById('startup').open), true);
    assert.equal(await f.page.evaluate(() => document.getElementById('startup').label), 'Welcome');
    assert.equal(await f.page.evaluate(() => document.getElementById('startup').shadowRoot.querySelector('dialog').open), true, 'the native dialog is open');
    await f.page.waitForFunction(() => document.getElementById('startup').contains(document.activeElement) || document.activeElement === document.getElementById('startup'));
    // the control behind the modal cannot be reached by the pointer
    assert.equal(await f.page.evaluate(() => { const r = document.getElementById('behind').getBoundingClientRect(); return document.elementFromPoint(r.x + 3, r.y + 3)?.id !== 'behind'; }), true);
  } finally { await f.close(); }
});

test('Escape closes the open-on-load dialog and the control behind it becomes usable', async () => {
  const f = await open();
  try {
    await f.page.evaluate(() => { window.__clicks = 0; document.getElementById('behind').addEventListener('click', () => window.__clicks++); });
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('startup').open);
    await f.page.locator('#behind').click();
    assert.equal(await f.page.evaluate(() => window.__clicks), 1);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});

test('the footer close button closes it, and it can be reopened through the element API', async () => {
  const f = await open();
  try {
    await f.page.locator('#startup-close').click();
    await f.page.waitForFunction(() => !document.getElementById('startup').open);
    await f.page.evaluate(() => { document.getElementById('startup').open = true; });
    await f.page.waitForFunction(() => document.getElementById('startup').shadowRoot.querySelector('dialog').open);
    await f.page.keyboard.press('Escape');
    await f.page.waitForFunction(() => !document.getElementById('startup').open);
    assert.deepEqual(f.pageErrors, []);
  } finally { await f.close(); }
});
