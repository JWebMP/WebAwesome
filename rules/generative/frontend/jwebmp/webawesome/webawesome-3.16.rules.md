# Generation rules for 3.16.0

Use the [wrapper and directive matrix](../../../../../docs/compatibility-3.16.md) and [Java examples](../../../../../docs/webawesome-3.16-examples.md). Keep one runtime and one stylesheet. Generate bindings from Java and compile standalone templates with strictTemplates. Do not suppress missing imports with schemas.

Use WaElement for new wrappers and preserve CRTP. Write dashed native attributes alongside the matching camelCase input when the directive reflects attributes. Render handlers using parentheses and object values with property bindings. Treat null as removal. Preserve author palette and theme classes.
