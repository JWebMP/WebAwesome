# WebAwesome – Change Log

**Format:** [Keep a Changelog](https://keepachangelog.com/en/1.0.0/)
**Versioning:** Tracks the upstream [Web Awesome](https://webawesome.com) component library.
**License:** Apache 2.0

---

## [3.16.0] - Unreleased

Added ambiance and timeline wrappers. Updated includes, QR images, overlays, gallery bindings, theme tokens and form imports. Corrected inert event attributes and invalid Angular bindings. Both modules use angular-awesome@3.16.0. See the [migration guide](docs/webawesome-3.16-examples.md).

## [3.15.0]

### Added

- Added `WaCodeHighlighter`, `WaCounter`, `WaLightbox`, `WaLightboxItem`, and `WaNumberTicker` with their Angular directives, client bindings, events, and relevant commands.
- Added DOM and virtual popover anchors, live show/hide/reposition expressions, dialog and drawer backdrop color, and textarea scroll offsets.
- Added a pinned public CDN option and page-level Font Awesome family and variant defaults.

### Changed

- Generated Angular projects now request `angular-awesome@3.15.0`.
- Clearing `WaPage.disableSticky` removes the override. The Angular binding uses `disableSticky`.
- Use shorthand size tokens in new code. Existing long-form values remain accepted.
- The checkbox-group gap defaults to `0.75em`. See the [3.15 rules](rules/generative/frontend/jwebmp/webawesome/webawesome-3.15.rules.md) for deprecated CSS parts and replacements.

## [3.14.0]

### Added
- `wa-tag-input` with its complete 3.13 attributes, slots, events, live array binding, validation
  bindings, and runtime method surface.
- `wa-step` and `wa-stepper` with typed status/orientation values, SSR inputs, cancelable
  `wa-before-step-change`, `wa-step-change`, styling properties, and navigation methods.
- `wa-page` CSP nonce; divider labels and label styling; dialog/drawer SSR labels; and
  zoomable-frame `allow`, `name`, and accessible `label` inputs.

### Changed
- Bumped the generated Angular dependency pin and plugin metadata to `3.14.0`.
- Corrected Angular public import names, including `WaZoomableFrameDirective` and
  `WaQrCodeDirective`; the legacy Java `WaImageCompare` name now renders and imports the supported
  `wa-comparison` / `WaComparisonDirective` API.

---

## [3.12.0]

### Added
- `wa-dropdown-item` (`WaDropdownItem`) now supports linked menu items through `setHref`,
  `setTarget`, `setRel`, and `setDownload`. Link-only attributes are omitted when no destination
  is configured.

### Changed
- Bumped the generated Angular dependency pin to `angular-awesome@^3.12.0`.

---

## [3.11.0]

### Added
- `wa-pagination` (`WaPagination`) and `wa-otp-input` (`WaOtpInput`) with their typed enums,
  properties, events, and generated Angular imports.

### Changed
- `wa-tag` now exposes `setRemovable` as the `with-remove` alias, and carousel runtime methods
  are documented for generated Angular code.

---

## [3.10.0]

### Added
- `wa-random-content` (`WaRandomContent`) – selects one or more direct element children at random and
  displays them, hiding the rest (unselected children receive the `hidden` attribute). Provides
  `items` (default `1`, clamped to `[1, childCount]`), `mode` (`RandomContentMode`:
  `random | unique | sequence`, default `unique`), `autoplay`, `autoplay-interval` (default `3000`ms),
  and `animation` (`RandomContentAnimation`: `none | fade | fade-up | fade-down | fade-left |
  fade-right`, default `none`). CSS custom properties: `--animation-duration` (default `300ms`),
  `--animation-easing` (default `ease`), `--animation-translate` (default `0.5em`). Exposes the
  `randomize()` method and the `wa-content-change` event (`WaRandomContent.EVENT_CONTENT_CHANGE`).
  Slot: `(default)` – the pool of children to choose from.

### Changed
- `wa-icon` (`WaIcon`/`IconCanvas`) – new `canvas` attribute (`fixed | auto | square | roomy`).
  When unset the icon renders as `fixed` (1.25em × 1em); `auto` hugs the icon width, `square` is
  1.25em × 1.25em, and `roomy` is 1.5em × 1.5em. Mirrors Font Awesome's `fa-fixed-width`,
  `fa-width-auto`, `fa-canvas-square`, `fa-canvas-roomy`.
- `wa-option` (`WaSelectOption`) – new `--current-text-color` CSS custom property
  (`setCurrentTextColor`), the text color of the current/highlighted option, paired with
  `--wa-form-control-activated-color`.
- Bumped the underlying `angular-awesome` / Web Awesome dependency pin to `^3.10.0`.
- Updated the `WebAwesome` plugin version reference to `3.10.0`.

### Documentation
- `wa-icon`: documented the 3.10 animation CSS custom properties (`--flip-angle`, `--flip-x`,
  `--flip-y`, `--flip-z`, `--flip-anticipation-scale`, `--flip-overshoot`, `--beat-scale`,
  `--bounce-anticipation`, `--buzz-distance`, `--wag-angle`, `--swing-angle`, `--jello-scale-x`,
  `--jello-scale-y`, `--float-height`, `--float-drift`, `--float-tilt`, `--float-squash-x`,
  `--float-squash-y`, `--float-stretch-x`, `--float-stretch-y`) and the new `flip-360` animation
  variant. `--beat-scale` now multiplies the animation's 1.25× base pulse.

### Notes
- Additive release. No breaking changes to the Java API.

---

## [3.9.0]

### Added
- `wa-checkbox-group` (`WaCheckboxGroup`) – labelling/grouping container for related `wa-checkbox` /
  `wa-switch` elements. Provides `label`, `hint`, `orientation` (`horizontal`/`vertical`, default
  `vertical`), `size`, `required`, `with-label`, `with-hint`, plus the `--gap` custom property
  (`setStyleGap`). Slots: `(default)`, `label`, `hint`. CSS parts: `form-control`,
  `form-control-label`, `form-control-input`, `hint`. The group is a **container only** – it owns no
  value, no two-way binding, and no events; values live on the child checkboxes/switches.

### Changed
- `wa-tree` (`WaTree`/`TreeSelectionMode`) – the `selection` attribute now accepts a fourth value,
  `leaf-multiple`, alongside `single | multiple | leaf`. `leaf-multiple` allows multiple leaf nodes to
  be selected while parent nodes only expand/collapse, and is treated like `multiple` for multi-select
  cardinality.
- Bumped the underlying `angular-awesome` / Web Awesome dependency pin to `^3.9.0`.
- Updated the `WebAwesome` plugin version reference to `3.9.0`.

### Documentation
- `wa-accordion-item`: `--show-duration` / `--hide-duration` defaults documented as
  `var(--wa-transition-normal)`; `--easing` default documented as `var(--wa-transition-easing)`.
- `wa-accordion`: `--wa-accordion-divider-color` is no longer advertised as an official property
  (upstream removed it from the docs). The `setDividerColor` setter is retained for backward
  compatibility.
- `wa-popover` / `wa-popup`: `--show-duration` / `--hide-duration` defaults documented as
  `var(--wa-transition-fast)`.

### Notes
- Additive release. No breaking changes to the Java API.

---

## [3.8.0]

### Added
- `wa-accordion` (`WaAccordion`) – grouping container with `mode`, `icon-placement`, `heading-level`,
  `appearance`, the `expandAll()`/`collapseAll()` methods, and the `wa-expand`, `wa-after-expand`,
  `wa-collapse`, `wa-after-collapse` events.
- `wa-accordion-item` (`WaAccordionItem`) – item with `label`, `expanded`, `disabled`, the
  `expand()`/`collapse()`/`toggle()`/`focus()` methods, `label`/`icon` slots, and the `--spacing`,
  `--show-duration`, `--hide-duration`, `--easing`, `--wa-accordion-divider-color` custom properties.
- `wa-known-date` (`WaKnownDate`) – separate day/month/year form control with `autocomplete="bday"`
  support, `min`/`max`, `locale`, and `label`/`hint` slots.
- `wa-time-input` (`WaTimeInput`) – time form control (24h wire format) with `step`, `hour-format`,
  `with-now`, picker slots, and the `--column-item-height`/`--column-width` custom properties.

> **Note:** `wa-date-picker` and `wa-date-input` are **Pro** components and ship in the
> `web-awesome-pro` module (`com.jwebmp.webawesomepro.components.datepicker` /
> `com.jwebmp.webawesomepro.components.dateinput`), not here.

### Moved
- `wa-toast` / `wa-toast-item` (`WaToastContainer`, `WaToastItem`, `WaToastDataService`) relocated to
  the **Pro** module (`com.jwebmp.webawesomepro.components.toast`) — Toast is a Pro component.
- `wa-date-input` relocated to the **Pro** module (see note above).

### Changed
- Bumped the underlying `angular-awesome` / Web Awesome dependency pin to `^3.8.0`.
- Updated the `WebAwesome` plugin version reference to `3.8.0`.

### Notes
- Additive release. No breaking changes.
- Size tokens remain `xs | s | m | l | xl | small | medium | large` (default `m`) for every sized
  component; the long-form values are **not** deprecated.

