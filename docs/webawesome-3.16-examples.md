# Web Awesome 3.16 for JWebMP

The [matrix](compatibility-3.16.md) lists native fields, events, defaults, parts, states and the Java methods declared by each wrapper. The standard module supplies 79 tags. The Pro module adds 20. Use the JWebMP BOM for Java versions. The Java configurator supplies angular-awesome@3.16.0. Serve one matching runtime and retain its chunks, themes and grammars.

## Colour from an image

```java
var cover = new com.jwebmp.core.base.html.Image<>("/covers/album.png");
cover.addAttribute("alt", "Album cover");
var player = new WaAmbiance<>()
        .setRecolor(WaAmbiance.Recolor.Brand)
        .addSource(cover)
        .onLoad("paletteReady = true")
        .onError("paletteReady = false");
player.add(new DivSimple<>("Now playing"));
var accentExpression = player.accent();
```

Import WaAmbiance from components.ambiance. Use a same-origin image or allow pixel access with CORS. Before waLoad, palette() evaluates to an empty array and accent(), lightest() and darkest() can return null. These helpers return Angular expressions. Each colour has color, on and proportion. The preferred image uses data-ambiance-source. Scope styles to this player so brand colours elsewhere remain unchanged.

```css
wa-ambiance:state(loaded) { background: var(--ambiance-1); color: var(--ambiance-on-1); }
wa-ambiance:state(error) { background: var(--wa-color-neutral-fill-quiet); }
```

## A responsive history

```java
var shipment = new WaTimeline<>()
        .setLabel("Delivery history")
        .setOrientation(WaTimeline.Orientation.Auto)
        .setMarkerPlacement(WaTimeline.MarkerPlacement.Alternate)
        .setMarkerAlignment(WaTimeline.MarkerAlignment.Center)
        .setConnectorGap("0px").setMarkerSize("1.25em")
        .setConnectorColor("var(--wa-color-brand-fill-loud)");
var entry = new WaTimelineItem<>().setVariant(Variant.Success)
        .addOpposite(new DivSimple<>("09:40"))
        .addIcon(new WaIcon<>("check"));
entry.add(new DivSimple<>("Parcel delivered"));
shipment.addItem(entry);
```

Both timeline classes live in components.timeline. Auto starts vertically before measurement. Alternating columns collapse on narrow screens. Supply meaningful text even with a coloured marker. Use wa-timeline:state(stacked), wa-timeline-item::part(marker) and ::part(connector) for layout-specific styles. The named slot helpers set SSR flags. WaAmbiance and both timeline elements are experimental.

## Dynamic content and overlays

```java
var fragment = new WaInclude<>("/help.html#returns");
var full = new WaInclude<>("/help.html#returns").setWithoutFragment(true);
var qr = new WaQRCode<>().setValue("https://example.org/")
        .setImage("/logo.png").setImageBackground("white").setImageCoverage(0.25);
var gallery = new WaLightbox<>().bindTwoWayOpen("visible").bindTwoWayIndex("selected")
        .setWithThumbnails(true).onHide("beforeHide($event)");
gallery.add(new WaLightboxItem<>().setSrc("/photo.jpg").setAlt("Mountain pass"));
var popover = new WaPopover<>().bindAnchor("anchor");
var dialog = new WaDialog<>("shipping").addLazyContent(new DivSimple<>("Tracking"));
```

Bind a URL only from trusted content. Scripts stay disabled unless explicitly enabled. Same-page #id references continue to clone the target. WaQRCode is the existing Java spelling for WaQrCodeDirective. Bind image, imageBackground or imageCoverage to nullable fields for live removal. Use bindInput for Angular inputs, including a formatter function on a counter or ticker. Do not quote function names as HTML values.

Use WaLightboxHideDetail and WaLightboxItemChangeDetail from angular-awesome. Call preventDefault on the show or hide event to veto a transition. A popover can switch between an ID, Element, virtual object with getBoundingClientRect(), and null. A static for ID remains the fallback when a bound anchor is null. Clear both when removing the trigger. Tooltip anchors accept Elements. Use setForId or bindForId for IDs and anchorExpression for direct Element assignment. For drawers, place expensive content inside Angular @if tied to the open model. For dialogs, addLazyContent contributes WaDialogContent and one template. Group multiple children in a single container.

## Migration

Angular event setters now render event bindings. Handler strings must be trusted template expressions. Date, page, rating, skeleton and split-panel bindings use actual Angular inputs. Native progress bars take percentages. setMax rescales a literal value. Palette tint 5 now resolves to 05. Prefer sizes s, m and l. Migrate deprecated CSS parts with the mappings in the matrix.

Compatibility methods for old attributes are retained. Button group size and variant belong on child buttons. Use card spacing and typography for card and pagination sizing. Use a disabled dropdown trigger, track selected item values in the application and cancel the selection event when appropriate. Use native positioning for popup strategy and tooltip hoisting. Prefer radio appearance and default content. Use zoom levels and withoutInteraction on zoomable frames. Use overlay body and close-button parts for scrolling and close affordances. The setter audit lists the remaining legacy attributes that the native manifest does not recognize. Avoid relying on them for new behavior.
