# Page layout and runtime assets

## Page component
- **Tag:** `wa-page`
- **Java Class:** `com.jwebmp.webawesome.components.page.WaPage`

## Attributes

| Attribute                     | Java Field / Setter                              | Type    | Notes                  |
|-------------------------------|---------------------------------------------------|---------|------------------------|
| `nav-open`                    | `setNavOpen(boolean)`                             | Boolean |                        |
| `disable-sticky`              | `setDisableSticky(String)`                        | String  | `banner`, `header`, or `subheader`. Pass null to clear. |
| `navigation-placement`        | `setNavigationPlacement(String)`                  | String  | start or end           |
| `disable-navigation-toggle`   | `setDisableNavigationToggle(Boolean)`             | Boolean | Boolean attribute |

## CSS Custom Properties
- `--menu-width`, `--main-width`, `--aside-width`
- `--banner-height`, `--header-height`, `--subheader-height`

## Breakpoints

Implements `BreakpointCapable` for responsive layout.

## Web Awesome 3.15.0 assets

The generated Angular project requests `angular-awesome@3.15.0`. Enable `setUseCdn(true)` to use the versioned public loader and stylesheet when no base path or kit is set. For self-hosting, point `setBasePath` at the published 3.15.0 browser distribution and keep its chunks, styles, and assets together. Preserve the application’s theme and palette paths and body classes. With a Web Awesome kit, select the runtime version in the kit’s configuration. See [Web Awesome installation](https://webawesome.com/docs/).
