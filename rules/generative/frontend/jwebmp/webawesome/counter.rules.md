# Counter

Use `WaCounter` (`wa-counter`), which imports `WaCounterDirective`.

- Set an ISO 8601 date with `setDate` or pass an `Instant` with `setInstant`. `bindDate` accepts a client `Date`, ISO string, or null. With no date, a countdown uses `duration` in milliseconds. An upward counter starts from the time it connects.
- Set `direction`, accessible `label`, `largest-unit`, `smallest-unit`, label `format`, `without-labels`, `delimiter`, and `paused` with the fluent setters. Bind a client function `(value: number, unit: CounterUnit) => string` with `bindValueFormatter`.
- Use `addUnitLabel` for the `years`, `months`, `days`, `hours`, `minutes`, or `seconds` slots and `addFinished` for the finished view. `onFinish` receives `wa-finish` when a running countdown reaches zero. A target date already in the past starts in the `finished` CSS state.
- Style `unit`, `value`, `label`, and `delimiter` with `::part(...)`.
