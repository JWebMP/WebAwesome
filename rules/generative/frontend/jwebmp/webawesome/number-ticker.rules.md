# Number ticker

Use `WaNumberTicker` (`wa-number-ticker`), which imports `WaNumberTickerDirective`.

- Set `value`, `start-value`, `duration`, `delay`, `easing`, and `eager`. The ticker normally starts on intersection. Changing the value after it starts animates from the displayed number. `restart()` produces an Angular event expression that restarts from `start-value`. `onFinish` receives `wa-finish`.
- The locale follows `lang`. Configure decimal, percent, or currency format, grouping, currency code and display, and the minimum integer digits and the minimum/maximum fraction and significant digit settings exposed by the element. A client callback supplied through `bindValueFormatter` receives the current number and overrides the built-in formatting.
- Use the `:state(counting)` selector while the ticker animates.
