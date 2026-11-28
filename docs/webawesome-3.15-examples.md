# Web Awesome 3.15 examples

## Source and timing

```java
var snippet = new WaCodeHighlighter<>()
        .setLanguage("html")
        .setLabel("Button example")
        .setCode("<wa-button size=\"s\">Save</wa-button>")
        .setWrap(true);

var counter = new WaCounter<>()
        .setDuration(60_000)
        .setLargestUnit(CounterUnit.Minutes)
        .bindValueFormatter("padUnit")
        .addFinished(new DivSimple<>("Time is up"));

var ticker = new WaNumberTicker<>()
        .setValue(2499.95)
        .setType(NumberTickerType.Currency)
        .setCurrency("ZAR")
        .setMinimumFractionDigits(2)
        .setMaximumFractionDigits(2);
var replay = new WaButton<>().setText("Replay").setSize(Size.S);
replay.addAttribute("(click)", ticker.restart());
```

`padUnit` is a function on the Angular host, for example
`padUnit = (value: number) => String(value).padStart(2, '0');`.

For a custom grammar, load a TextMate grammar as an object in the client and
register it before displaying code in that language.

```typescript
import { registerCodeGrammar } from '@awesome.me/webawesome';
// grammar is an imported TextMate grammar object.
registerCodeGrammar('project-language', grammar);
```

Use the loader module as the import source when the browser distribution loads
Web Awesome directly. Copy the full `dist-cdn` directory for self-hosting.

## Gallery and popover

```java
var gallery = new WaLightbox<>()
        .setLabel("Field photos")
        .setWithThumbnails(true)
        .onItemChange("activeIndex = $event.detail.index")
        .onHide("confirmClose($event)");
var item = new WaLightboxItem<>()
        .setSrc("/images/field.jpg").setAlt("A field at sunrise")
        .setWidth(1600).setHeight(1200);
item.add(new WaImage<>("/images/field-thumb.jpg", "Open image of the field"));
gallery.add(item);
var next = new WaButton<>().setText("Next image").setSize(Size.S);
next.addAttribute("(click)", gallery.next());
gallery.addAction(next);

var popover = new WaPopover<>().bindAnchor("cursorAnchor");
var inspect = new WaButton<>().setText("Inspect point");
inspect.addAttribute("(click)", popover.showExpression());
```

`confirmClose` can call `event.preventDefault()` and read
`event.detail.source`. `cursorAnchor` is a client object, for example
`{ getBoundingClientRect: () => new DOMRect(x, y, 0, 0) }`. For a normal trigger button, use
`setForElement` with its ID and keep the button in the DOM before the popover.
