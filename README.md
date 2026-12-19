# WebAwesome
WebAwesome brings the polished `angular-awesome` web component collection into the JWebMP universe. This plugin wraps every component in CRTP-style Java builders, wires theme assets through a configurable page configurator, and straps the WebAwesome runtime to a Java+Guice application so you can treat rich client widgets as first-class JWebMP components.

## Why WebAwesome + JWebMP?
- **Component parity** – `Wa*` wrappers mirror the structure of the WebAwesome web components (buttons, inputs, overlays, layout primitives, etc.) while exposing fluent setters for attributes such as `Variant`, `Appearance`, `Placement`, and `Size`.
- **Java-native hydration** – `WebAwesomePageConfigurator` injects the CSS/JS bundles, body theme classes, and `angular-awesome` loader module so components hydrate automatically when pages render.
- **Modular extensibility** – A single Maven module (`com.jwebmp.webawesome`) exports the component packages, registers `IPageConfigurator` services, and exposes `TypescriptIndexPageConfigurator` so other plugins can reuse the assets.
- **Testable markup** – Java Micro Harness tests rely on `jwebmp-testlib` to assert rendered HTML and attributes, keeping the wrappers aligned with the WebAwesome semantics.

[Read the 3.16 verification report](docs/verification-3.16.md)

## Getting started
Add the plugin dependency inherited from the main JWebMP BOM and ship the assets via the `WebAwesomePageConfigurator`. Include the dependency in your build:

```xml
<dependency>
  <groupId>com.jwebmp.plugins</groupId>
  <artifactId>web-awesome</artifactId>
</dependency>
```

The configurator adds `angular-awesome@3.16.0` to generated Angular apps. Choose a Web Awesome 3.16.0 runtime for the browser.

- **Public CDN** — call `WebAwesomePageConfigurator.setUseCdn(true)` to emit the versioned public loader and stylesheet.
- **Self-hosted** — install or pack `@awesome.me/webawesome@3.16.0` and serve the full `dist-cdn/` contents. Set `WebAwesomePageConfigurator.setBasePath("/assets/webawesome/")`. Keep chunks, styles, and `assets/grammars/` with the loader. Set the theme and palette paths and body classes as needed, or link your app’s stylesheet separately.
- **Web Awesome kit** — call `setWaKitCode` and select the runtime version in the kit configuration. Kits and explicit base paths take precedence over the public CDN. The default loader path remains relative to the page when no kit, base path, or public CDN is configured.

Set application-wide Font Awesome defaults with `setFaFamily` and `setFaVariant`, or with `data-fa-family` and `data-fa-variant` on the page. [Web Awesome installation](https://webawesome.com/docs/)

## Web Awesome 3.16.0

Use WaAmbiance to derive colours from an image and WaTimeline with WaTimelineItem to display an ordered history. See the [99-tag matrix](docs/compatibility-3.16.md) and [Java examples and migration notes](docs/webawesome-3.16-examples.md).

Use `WaCodeHighlighter` for literal or model-bound source, `WaCounter` for elapsed time and countdowns, `WaLightbox` with `WaLightboxItem` for galleries, and `WaNumberTicker` for animated numbers. See the [Java examples](docs/webawesome-3.15-examples.md) and [migration rules](rules/generative/frontend/jwebmp/webawesome/webawesome-3.15.rules.md).

## Documentation
- Architecture diagrams: `docs/architecture/README.md`
- Change log: `CHANGELOG.md` (tracks Web Awesome **3.16.0**)

## Building & testing
- Requires JDK 25+ and Maven.
- Run `mvn verify` to compile the module, run JUnit regressions, and verify packaging.
- BrowserStack is excluded from the default test classpath—provide credentials via environment variables if you need cross-browser validation.
- Flatten plugin keeps the published POM tidy; dependency versions come from the shared Guiced BOMs.

## Contribution notes
- Use the shared GitHub Actions workflow (`.github/workflows/maven-package.yml`) for CI builds.
- Add tests for new components and features.
- Respect the `.env.example` entry points when adjusting asset paths or theme metadata.

## Legacy materials
Static API snapshots remain under `docs/` and are preserved for reference only. Treat the Markdown-led guides above as the living documentation for the project.
