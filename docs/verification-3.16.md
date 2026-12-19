# Web Awesome 3.16.0 upgrade verification

Local verification on Windows, 18 December 2026. No Maven publication or deployment. Both Java projects retain 2.0.3-SNAPSHOT. Use the [compatibility matrix](compatibility-3.16.md) for the per-component inventory, [migration guide](webawesome-3.16-examples.md) for examples and the [upstream release notes](https://webawesome.com/docs/resources/changelog/) for behavior changes.

## Results

| Check | Evidence |
|---|---|
| Distribution | 99 tags matched the local 3.16.0 custom element manifest, entry modules and declarations. Reviewed llms.txt, component implementation chunks and 415 CSS token names. |
| Standard | 79 upstream tags. Added WaAmbiance, WaTimeline and WaTimelineItem. The existing WaQRCode maps to WaQrCodeDirective. |
| Pro | 20 upstream tags. Added WaToast and WaToastItemElement alongside the existing service DTO. Extended the editor with typed options, table commands and actions. Added video aspect ratio. |
| Java | Maven 4.0.0-rc-7, JDK 25, clean verify in a two-project reactor with signing skipped. Standard 544 tests and Pro 85. Zero test failures, errors or skips. |
| JPMS | java --validate-modules on the actual Surefire jdk.module.path of each project. 79 standard and 73 Pro path entries. |
| Published dependencies | angular-awesome and @awesome.me/webawesome resolved to 3.16.0. The Pro test uses the local licensed distribution. One stylesheet and one loader. |
| Standard Chrome | 22 of 22 browser tests. Generated 2,166 examples across 103 Java classes with no skipped constructors or eligible setters. The harness checks native controls, keyboard interaction, overlays, dynamic upgrade and attribute drift. |
| Angular | npm ci, strict tsc --noEmit, strictTemplates and an Angular 22 production build using the published dependency. The standalone template contains all 99 tags without schema bypasses or repeated imports. |
| Licensed Chrome | All 99 custom elements registered. Live examples verified palette extraction, alternating markers, QR canvas pixels, fragments and blocked scripts, both themes, formatter completion, virtual anchor replacement, lightbox navigation, cancellation, Escape, nested dialogs and drawer state. |
| Editor | Six reference Pro tests passed. The generated application separately verified HTML and Markdown, forms, signal updates, native reset and FormData, model write silence, one input per edit, keyboard and toolbar bold, history, headings, links, colours, tables and custom menu selection, mention suggestions, provider callbacks and plain-text validation. A destroyed lazy editor stopped forwarding input. |
| Package safety | Both npm audits reported zero vulnerabilities. No licensed loader, distribution chunks, CSS or custom element manifest in the binary, sources or JavaDoc jars. No browser console errors, HTTP errors or unhandled rejections observed in the generated application. |

## Interpretation and release limits

The tested 3.16 changes pass locally. The 99-tag template and registry checks cover existence, imports and compilation. They do not imply every property combination or interaction ran in a browser. The generated project uses Angular 22. Angular 20 and 21, other browsers, downstream applications and network-backed image or embed services were not separately exercised. npm audit covers the tested dependency trees. It is not a Maven vulnerability scan, private asset audit or penetration test.

The standard setter test still pins 29 legacy setter and attribute pairs outside the native manifest, including five repeated on WaSplitButton. These are pre-existing compatibility methods for group/card/pagination sizing, menu options, popup positioning, overlay flags, radio options, slider required state and frame pan or zoom bounds. Check the final column of the matrix before migrating callers. Existing APIs were retained. Native equivalence for these legacy attributes remains unverified. Consumers depending on them need migration checks before a general compatibility sign-off.

The standard browser harness runs with `node ../../testlib/browser/run.mjs .` from the standard repository after Maven tests. The combined application is reproducible from `src/test/angular/README.md` in the Pro repository. The six upstream browser tests run with `npm run test:pro` in AngularAwesome. No licensed code is required in either repository.
