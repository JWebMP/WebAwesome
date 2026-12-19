# Runtime ownership in 3.16.0

The standard configurator owns the angular-awesome dependency, theme and loader. Pro contributes licensed component wrappers and optional registry configuration. Both plugins use the same custom element registry. WaPage and its navigation shell belong to the standard plugin. Component annotations contribute standalone imports. Native methods return Angular template expressions, while forms use the published directive value accessors.

See the [component matrix](../compatibility-3.16.md) and [examples](../webawesome-3.16-examples.md).
