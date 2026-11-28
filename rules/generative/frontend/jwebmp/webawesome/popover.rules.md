# Popover

Use `WaPopover` (`wa-popover`) with the `WaPopoverDirective`.

- Use `setForElement` with the trigger’s ID or Java component. Render the trigger before the popover.
- Use `bindAnchor` with a client `Element`, virtual anchor, or trigger ID. A virtual anchor implements `getBoundingClientRect(): DOMRect` and can provide `contextElement`. It positions the overlay without binding trigger ARIA or restoring focus.
- Set `open`, `placement`, `distance`, `skidding`, and `without-arrow` with the fluent setters. `show()` and `hide()` set the Java-authored open state. Use `showExpression()`, `hideExpression()`, and `repositionExpression()` for the live popover in Angular event handlers.
- Listen for `wa-show`, `wa-after-show`, `wa-hide`, and `wa-after-hide`. The before events can be canceled. Use `data-popover="close"` on an action to dismiss the popover.
- Style `--arrow-size`, `--max-width`, `--show-duration`, and `--hide-duration`. Target `dialog`, `body`, `popup`, `popup__popup`, and `popup__arrow` with `::part(...)`.
