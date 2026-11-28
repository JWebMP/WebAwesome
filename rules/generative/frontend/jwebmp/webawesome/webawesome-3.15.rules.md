# Web Awesome 3.15 upgrade rules

Use `Size.S`, `Size.M`, or `Size.L` in new Java code. Existing `Size.Small`, `Size.Medium`, and `Size.Large` continue to emit their original values. Supported components also accept `Size.Xs` and `Size.Xl`.

- Use `setStyleGap` or `--gap` to override the checkbox group’s new `0.75em` default.
- Set `data-fa-family` and `data-fa-variant` on the page, use `WebAwesomePageConfigurator.setFaFamily` / `setFaVariant`, or call the upstream `setDefaultIconFamily(family, variant)`. Explicit family and variant on a `WaIcon` take precedence. Supply your licensed Font Awesome kit code for Pro icon families.
- Pass a DOM element or a virtual anchor to `WaPopover.bindAnchor`. Use `setForElement` for an ID-based trigger. A virtual anchor provides `getBoundingClientRect()` and positions the popover without trigger ARIA or focus return.
- Use `showExpression()`, `hideExpression()`, and `repositionExpression()` from event bindings for a live popover. Use `setBackdropColor` or `bindBackdropColor` for dialogs and drawers.
- Use `WaTextArea.scrollPosition()` to read `{ top, left }` and `scrollPosition("{ top: 20, left: 10 }")` to set offsets in an Angular event expression.
- `WaPage.setDisableSticky(null)` removes the static override. `bindDisableSticky` emits the Angular `[disableSticky]` input and accepts a client value of null to clear it. Supported section names are `banner`, `header`, and `subheader`.
- Slider steps are counted from `min`.

| Component | Deprecated part | Replacement |
| --- | --- | --- |
| Button group | `base` | `button-group` |
| Tab panel | `base` | `tab-panel` |
| Color picker | `eyedropper-button__base`, `format-button__base` | `eyedropper-button__button`, `format-button__button` |
| Combobox, select, tag input | `tag__remove-button__base` | `tag__remove-button__button` |
| Date picker | `base` | `date-picker` |
| Date input | `date-picker__base` | `date-picker__date-picker` |
| Dialog, drawer | `close-button__base` | `close-button__button` |
| File input, tag | `remove-button__base` | `remove-button__button` |
| Slider | `tooltip__base` | `tooltip__tooltip` |
| Tab group | `scroll-button__base` | `scroll-button__button` |
| Toast item | `progress-ring__base` | `progress-ring__progress-ring` |
| Tooltip | `base__popup`, `base__arrow` | `tooltip__popup`, `tooltip__arrow` |
| Tree item | `spinner__base`, `checkbox__base` | `spinner__spinner`, `checkbox__checkbox` |
