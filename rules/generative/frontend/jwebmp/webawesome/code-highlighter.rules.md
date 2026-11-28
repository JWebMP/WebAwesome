# Code highlighter

Use `WaCodeHighlighter` (`wa-code-highlighter`), which imports `WaCodeHighlighterDirective` from `angular-awesome`.

- `setCode` binds literal text, including markup, quotes, line breaks, and Angular delimiters. `bindCode` takes an Angular expression. Programmatic code keeps its indentation. Use the default slot for HTML-escaped source and `setWithoutDedent(true)` to preserve its indentation.
- Set `language`, accessible `label`, `without-copy`, `without-dedent`, and `wrap` with the corresponding fluent setters. `onLoad` and `onError` bind the directive outputs for native `wa-load` and `wa-error`.
- The color setters map to `--comment-color`, `--keyword-color`, `--operator-color`, `--string-color`, `--constant-color`, `--function-color`, `--type-color`, `--variable-color`, `--property-color`, `--tag-color`, `--selector-color`, `--inserted-color`, and `--deleted-color`. Style the code with `::part(pre)` and `::part(code)`, and the copy control with `copy-button` or its exported `copy-button__button`, `copy-button__copy-icon`, `copy-button__success-icon`, `copy-button__error-icon`, and `copy-button__feedback` parts. The element exposes `loading`, `error`, and `highlighted` CSS states.
- Register a custom TextMate grammar with `registerCodeGrammar(name, grammar)` from the same Web Awesome runtime used to load the element. In a bundled app it is exported by `@awesome.me/webawesome`. With a browser loader, import it from that loader module. Serve `assets/grammars/` and the accompanying chunks from the same 3.15.0 distribution to support lazy grammar loading.
