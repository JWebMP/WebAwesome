# Web Awesome 3.16.0 compatibility matrix

The catalogue maps 99 native tags to 79 standard and 20 Pro Java wrappers and their published Angular selectors. **Template** means the Java fixture emits this tag and Angular checks it in a standalone template. The examples in the catalogue template are inert. Only the separate live examples exercise browser behavior.

The reference below distinguishes upstream fields and defaults from Java method names. Use native template references for DOM methods and properties. Bind functions through Angular inputs. Common inherited DOM and lifecycle members are omitted. Legacy attributes still emitted by compatibility setters appear in the final column.

| Tag | Owner | Java | Angular | Check | Legacy attributes |
|---|---|---|---|---|---|
| [wa-accordion](#wa-accordion) | Standard | `WaAccordion` | `WaAccordionDirective` | Template |  |
| [wa-accordion-item](#wa-accordion-item) | Standard | `WaAccordionItem` | `WaAccordionItemDirective` | Template |  |
| [wa-ambiance](#wa-ambiance) | Standard | `WaAmbiance` | `WaAmbianceDirective` | Template |  |
| [wa-animated-image](#wa-animated-image) | Standard | `WaAnimatedImage` | `WaAnimatedImageDirective` | Template |  |
| [wa-animation](#wa-animation) | Standard | `WaAnimation` | `WaAnimationDirective` | Template |  |
| [wa-avatar](#wa-avatar) | Standard | `WaAvatar` | `WaAvatarDirective` | Template |  |
| [wa-badge](#wa-badge) | Standard | `WaBadge` | `WaBadgeDirective` | Template |  |
| [wa-bar-chart](#wa-bar-chart) | Pro | `WaBarChart` | `WaBarChartDirective` | Template |  |
| [wa-breadcrumb](#wa-breadcrumb) | Standard | `WaBreadcrumbs` | `WaBreadcrumbDirective` | Template |  |
| [wa-breadcrumb-item](#wa-breadcrumb-item) | Standard | `WaBreadcrumbItem` | `WaBreadcrumbItemDirective` | Template |  |
| [wa-bubble-chart](#wa-bubble-chart) | Pro | `WaBubbleChart` | `WaBubbleChartDirective` | Template |  |
| [wa-button](#wa-button) | Standard | `WaButton` | `WaButtonDirective` | Template |  |
| [wa-button-group](#wa-button-group) | Standard | `WaButtonGroup` | `WaButtonGroupDirective` | Template | size, variant |
| [wa-callout](#wa-callout) | Standard | `WaCallout` | `WaCalloutDirective` | Template |  |
| [wa-card](#wa-card) | Standard | `WaCard` | `WaCardDirective` | Template | size |
| [wa-carousel](#wa-carousel) | Standard | `WaCarousel` | `WaCarouselDirective` | Template |  |
| [wa-carousel-item](#wa-carousel-item) | Standard | `WaCarouselItem` | `WaCarouselItemDirective` | Template |  |
| [wa-chart](#wa-chart) | Pro | `WaChart` | `WaChartDirective` | Template |  |
| [wa-checkbox](#wa-checkbox) | Standard | `WaCheckbox` | `WaCheckboxDirective` | Template |  |
| [wa-checkbox-group](#wa-checkbox-group) | Standard | `WaCheckboxGroup` | `WaCheckboxGroupDirective` | Template |  |
| [wa-code-highlighter](#wa-code-highlighter) | Standard | `WaCodeHighlighter` | `WaCodeHighlighterDirective` | Template |  |
| [wa-color-picker](#wa-color-picker) | Standard | `WaColorPicker` | `WaColorPickerDirective` | Template |  |
| [wa-combobox](#wa-combobox) | Pro | `WaCombobox` | `WaComboboxComponent` | Template |  |
| [wa-comparison](#wa-comparison) | Standard | `WaComparison` | `WaComparisonDirective` | Template |  |
| [wa-copy-button](#wa-copy-button) | Standard | `WaCopyButton` | `WaCopyButtonDirective` | Template |  |
| [wa-counter](#wa-counter) | Standard | `WaCounter` | `WaCounterDirective` | Template |  |
| [wa-data-grid](#wa-data-grid) | Pro | `WaDataGrid` | `WaDataGridDirective` | Template |  |
| [wa-date-input](#wa-date-input) | Pro | `WaDateInput` | `WaDateInputDirective` | Template |  |
| [wa-date-picker](#wa-date-picker) | Pro | `WaDatePicker` | `WaDatePickerDirective` | Template |  |
| [wa-details](#wa-details) | Standard | `WaDetails` | `WaDetailsDirective` | Template |  |
| [wa-dialog](#wa-dialog) | Standard | `WaDialog` | `WaDialogDirective` | Template | dialog-deny-close, scrolling |
| [wa-divider](#wa-divider) | Standard | `WaDivider` | `WaDividerDirective` | Template |  |
| [wa-doughnut-chart](#wa-doughnut-chart) | Pro | `WaDoughnutChart` | `WaDoughnutChartDirective` | Template |  |
| [wa-drawer](#wa-drawer) | Standard | `WaDrawer` | `WaDrawerDirective` | Template | drawer-deny-close, scrolling |
| [wa-dropdown](#wa-dropdown) | Standard | `WaDropDown` | `WaDropdownDirective` | Template | disabled, hoist, stay-open-on-select, sync, value |
| [wa-dropdown-item](#wa-dropdown-item) | Standard | `WaDropdownItem` | `WaDropdownItemDirective` | Template | submenu-open |
| [wa-file-input](#wa-file-input) | Pro | `WaFileInput` | `WaFileInputDirective` | Template |  |
| [wa-format-bytes](#wa-format-bytes) | Standard | `WaFormatBytes` | `WaFormatBytesDirective` | Template |  |
| [wa-format-date](#wa-format-date) | Standard | `WaFormatDate` | `WaFormatDateDirective` | Template |  |
| [wa-format-number](#wa-format-number) | Standard | `WaFormatNumber` | `WaFormatNumberDirective` | Template |  |
| [wa-icon](#wa-icon) | Standard | `WaIcon` | `WaIconDirective` | Template |  |
| [wa-include](#wa-include) | Standard | `WaInclude` | `WaIncludeDirective` | Template |  |
| [wa-input](#wa-input) | Standard | `WaInput` | `WaInputDirective` | Template |  |
| [wa-intersection-observer](#wa-intersection-observer) | Standard | `WaIntersectionObserver` | `WaIntersectionObserverDirective` | Template |  |
| [wa-known-date](#wa-known-date) | Standard | `WaKnownDate` | `WaKnownDateDirective` | Template |  |
| [wa-lightbox](#wa-lightbox) | Standard | `WaLightbox` | `WaLightboxDirective` | Template |  |
| [wa-lightbox-item](#wa-lightbox-item) | Standard | `WaLightboxItem` | `WaLightboxItemDirective` | Template |  |
| [wa-line-chart](#wa-line-chart) | Pro | `WaLineChart` | `WaLineChartDirective` | Template |  |
| [wa-markdown](#wa-markdown) | Standard | `WaMarkdown` | `WaMarkdownDirective` | Template |  |
| [wa-mutation-observer](#wa-mutation-observer) | Standard | `WaMutationObserver` | `WaMutationObserverDirective` | Template |  |
| [wa-number-input](#wa-number-input) | Standard | `WaNumberInput` | `WaNumberInputDirective` | Template |  |
| [wa-number-ticker](#wa-number-ticker) | Standard | `WaNumberTicker` | `WaNumberTickerDirective` | Template |  |
| [wa-option](#wa-option) | Standard | `WaSelectOption` | `WaOptionComponent` | Template |  |
| [wa-otp-input](#wa-otp-input) | Standard | `WaOtpInput` | `WaOtpInputDirective` | Template |  |
| [wa-page](#wa-page) | Standard | `WaPage` | `WaPageComponent` | Template |  |
| [wa-pagination](#wa-pagination) | Standard | `WaPagination` | `WaPaginationDirective` | Template | size |
| [wa-pie-chart](#wa-pie-chart) | Pro | `WaPieChart` | `WaPieChartDirective` | Template |  |
| [wa-polar-area-chart](#wa-polar-area-chart) | Pro | `WaPolarAreaChart` | `WaPolarAreaChartDirective` | Template |  |
| [wa-popover](#wa-popover) | Standard | `WaPopover` | `WaPopoverDirective` | Template |  |
| [wa-popup](#wa-popup) | Standard | `WaPopup` | `WaPopupDirective` | Template | strategy |
| [wa-progress-bar](#wa-progress-bar) | Standard | `WaProgressBar` | `WaProgressBarDirective` | Template |  |
| [wa-progress-ring](#wa-progress-ring) | Standard | `WaProgressRing` | `WaProgressRingDirective` | Template |  |
| [wa-qr-code](#wa-qr-code) | Standard | `WaQRCode` | `WaQrCodeDirective` | Template |  |
| [wa-radar-chart](#wa-radar-chart) | Pro | `WaRadarChart` | `WaRadarChartDirective` | Template |  |
| [wa-radio](#wa-radio) | Standard | `WaRadio` | `WaRadioDirective` | Template | as-pill, with-end, with-start |
| [wa-radio-group](#wa-radio-group) | Standard | `WaRadioGroup` | `WaRadioGroupDirective` | Template |  |
| [wa-random-content](#wa-random-content) | Standard | `WaRandomContent` | `WaRandomContentDirective` | Template |  |
| [wa-rating](#wa-rating) | Standard | `WaRating` | `WaRatingDirective` | Template |  |
| [wa-relative-time](#wa-relative-time) | Standard | `WaRelativeTime` | `WaRelativeTimeDirective` | Template |  |
| [wa-resize-observer](#wa-resize-observer) | Standard | `WaResizeObserver` | `WaResizeObserverDirective` | Template |  |
| [wa-rich-text-editor](#wa-rich-text-editor) | Pro | `WaRichTextEditor` | `WaRichTextEditorDirective` | Template |  |
| [wa-scatter-chart](#wa-scatter-chart) | Pro | `WaScatterChart` | `WaScatterChartDirective` | Template |  |
| [wa-scroller](#wa-scroller) | Standard | `WaScroller` | `WaScrollerDirective` | Template |  |
| [wa-select](#wa-select) | Standard | `WaSelect` | `WaSelectWrapperComponent` | Template |  |
| [wa-skeleton](#wa-skeleton) | Standard | `WaSkeleton` | `WaSkeletonDirective` | Template |  |
| [wa-slider](#wa-slider) | Standard | `WaRange` | `WaSliderDirective` | Template | required |
| [wa-sparkline](#wa-sparkline) | Pro | `WaSparkline` | `WaSparklineDirective` | Template |  |
| [wa-spinner](#wa-spinner) | Standard | `WaSpinner` | `WaSpinnerDirective` | Template |  |
| [wa-split-panel](#wa-split-panel) | Standard | `WaSplitPanel` | `WaSplitPanelDirective` | Template |  |
| [wa-step](#wa-step) | Standard | `WaStep` | `WaStepDirective` | Template |  |
| [wa-stepper](#wa-stepper) | Standard | `WaStepper` | `WaStepperDirective` | Template |  |
| [wa-switch](#wa-switch) | Standard | `WaSwitch` | `WaSwitchDirective` | Template |  |
| [wa-tab](#wa-tab) | Standard | `WaTab` | `WaTabGroupComponent` | Template |  |
| [wa-tab-group](#wa-tab-group) | Standard | `WaTabGroup` | `WaTabGroupComponent` | Template |  |
| [wa-tab-panel](#wa-tab-panel) | Standard | `WaTabPanel` | `WaTabPanelComponent` | Template |  |
| [wa-tag](#wa-tag) | Standard | `WaTag` | `WaTagDirective` | Template |  |
| [wa-tag-input](#wa-tag-input) | Standard | `WaTagInput` | `WaTagInputDirective` | Template |  |
| [wa-textarea](#wa-textarea) | Standard | `WaTextArea` | `WaTextareaComponent` | Template |  |
| [wa-time-input](#wa-time-input) | Standard | `WaTimeInput` | `WaTimeInputDirective` | Template |  |
| [wa-timeline](#wa-timeline) | Standard | `WaTimeline` | `WaTimelineDirective` | Template |  |
| [wa-timeline-item](#wa-timeline-item) | Standard | `WaTimelineItem` | `WaTimelineItemDirective` | Template |  |
| [wa-toast](#wa-toast) | Pro | `WaToast` | `WaToastDirective` | Template |  |
| [wa-toast-item](#wa-toast-item) | Pro | `WaToastItemElement` | `WaToastItemDirective` | Template |  |
| [wa-tooltip](#wa-tooltip) | Standard | `WaTooltip` | `WaTooltipDirective` | Template | hoist |
| [wa-tree](#wa-tree) | Standard | `WaTree` | `WaTreeDirective` | Template |  |
| [wa-tree-item](#wa-tree-item) | Standard | `WaTreeItem` | `WaTreeItemDirective` | Template |  |
| [wa-video](#wa-video) | Pro | `WaVideo` | `WaVideoDirective` | Template |  |
| [wa-video-playlist](#wa-video-playlist) | Pro | `WaVideoPlaylist` | `WaVideoPlaylistDirective` | Template |  |
| [wa-zoomable-frame](#wa-zoomable-frame) | Standard | `WaZoomableFrame` | `WaZoomableFrameDirective` | Template | max-zoom, min-zoom, pan-x, pan-y |

For the composite WaSplitButton, the dropdown settings share the WaDropDown limitations. Use the trigger button for disabled state. See the [migration guide](webawesome-3.16-examples.md).

## Theme tokens

415 named --wa-* declarations across the distribution stylesheets. Values follow the active theme, palette and cascade.

**border**

`--wa-border-radius-circle`, `--wa-border-radius-l`, `--wa-border-radius-m`, `--wa-border-radius-pill`, `--wa-border-radius-s`, `--wa-border-radius-scale`, `--wa-border-radius-square`, `--wa-border-style`, `--wa-border-width-l`, `--wa-border-width-m`, `--wa-border-width-s`, `--wa-border-width-scale`

**button**

`--wa-button-transform-active`, `--wa-button-transform-hover`

**color**

`--wa-color-blue`, `--wa-color-blue-05`, `--wa-color-blue-10`, `--wa-color-blue-20`, `--wa-color-blue-30`, `--wa-color-blue-40`, `--wa-color-blue-50`, `--wa-color-blue-60`, `--wa-color-blue-70`, `--wa-color-blue-80`, `--wa-color-blue-90`, `--wa-color-blue-95`, `--wa-color-blue-gte-60`, `--wa-color-blue-key`, `--wa-color-blue-on`, `--wa-color-border-loud`, `--wa-color-border-normal`, `--wa-color-border-quiet`, `--wa-color-brand`, `--wa-color-brand-05`, `--wa-color-brand-10`, `--wa-color-brand-20`, `--wa-color-brand-30`, `--wa-color-brand-40`, `--wa-color-brand-50`, `--wa-color-brand-60`, `--wa-color-brand-70`, `--wa-color-brand-80`, `--wa-color-brand-90`, `--wa-color-brand-95`, `--wa-color-brand-border-loud`, `--wa-color-brand-border-normal`, `--wa-color-brand-border-quiet`, `--wa-color-brand-fill-loud`, `--wa-color-brand-fill-normal`, `--wa-color-brand-fill-quiet`, `--wa-color-brand-on`, `--wa-color-brand-on-loud`, `--wa-color-brand-on-normal`, `--wa-color-brand-on-quiet`, `--wa-color-cyan`, `--wa-color-cyan-05`, `--wa-color-cyan-10`, `--wa-color-cyan-20`, `--wa-color-cyan-30`, `--wa-color-cyan-40`, `--wa-color-cyan-50`, `--wa-color-cyan-60`, `--wa-color-cyan-70`, `--wa-color-cyan-80`, `--wa-color-cyan-90`, `--wa-color-cyan-95`, `--wa-color-cyan-gte-60`, `--wa-color-cyan-key`, `--wa-color-cyan-on`, `--wa-color-danger`, `--wa-color-danger-05`, `--wa-color-danger-10`, `--wa-color-danger-20`, `--wa-color-danger-30`, `--wa-color-danger-40`, `--wa-color-danger-50`, `--wa-color-danger-60`, `--wa-color-danger-70`, `--wa-color-danger-80`, `--wa-color-danger-90`, `--wa-color-danger-95`, `--wa-color-danger-border-loud`, `--wa-color-danger-border-normal`, `--wa-color-danger-border-quiet`, `--wa-color-danger-fill-loud`, `--wa-color-danger-fill-normal`, `--wa-color-danger-fill-quiet`, `--wa-color-danger-on`, `--wa-color-danger-on-loud`, `--wa-color-danger-on-normal`, `--wa-color-danger-on-quiet`, `--wa-color-fill-loud`, `--wa-color-fill-normal`, `--wa-color-fill-quiet`, `--wa-color-focus`, `--wa-color-gray`, `--wa-color-gray-05`, `--wa-color-gray-10`, `--wa-color-gray-20`, `--wa-color-gray-30`, `--wa-color-gray-40`, `--wa-color-gray-50`, `--wa-color-gray-60`, `--wa-color-gray-70`, `--wa-color-gray-80`, `--wa-color-gray-90`, `--wa-color-gray-95`, `--wa-color-gray-gte-60`, `--wa-color-gray-key`, `--wa-color-gray-on`, `--wa-color-green`, `--wa-color-green-05`, `--wa-color-green-10`, `--wa-color-green-20`, `--wa-color-green-30`, `--wa-color-green-40`, `--wa-color-green-50`, `--wa-color-green-60`, `--wa-color-green-70`, `--wa-color-green-80`, `--wa-color-green-90`, `--wa-color-green-95`, `--wa-color-green-gte-60`, `--wa-color-green-key`, `--wa-color-green-on`, `--wa-color-indigo`, `--wa-color-indigo-05`, `--wa-color-indigo-10`, `--wa-color-indigo-20`, `--wa-color-indigo-30`, `--wa-color-indigo-40`, `--wa-color-indigo-50`, `--wa-color-indigo-60`, `--wa-color-indigo-70`, `--wa-color-indigo-80`, `--wa-color-indigo-90`, `--wa-color-indigo-95`, `--wa-color-indigo-gte-60`, `--wa-color-indigo-key`, `--wa-color-indigo-on`, `--wa-color-mix-active`, `--wa-color-mix-hover`, `--wa-color-neutral`, `--wa-color-neutral-05`, `--wa-color-neutral-10`, `--wa-color-neutral-20`, `--wa-color-neutral-30`, `--wa-color-neutral-40`, `--wa-color-neutral-50`, `--wa-color-neutral-60`, `--wa-color-neutral-70`, `--wa-color-neutral-80`, `--wa-color-neutral-90`, `--wa-color-neutral-95`, `--wa-color-neutral-border-loud`, `--wa-color-neutral-border-normal`, `--wa-color-neutral-border-quiet`, `--wa-color-neutral-fill-loud`, `--wa-color-neutral-fill-normal`, `--wa-color-neutral-fill-quiet`, `--wa-color-neutral-on`, `--wa-color-neutral-on-loud`, `--wa-color-neutral-on-normal`, `--wa-color-neutral-on-quiet`, `--wa-color-on-loud`, `--wa-color-on-normal`, `--wa-color-on-quiet`, `--wa-color-orange`, `--wa-color-orange-05`, `--wa-color-orange-10`, `--wa-color-orange-20`, `--wa-color-orange-30`, `--wa-color-orange-40`, `--wa-color-orange-50`, `--wa-color-orange-60`, `--wa-color-orange-70`, `--wa-color-orange-80`, `--wa-color-orange-90`, `--wa-color-orange-95`, `--wa-color-orange-gte-60`, `--wa-color-orange-key`, `--wa-color-orange-on`, `--wa-color-overlay-inline`, `--wa-color-overlay-media`, `--wa-color-overlay-modal`, `--wa-color-pink`, `--wa-color-pink-05`, `--wa-color-pink-10`, `--wa-color-pink-20`, `--wa-color-pink-30`, `--wa-color-pink-40`, `--wa-color-pink-50`, `--wa-color-pink-60`, `--wa-color-pink-70`, `--wa-color-pink-80`, `--wa-color-pink-90`, `--wa-color-pink-95`, `--wa-color-pink-gte-60`, `--wa-color-pink-key`, `--wa-color-pink-on`, `--wa-color-purple`, `--wa-color-purple-05`, `--wa-color-purple-10`, `--wa-color-purple-20`, `--wa-color-purple-30`, `--wa-color-purple-40`, `--wa-color-purple-50`, `--wa-color-purple-60`, `--wa-color-purple-70`, `--wa-color-purple-80`, `--wa-color-purple-90`, `--wa-color-purple-95`, `--wa-color-purple-gte-60`, `--wa-color-purple-key`, `--wa-color-purple-on`, `--wa-color-red`, `--wa-color-red-05`, `--wa-color-red-10`, `--wa-color-red-20`, `--wa-color-red-30`, `--wa-color-red-40`, `--wa-color-red-50`, `--wa-color-red-60`, `--wa-color-red-70`, `--wa-color-red-80`, `--wa-color-red-90`, `--wa-color-red-95`, `--wa-color-red-gte-60`, `--wa-color-red-key`, `--wa-color-red-on`, `--wa-color-scheme`, `--wa-color-shadow`, `--wa-color-success`, `--wa-color-success-05`, `--wa-color-success-10`, `--wa-color-success-20`, `--wa-color-success-30`, `--wa-color-success-40`, `--wa-color-success-50`, `--wa-color-success-60`, `--wa-color-success-70`, `--wa-color-success-80`, `--wa-color-success-90`, `--wa-color-success-95`, `--wa-color-success-border-loud`, `--wa-color-success-border-normal`, `--wa-color-success-border-quiet`, `--wa-color-success-fill-loud`, `--wa-color-success-fill-normal`, `--wa-color-success-fill-quiet`, `--wa-color-success-on`, `--wa-color-success-on-loud`, `--wa-color-success-on-normal`, `--wa-color-success-on-quiet`, `--wa-color-surface-border`, `--wa-color-surface-default`, `--wa-color-surface-lowered`, `--wa-color-surface-raised`, `--wa-color-text-link`, `--wa-color-text-normal`, `--wa-color-text-quiet`, `--wa-color-warning`, `--wa-color-warning-05`, `--wa-color-warning-10`, `--wa-color-warning-20`, `--wa-color-warning-30`, `--wa-color-warning-40`, `--wa-color-warning-50`, `--wa-color-warning-60`, `--wa-color-warning-70`, `--wa-color-warning-80`, `--wa-color-warning-90`, `--wa-color-warning-95`, `--wa-color-warning-border-loud`, `--wa-color-warning-border-normal`, `--wa-color-warning-border-quiet`, `--wa-color-warning-fill-loud`, `--wa-color-warning-fill-normal`, `--wa-color-warning-fill-quiet`, `--wa-color-warning-on`, `--wa-color-warning-on-loud`, `--wa-color-warning-on-normal`, `--wa-color-warning-on-quiet`, `--wa-color-yellow`, `--wa-color-yellow-05`, `--wa-color-yellow-10`, `--wa-color-yellow-20`, `--wa-color-yellow-30`, `--wa-color-yellow-40`, `--wa-color-yellow-50`, `--wa-color-yellow-60`, `--wa-color-yellow-70`, `--wa-color-yellow-80`, `--wa-color-yellow-90`, `--wa-color-yellow-95`, `--wa-color-yellow-gte-60`, `--wa-color-yellow-key`, `--wa-color-yellow-on`

**content**

`--wa-content-spacing`

**focus**

`--wa-focus-ring`, `--wa-focus-ring-offset`, `--wa-focus-ring-style`, `--wa-focus-ring-width`

**font**

`--wa-font-family-body`, `--wa-font-family-code`, `--wa-font-family-heading`, `--wa-font-family-longform`, `--wa-font-size-2xl`, `--wa-font-size-2xs`, `--wa-font-size-3xl`, `--wa-font-size-3xs`, `--wa-font-size-4xl`, `--wa-font-size-5xl`, `--wa-font-size-l`, `--wa-font-size-larger`, `--wa-font-size-m`, `--wa-font-size-s`, `--wa-font-size-scale`, `--wa-font-size-smaller`, `--wa-font-size-xl`, `--wa-font-size-xs`, `--wa-font-weight-action`, `--wa-font-weight-body`, `--wa-font-weight-bold`, `--wa-font-weight-code`, `--wa-font-weight-heading`, `--wa-font-weight-light`, `--wa-font-weight-longform`, `--wa-font-weight-normal`, `--wa-font-weight-semibold`

**form**

`--wa-form-control-activated-color`, `--wa-form-control-background-color`, `--wa-form-control-border-color`, `--wa-form-control-border-radius`, `--wa-form-control-border-style`, `--wa-form-control-border-width`, `--wa-form-control-height`, `--wa-form-control-hint-color`, `--wa-form-control-hint-font-weight`, `--wa-form-control-hint-line-height`, `--wa-form-control-label-color`, `--wa-form-control-label-font-weight`, `--wa-form-control-label-line-height`, `--wa-form-control-padding-block`, `--wa-form-control-padding-inline`, `--wa-form-control-placeholder-color`, `--wa-form-control-required-content`, `--wa-form-control-required-content-color`, `--wa-form-control-required-content-offset`, `--wa-form-control-toggle-size`, `--wa-form-control-value-color`, `--wa-form-control-value-font-weight`, `--wa-form-control-value-line-height`

**line**

`--wa-line-height-condensed`, `--wa-line-height-expanded`, `--wa-line-height-normal`

**link**

`--wa-link-decoration-default`, `--wa-link-decoration-hover`

**panel**

`--wa-panel-border-radius`, `--wa-panel-border-style`, `--wa-panel-border-width`

**prose**

`--wa-prose-line-length`, `--wa-prose-rhythm-2xl`, `--wa-prose-rhythm-2xs`, `--wa-prose-rhythm-3xl`, `--wa-prose-rhythm-l`, `--wa-prose-rhythm-m`, `--wa-prose-rhythm-s`, `--wa-prose-rhythm-scale`, `--wa-prose-rhythm-xl`, `--wa-prose-rhythm-xs`

**shadow**

`--wa-shadow-blur-l`, `--wa-shadow-blur-m`, `--wa-shadow-blur-s`, `--wa-shadow-blur-scale`, `--wa-shadow-l`, `--wa-shadow-m`, `--wa-shadow-offset-x-l`, `--wa-shadow-offset-x-m`, `--wa-shadow-offset-x-s`, `--wa-shadow-offset-x-scale`, `--wa-shadow-offset-y-l`, `--wa-shadow-offset-y-m`, `--wa-shadow-offset-y-s`, `--wa-shadow-offset-y-scale`, `--wa-shadow-s`, `--wa-shadow-spread-l`, `--wa-shadow-spread-m`, `--wa-shadow-spread-s`, `--wa-shadow-spread-scale`

**space**

`--wa-space-2xl`, `--wa-space-2xs`, `--wa-space-3xl`, `--wa-space-3xs`, `--wa-space-4xl`, `--wa-space-5xl`, `--wa-space-l`, `--wa-space-m`, `--wa-space-s`, `--wa-space-scale`, `--wa-space-xl`, `--wa-space-xs`

**tooltip**

`--wa-tooltip-arrow-size`, `--wa-tooltip-background-color`, `--wa-tooltip-border-color`, `--wa-tooltip-border-radius`, `--wa-tooltip-border-style`, `--wa-tooltip-border-width`, `--wa-tooltip-content-color`, `--wa-tooltip-font-size`, `--wa-tooltip-line-height`

**transition**

`--wa-transition-easing`, `--wa-transition-fast`, `--wa-transition-normal`, `--wa-transition-slow`


## wa-accordion

[WaAccordion](https://webawesome.com/docs/components/accordion) · Standard · stable

* **Accessible naming and role inputs** `heading-level`
* **Attributes** `mode: 'single' | 'single-collapsible' | 'multiple' = 'multiple'` · `icon-placement: 'start' | 'end' = 'end'` · `heading-level: string = '3'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' | 'plain' = 'outlined'`
* **Methods** `syncIconPlacement() → void` · `syncHeadingLevel() → void` · `syncAppearance() → void` · `expandAll() → void` · `collapseAll() → void`
* **Events** `wa-expand: { item: WaAccordionItem }` · `wa-after-expand: { item: WaAccordionItem }` · `wa-collapse: { item: WaAccordionItem }` · `wa-after-collapse: { item: WaAccordionItem }`
* **Slots** `(default)`
* **Angular outputs** `waExpand` · `wa-expand` · `waAfterExpand` · `wa-after-expand` · `waCollapse` · `wa-collapse` · `waAfterCollapse` · `wa-after-collapse`
* **Angular inputs** `mode` · `iconPlacement` · `headingLevel` · `appearance`
* **Java methods declared here** `collapseAll` · `expandAll`

## wa-accordion-item

[WaAccordionItem](https://webawesome.com/docs/components/accordion) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `label: string = ''` · `expanded: boolean = false` · `disabled: boolean = false`
* **Methods** `expand() → Promise<void>` · `collapse() → Promise<void>` · `toggle() → Promise<void>` · `focus(options: FocusOptions) → void`
* **Slots** `(default)` · `label` · `icon`
* **CSS variables** `--spacing = var(--wa-space-m)` · `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)` · `--easing = var(--wa-transition-easing)`
* **Parts** `base` · `accordion-item` · `heading` · `button` · `label` · `icon` · `panel` · `content`
* **States** `animating`
* **Part migrations** `base → accordion-item`
* **Angular outputs** `openChange`
* **Angular inputs** `label` · `expanded` · `disabled` · `spacing` · `showDuration` · `hideDuration` · `easing` · `dividerColor`
* **Java methods declared here** `collapse` · `expand` · `focus` · `toggle`

## wa-ambiance

[WaAmbiance](https://webawesome.com/docs/components/ambiance) · Standard · experimental

* **Attributes** `recolor: 'brand' | undefined`
* **Other fields** `palette: { color: string; on: string; proportion: number }[]` · `accent: { color: string; on: string; proportion: number } | null` · `lightest: { color: string; on: string; proportion: number } | null` · `darkest: { color: string; on: string; proportion: number } | null`
* **Events** `wa-load` · `wa-error`
* **Slots** `(default)`
* **CSS variables** `--ambiance-1 = var(--wa-color-neutral-fill-quiet)` · `--ambiance-2 = var(--wa-color-neutral-fill-quiet)` · `--ambiance-3 = var(--wa-color-neutral-fill-quiet)` · `--ambiance-4 = var(--wa-color-neutral-fill-quiet)` · `--ambiance-5 = var(--wa-color-neutral-fill-quiet)` · `--ambiance-on-1 = var(--wa-color-neutral-on-quiet)` · `--ambiance-on-2 = var(--wa-color-neutral-on-quiet)` · `--ambiance-on-3 = var(--wa-color-neutral-on-quiet)` · `--ambiance-on-4 = var(--wa-color-neutral-on-quiet)` · `--ambiance-on-5 = var(--wa-color-neutral-on-quiet)` · `--ambiance-accent = var(--wa-color-brand-fill-loud)` · `--ambiance-on-accent = var(--wa-color-brand-on-loud)` · `--ambiance-lightest = var(--wa-color-neutral-95)` · `--ambiance-on-lightest = var(--wa-color-neutral-05)` · `--ambiance-darkest = var(--wa-color-neutral-05)` · `--ambiance-on-darkest = var(--wa-color-neutral-95)`
* **States** `loaded` · `error`
* **Angular outputs** `waLoad` · `waError`
* **Angular inputs** `recolor`
* **Java methods declared here** `Color` · `accent` · `addSource` · `darkest` · `lightest` · `onError` · `onLoad` · `palette` · `setAmbiance1` · `setAmbiance2` · `setAmbiance3` · `setAmbiance4` · `setAmbiance5` · `setAmbianceAccent` · `setAmbianceDarkest` · `setAmbianceLightest` · `setAmbianceOn1` · `setAmbianceOn2` · `setAmbianceOn3` · `setAmbianceOn4` · `setAmbianceOn5` · `setAmbianceOnAccent` · `setAmbianceOnDarkest` · `setAmbianceOnLightest` · `setRecolor`

## wa-animated-image

[WaAnimatedImage](https://webawesome.com/docs/components/animated-image) · Standard · stable

* **Accessible naming and role inputs** `alt`
* **Attributes** `src: string` · `alt: string` · `play: boolean`
* **Other fields** `animatedImage: HTMLImageElement` · `frozenFrame: string` · `isLoaded: boolean = false`
* **Events** `wa-load` · `wa-error`
* **Slots** `play-icon` · `pause-icon`
* **CSS variables** `--control-box-size` · `--icon-size`
* **Parts** `control-box`
* **Angular outputs** `wa-load` · `wa-error`
* **Angular inputs** `src` · `alt` · `play` · `iconSize` · `controlBoxSize`
* **Java methods declared here** `setAlt` · `setControlBoxSize` · `setIconSize` · `setPlay` · `setSrc`

## wa-animation

[WaAnimation](https://webawesome.com/docs/components/animation) · Standard · stable

* **Attributes** `name: string = 'none'` · `play: boolean = false` · `delay: number = 0` · `direction: PlaybackDirection = 'normal'` · `duration: number = 1000` · `easing: string = 'linear'` · `end-delay: number = 0` · `fill: FillMode = 'auto'` · `iterations: number = Infinity` · `iteration-start: number = 0` · `playback-rate: number = 1`
* **Other fields** `defaultSlot: Promise<HTMLSlotElement>` · `keyframes: Keyframe[] | undefined` · `currentTime: CSSNumberish`
* **Methods** `cancel() → void` · `finish() → void`
* **Events** `wa-cancel` · `wa-finish` · `wa-start`
* **Slots** `(default)`
* **Angular outputs** `waStart` · `wa-start` · `waFinish` · `wa-finish` · `waCancel` · `wa-cancel`
* **Angular inputs** `name` · `play` · `delay` · `duration` · `easing` · `direction` · `iterations` · `iterationStart` · `endDelay` · `fill` · `playbackRate` · `keyframes` · `currentTime` · `controlBoxSize` · `iconSize`
* **Java methods declared here** `setControlBoxSize` · `setCurrentTime` · `setDelay` · `setDirection` · `setDuration` · `setEasingEffect` · `setEndDelay` · `setFill` · `setIconSize` · `setIterationStart` · `setIterations` · `setKeyframes` · `setPlay` · `setPlaybackRate`

## wa-avatar

[WaAvatar](https://webawesome.com/docs/components/avatar) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `image: string = ''` · `label: string = ''` · `initials: string = ''` · `loading: 'eager' | 'lazy' = 'eager'` · `shape: 'circle' | 'square' | 'rounded' = 'circle'`
* **Events** `wa-error`
* **Slots** `icon`
* **CSS variables** `--size`
* **Parts** `icon` · `initials` · `image`
* **Angular outputs** `image` · `label` · `initials` · `shape` · `loading` · `fontSize` · `size` · `backgroundColor` · `textColor`
* **Angular inputs** `image` · `label` · `initials` · `shape` · `loading` · `fontSize` · `size` · `backgroundColor` · `textColor`
* **Java methods declared here** `setIcon` · `setImage` · `setInitials` · `setLabel` · `setLazy` · `setShape`

## wa-badge

[WaBadge](https://webawesome.com/docs/components/badge) · Standard · stable

* **Attributes** `variant: 'brand' | 'neutral' | 'success' | 'warning' | 'danger' = 'brand'` · `appearance: 'accent' | 'filled' | 'outlined' | 'filled-outlined' = 'accent'` · `pill: boolean = false` · `attention: 'none' | 'pulse' | 'bounce' = 'none'`
* **Slots** `(default)` · `start` · `end`
* **CSS variables** `--pulse-color`
* **Parts** `base` · `badge` · `start` · `end`
* **Part migrations** `base → badge`
* **Angular outputs** `variant` · `appearance` · `pill` · `pulse` · `attention` · `fontSize` · `backgroundColor` · `borderColor` · `textColor` · `pulseColor`
* **Angular inputs** `variant` · `appearance` · `pill` · `pulse` · `attention` · `fontSize` · `backgroundColor` · `borderColor` · `textColor` · `pulseColor`
* **Java methods declared here** `setAppearance` · `setAttention` · `setBackgroundColor` · `setBorderColor` · `setFontSize` · `setPill` · `setPulse` · `setPulseColor` · `setTextColor` · `setVariant`

## wa-bar-chart

[WaBarChart](https://webawesome.com/docs/components/bar-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Attributes** `orientation: 'vertical' | 'horizontal' = 'vertical'`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-breadcrumb

[WaBreadcrumbs](https://webawesome.com/docs/components/breadcrumb) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `label: string = ''`
* **Other fields** `defaultSlot: HTMLSlotElement` · `separatorSlot: HTMLSlotElement`
* **Slots** `(default)` · `separator`
* **Parts** `base` · `breadcrumb`
* **Part migrations** `base → breadcrumb`
* **Angular outputs** `label`
* **Angular inputs** `label`
* **Java methods declared here** `setLabel` · `setSeparator`

## wa-breadcrumb-item

[WaBreadcrumbItem](https://webawesome.com/docs/components/breadcrumb-item) · Standard · stable

* **Attributes** `href: string | undefined` · `target: '_blank' | '_parent' | '_self' | '_top' | undefined` · `rel: string = 'noreferrer noopener'`
* **Other fields** `defaultSlot: HTMLSlotElement`
* **Methods** `hrefChanged() → void`
* **Slots** `(default)` · `start` · `end` · `separator`
* **Parts** `label` · `start` · `end` · `separator`
* **Angular outputs** `href` · `target` · `rel` · `data-dialog` · `dialog` · `dataDialog`
* **Angular inputs** `href` · `target` · `rel` · `data-dialog` · `dialog` · `dataDialog`
* **Java methods declared here** `setEnd` · `setHref` · `setRel` · `setSeparator` · `setStart` · `setTarget`

## wa-bubble-chart

[WaBubbleChart](https://webawesome.com/docs/components/bubble-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-button

[WaButton](https://webawesome.com/docs/components/button) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Attributes** `title: string = ''` · `variant: 'neutral' | 'brand' | 'success' | 'warning' | 'danger' = 'neutral'` · `appearance: 'accent' | 'filled' | 'outlined' | 'filled-outlined' | 'plain' = 'accent'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `with-caret: boolean = false` · `with-start: boolean = false` · `with-end: boolean = false` · `loading: boolean = false` · `pill: boolean = false` · `type: 'button' | 'submit' | 'reset' = 'button'` · `value: string` · `href: string` · `target: '_blank' | '_parent' | '_self' | '_top'` · `rel: string | undefined` · `download: string | undefined` · `formaction: string` · `formenctype: 'application/x-www-form-urlencoded' | 'multipart/form-data' | 'text/plain'` · `formmethod: 'post' | 'get'` · `formnovalidate: boolean` · `formtarget: '_self' | '_blank' | '_parent' | '_top' | string`
* **Other fields** `button: HTMLButtonElement | HTMLLinkElement` · `labelSlot: HTMLSlotElement` · `invalid: boolean = false` · `isIconButton: boolean = false`
* **Methods** `click() → void` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `blur` · `focus` · `wa-invalid`
* **Slots** `(default)` · `start` · `end`
* **Parts** `base` · `button` · `start` · `label` · `end` · `caret` · `spinner`
* **States** `disabled` · `icon-button` · `link` · `loading` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `base → button`
* **Angular outputs** `waBlur` · `wa-blur` · `waFocus` · `wa-focus` · `waInvalid` · `wa-invalid`
* **Angular inputs** `variant` · `appearance` · `size` · `pill` · `withCaret` · `caret` · `disabled` · `loading` · `withStart` · `withEnd` · `type` · `name` · `value` · `href` · `target` · `rel` · `download` · `form` · `formAction` · `formEnctype` · `formMethod` · `formNoValidate` · `formTarget` · `color` · `backgroundColor` · `fontSize` · `data-dialog` · `dialog` · `dataDialog`
* **Java methods declared here** `setAppearance` · `setAsLink` · `setBlurEvent` · `setCaret` · `setDisabled` · `setFocusEvent` · `setFormAction` · `setFormEnctype` · `setFormId` · `setFormMethod` · `setFormNoValidate` · `setFormTarget` · `setInvalidEvent` · `setLoading` · `setPill` · `setPrefix` · `setSize` · `setSuffix` · `setType` · `setVariant` · `setWithEnd` · `setWithStart`

## wa-button-group

[WaButtonGroup](https://webawesome.com/docs/components/button-group) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `label: string = ''` · `orientation: 'horizontal' | 'vertical' = 'horizontal'`
* **Other fields** `defaultSlot: HTMLSlotElement` · `disableRole: boolean = false` · `hasOutlined: boolean = false`
* **Slots** `(default)`
* **Parts** `base` · `button-group`
* **Part migrations** `base → button-group`
* **Angular outputs** `label` · `size` · `variant` · `orientation`
* **Angular inputs** `label` · `size` · `variant` · `orientation`
* **Java methods declared here** `setLabel` · `setOrientation` · `setSize` · `setVariant`

## wa-callout

[WaCallout](https://webawesome.com/docs/components/callout) · Standard · stable

* **Attributes** `variant: 'brand' | 'neutral' | 'success' | 'warning' | 'danger' = 'brand'` · `appearance: 'accent' | 'filled' | 'outlined' | 'plain' | 'filled-outlined'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'`
* **Slots** `(default)` · `icon`
* **Parts** `icon` · `message`
* **Angular outputs** `variant` · `appearance` · `size`
* **Angular inputs** `variant` · `appearance` · `size`
* **Java methods declared here** `setAppearance` · `setIcon` · `setSize` · `setVariant`

## wa-card

[WaCard](https://webawesome.com/docs/components/card) · Standard · stable

* **Attributes** `appearance: 'accent' | 'filled' | 'outlined' | 'filled-outlined' | 'plain' = 'outlined'` · `with-header: boolean = false` · `with-media: boolean = false` · `with-footer: boolean = false` · `with-header-actions: boolean = false` · `with-footer-actions: boolean = false` · `orientation: 'horizontal' | 'vertical' = 'vertical'`
* **Slots** `(default)` · `header` · `footer` · `media` · `actions` · `header-actions` · `footer-actions`
* **CSS variables** `--spacing = var(--wa-space-l)`
* **Parts** `media` · `header` · `body` · `footer` · `actions`
* **Angular outputs** `appearance` · `size` · `withHeader` · `withImage` · `withMedia` · `withFooter` · `orientation` · `color` · `backgroundColor` · `fontSize` · `borderRadius` · `borderColor` · `innerBorderColor` · `borderWidth` · `spacing`
* **Angular inputs** `appearance` · `size` · `withHeader` · `withImage` · `withMedia` · `withFooter` · `orientation` · `color` · `backgroundColor` · `fontSize` · `borderRadius` · `borderColor` · `innerBorderColor` · `borderWidth` · `spacing`
* **Java methods declared here** `setAppearance` · `setBackgroundColor` · `setBorderColor` · `setBorderRadius` · `setBorderWidth` · `setColor` · `setFontSize` · `setInnerBorderColor` · `setOrientation` · `setSize` · `setSpacing` · `setWithFooter` · `setWithHeader` · `setWithImage` · `setWithMedia` · `withBody` · `withFooter` · `withHeader` · `withImage` · `withSubText` · `withText` · `withWidth`

## wa-carousel

[WaCarousel](https://webawesome.com/docs/components/carousel) · Standard · experimental

* **Attributes** `loop: boolean = false` · `navigation: boolean = false` · `pagination: boolean = false` · `autoplay: boolean = false` · `autoplay-interval: number = 3000` · `slides-per-page: number = 1` · `slides-per-move: number = 1` · `orientation: 'horizontal' | 'vertical' = 'horizontal'` · `mouse-dragging: boolean = false`
* **Other fields** `scrollContainer: HTMLElement` · `paginationContainer: HTMLElement` · `activeSlide: number = 0` · `scrolling: boolean = false` · `dragging: boolean = false` · `awaitingInitialPosition: boolean = false`
* **Methods** `initializeSlides() → void` · `updateSlidesSnap() → void` · `previous(behavior: ScrollBehavior = 'smooth') → void` · `next(behavior: ScrollBehavior = 'smooth') → void` · `addSlide(slide: WaCarouselItem) → void` · `removeSlide(index: number) → void` · `goToSlide(index: number, behavior: ScrollBehavior = 'smooth') → void`
* **Events** `wa-slide-change: { index: number, slide: WaCarouselItem }`
* **Slots** `(default)` · `next-icon` · `previous-icon`
* **CSS variables** `--aspect-ratio = 16/9` · `--scroll-hint` · `--slide-gap = var(--wa-space-m)`
* **Parts** `base` · `carousel` · `scroll-container` · `pagination` · `pagination-item` · `pagination-item-active` · `navigation` · `navigation-button` · `navigation-button-previous` · `navigation-button-next`
* **Part migrations** `base → carousel`
* **Angular outputs** `wa-slide-change` · `waSlideChange`
* **Angular inputs** `loop` · `navigation` · `pagination` · `autoplay` · `mouseDragging` · `autoplayInterval` · `slidesPerPage` · `slidesPerMove` · `orientation`
* **Java methods declared here** `addSlide` · `goToSlide` · `next` · `previous` · `removeSlide` · `setAutoplay` · `setAutoplayInterval` · `setLoop` · `setMouseDragging` · `setNavigation` · `setNextIcon` · `setOrientation` · `setPagination` · `setPreviousIcon` · `setSlidesPerMove` · `setSlidesPerPage`

## wa-carousel-item

[WaCarouselItem](https://webawesome.com/docs/components/carousel-item) · Standard · experimental

* **Slots** `(default)`
* **CSS variables** `--aspect-ratio`
* **Java methods declared here** `addImage`

## wa-chart

[WaChart](https://webawesome.com/docs/components/chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Attributes** `label: string | null = null` · `description: string | null = null` · `type: ChartType = 'bar'` · `x-label: string | null = null` · `y-label: string | null = null` · `legend-position: LayoutPosition | 'start' | 'end' = 'top'` · `stacked: boolean = false` · `index-axis: 'x' | 'y' = 'x'` · `grid: 'x' | 'y' | 'both' | 'none' = 'both'` · `min: number | null = null` · `max: number | null = null` · `without-animation: boolean = false` · `without-legend: boolean = false` · `without-tooltip: boolean = false` · `plugins: array = []`
* **Other fields** `config: ChartJS['config']` · `chart: null | ChartJS = null`
* **Methods** `scheduleRenderChart() → void`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `type` · `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `type` · `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Java methods declared here** `setConfig` · `setPlugins`

## wa-checkbox

[WaCheckbox](https://webawesome.com/docs/components/checkbox) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `hint`
* **Attributes** `title: string = ''` · `value: string | null` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `indeterminate: boolean = false` · `checked: boolean` · `required: boolean = false` · `hint: string = ''`
* **Other fields** `_checked: boolean | null = null` · `checked`
* **Methods** `click() → void` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `change: Event` · `blur` · `focus` · `input` · `wa-invalid`
* **Slots** `(default)` · `hint`
* **CSS variables** `--checked-icon-color` · `--checked-icon-scale`
* **Parts** `base` · `checkbox` · `control` · `checked-icon` · `indeterminate-icon` · `label` · `hint`
* **States** `checked` · `disabled` · `indeterminate` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `base → checkbox`
* **Angular outputs** `checkedChange` · `waInput` · `wa-input` · `waBlur` · `wa-blur` · `waFocus` · `wa-focus` · `waChange` · `wa-change` · `waInvalid` · `wa-invalid`
* **Angular inputs** `data-dialog` · `dialog` · `dataDialog` · `checked` · `value` · `name` · `form` · `hint` · `disabled` · `required` · `indeterminate` · `size` · `backgroundColor` · `backgroundColorChecked` · `borderColor` · `borderColorChecked` · `borderRadius` · `borderStyle` · `borderWidth` · `boxShadow` · `checkedIconColor` · `checkedIconScale` · `toggleSize`
* **Java methods declared here** `bind` · `blur` · `click` · `focus` · `setBackgroundColor` · `setBackgroundColorChecked` · `setBorderColor` · `setBorderColorChecked` · `setBorderRadius` · `setBorderStyle` · `setBorderWidth` · `setBoxShadow` · `setChecked` · `setCheckedIconColor` · `setCustomValidity` · `setDisabled` · `setForm` · `setHint` · `setIndeterminate` · `setRequired` · `setSize` · `setToggleSize` · `setValue`

## wa-checkbox-group

[WaCheckboxGroup](https://webawesome.com/docs/components/checkbox-group) · Standard · stable

* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `label: string = ''` · `hint: string = ''` · `orientation: 'horizontal' | 'vertical' = 'vertical'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl'` · `required: boolean = false` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Slots** `(default)` · `label` · `hint`
* **CSS variables** `--gap = 0.75em`
* **Parts** `form-control` · `form-control-label` · `form-control-input` · `hint`
* **Angular outputs** `label` · `hint` · `orientation` · `size` · `required` · `withLabel` · `withHint` · `styleGap`
* **Angular inputs** `label` · `hint` · `orientation` · `size` · `required` · `withLabel` · `withHint` · `styleGap`
* **Java methods declared here** `setHint` · `setLabel` · `setOrientation` · `setRequired` · `setSize` · `setStyleGap` · `setWithHint` · `setWithLabel`

## wa-code-highlighter

[WaCodeHighlighter](https://webawesome.com/docs/components/code-highlighter) · Standard · experimental

* **Accessible naming and role inputs** `label`
* **Attributes** `code: string = ''` · `language: string = ''` · `label: string = ''` · `without-copy: boolean = false` · `without-dedent: boolean = false` · `wrap: boolean = false`
* **Events** `wa-load` · `wa-error`
* **Slots** `(default)`
* **CSS variables** `--comment-color = light-dark(var(--wa-color-gray-40), var(--wa-color-gray-60))` · `--keyword-color = light-dark(var(--wa-color-purple-40), var(--wa-color-purple-60))` · `--operator-color = light-dark(var(--wa-color-gray-30), var(--wa-color-gray-80))` · `--string-color = light-dark(var(--wa-color-green-40), var(--wa-color-green-60))` · `--constant-color = light-dark(var(--wa-color-orange-40), var(--wa-color-orange-60))` · `--function-color = light-dark(var(--wa-color-blue-40), var(--wa-color-blue-60))` · `--type-color = light-dark(var(--wa-color-blue-40), var(--wa-color-blue-60))` · `--variable-color = light-dark(var(--wa-color-blue-40), var(--wa-color-blue-60))` · `--property-color = light-dark(var(--wa-color-blue-40), var(--wa-color-blue-60))` · `--tag-color = light-dark(var(--wa-color-purple-40), var(--wa-color-purple-60))` · `--selector-color = light-dark(var(--wa-color-purple-40), var(--wa-color-purple-60))` · `--inserted-color = light-dark(var(--wa-color-green-40), var(--wa-color-green-60))` · `--deleted-color = light-dark(var(--wa-color-red-40), var(--wa-color-red-60))`
* **Parts** `pre` · `code` · `copy-button` · `copy-button__button` · `copy-button__copy-icon` · `copy-button__success-icon` · `copy-button__error-icon` · `copy-button__feedback`
* **States** `loading` · `error` · `highlighted`
* **Angular outputs** `waLoad` · `waError`
* **Angular inputs** `language` · `label` · `withoutCopy` · `withoutDedent` · `wrap` · `code` · `commentColor` · `keywordColor` · `operatorColor` · `stringColor` · `constantColor` · `functionColor` · `typeColor` · `variableColor` · `propertyColor` · `tagColor` · `selectorColor` · `insertedColor` · `deletedColor`
* **Java methods declared here** `bindCode` · `onError` · `onLoad` · `setCode` · `setCommentColor` · `setConstantColor` · `setDeletedColor` · `setFunctionColor` · `setInsertedColor` · `setKeywordColor` · `setLabel` · `setLanguage` · `setOperatorColor` · `setPropertyColor` · `setSelectorColor` · `setStringColor` · `setTagColor` · `setTypeColor` · `setVariableColor` · `setWithoutCopy` · `setWithoutDedent` · `setWrap`

## wa-color-picker

[WaColorPicker](https://webawesome.com/docs/components/color-picker) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string | null` · `with-label: boolean = false` · `with-hint: boolean = false` · `label: string = ''` · `hint: string = ''` · `format: 'hex' | 'rgb' | 'hsl' | 'hsv' = 'hex'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `placement: | 'top' | 'top-start' | 'top-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'right' | 'right-start' | 'right-end' | 'left' | 'left-start' | 'left-end' = 'bottom-start'` · `without-format-toggle: boolean = false` · `open: boolean = false` · `opacity: boolean = false` · `uppercase: boolean = false` · `swatches: string | string[] | WaColorPickerSwatch[] = ''` · `required: boolean = false`
* **Other fields** `base: HTMLElement` · `triggerLabel: HTMLElement` · `triggerButton: HTMLButtonElement` · `validationTarget` · `popup: WaPopup` · `previewButton: HTMLButtonElement` · `trigger: HTMLButtonElement` · `value`
* **Methods** `getHexString(hue: number, saturation: number, brightness: number, alpha = 100) → string` · `focus(options: FocusOptions) → void` · `blur() → void` · `getFormattedValue(format: 'hex' | 'hexa' | 'rgb' | 'rgba' | 'hsl' | 'hsla' | 'hsv' | 'hsva' = 'hex') → string` · `updateAccessibleTrigger() → void` · `show() → Promise<void>` · `hide() → Promise<void>` · `addOpenListeners() → void` · `removeOpenListeners() → void`
* **Events** `change: Event` · `input: InputEvent` · `wa-show: CustomEvent` · `wa-after-show: CustomEvent` · `wa-hide: CustomEvent` · `wa-after-hide: CustomEvent` · `blur` · `focus` · `wa-invalid`
* **Slots** `label` · `hint`
* **CSS variables** `--grid-width` · `--grid-height` · `--grid-handle-size` · `--slider-height` · `--slider-handle-size`
* **Parts** `base` · `color-picker` · `trigger` · `trigger-container` · `form-control` · `form-control-label` · `form-control-input` · `hint` · `swatches` · `swatch` · `grid` · `grid-handle` · `slider` · `slider-handle` · `hue-slider` · `hue-slider-handle` · `opacity-slider` · `opacity-slider-handle` · `preview` · `input` · `eyedropper-button` · `eyedropper-button__base` · `eyedropper-button__button` · `eyedropper-button__start` · `eyedropper-button__label` · `eyedropper-button__end` · `eyedropper-button__caret` · `format-button` · `format-button__base` · `format-button__button` · `format-button__start` · `format-button__label` · `format-button__end` · `format-button__caret`
* **States** `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `base → color-picker` · `eyedropper-button__base → eyedropper-button__button` · `format-button__base → format-button__button`
* **Angular outputs** `waChange` · `wa-change` · `waInput` · `wa-input` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waInvalid` · `wa-invalid` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `valueChange`
* **Angular inputs** `label` · `hint` · `value` · `format` · `withoutFormatToggle` · `opacity` · `uppercase` · `size` · `disabled` · `required` · `pattern` · `minlength` · `maxlength` · `name` · `form` · `swatches` · `placement` · `withLabel` · `withHint` · `color` · `backgroundColor` · `fontSize` · `swatchSize` · `swatchSpacing` · `borderRadius` · `dropdownWidth` · `dropdownHeight`
* **Java methods declared here** `bind` · `blur` · `focus` · `getFormattedValue` · `getHexString` · `reportValidity` · `setBorderRadius` · `setDisabled` · `setDropdownHeight` · `setDropdownWidth` · `setForm` · `setFormat` · `setHint` · `setHintSlot` · `setLabel` · `setLabelSlot` · `setNoFormatToggle` · `setOpacity` · `setPlacement` · `setRequired` · `setSize` · `setSwatchSize` · `setSwatchSpacing` · `setSwatches` · `setUppercase` · `setValue` · `setWithHint` · `setWithLabel`

## wa-combobox

[WaCombobox](https://webawesome.com/docs/components/combobox) · Pro · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `placeholder: string = ''` · `multiple: boolean = false` · `max-options-visible: number = 3` · `with-clear: boolean = false` · `open: boolean = false` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `placement: 'top' | 'bottom' = 'bottom'` · `hint: string = ''` · `with-label: boolean = false` · `with-hint: boolean = false` · `required: boolean = false` · `allow-custom-value: boolean = false` · `allow-create: boolean = false` · `server: boolean = false` · `loading: boolean = false` · `filter-debounce: number = 250` · `autocapitalize: 'off' | 'none' | 'on' | 'sentences' | 'words' | 'characters'` · `autocorrect: boolean` · `inputmode: 'none' | 'text' | 'decimal' | 'numeric' | 'tel' | 'search' | 'email' | 'url'` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `spellcheck: boolean = false`
* **Other fields** `popup: WaPopup` · `combobox: HTMLSlotElement` · `comboboxInput: HTMLInputElement` · `valueInput: HTMLInputElement` · `listbox: HTMLSlotElement` · `validationTarget` · `currentOption: WaOption | undefined` · `selectedOptions: WaOption[] = []` · `filteredOptions: WaOption[] = []` · `inputValue: string = ''` · `defaultValue` · `filter: ((option: WaOption, query: string) => boolean) | null = null` · `dataSource: | ((request: ComboboxRequest) => Promise<ComboboxOptions> | ComboboxOptions) | null = null` · `getTag: (option: WaOption, index: number) => TemplateResult | string | HTMLElement`
* **Methods** `reload() → Promise<void>` · `show() → Promise<void>` · `hide() → Promise<void>` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `input: InputEvent` · `change: Event` · `request: WaOptionsRequestEvent` · `focus` · `blur` · `wa-clear` · `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide` · `wa-create` · `wa-invalid` · `wa-options-request` · `wa-options-error`
* **Slots** `(default)` · `label` · `start` · `end` · `clear-icon` · `expand-icon` · `hint` · `loading` · `no-results` · `empty` · `error`
* **CSS variables** `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)` · `--tag-max-size = 10ch`
* **Parts** `form-control` · `form-control-label` · `label` · `form-control-input` · `hint` · `combobox` · `start` · `end` · `combobox-input` · `listbox` · `tags` · `tag` · `tag__content` · `tag__remove-button` · `tag__remove-button__base` · `tag__remove-button__button` · `clear-button` · `expand-icon` · `spinner` · `status` · `loading` · `no-results` · `empty` · `error`
* **States** `blank` · `disabled` · `loading` · `showing-loading-row` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `tag__remove-button__base → tag__remove-button__button`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waClear` · `wa-clear` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waInvalid` · `wa-invalid` · `waCreate` · `wa-create` · `valueChange` · `waOptionsRequest` · `wa-options-request` · `waOptionsError` · `wa-options-error`
* **Angular inputs** `value` · `name` · `label` · `hint` · `placeholder` · `appearance` · `pill` · `withClear` · `disabled` · `multiple` · `size` · `placement` · `required` · `maxOptionsVisible` · `withLabel` · `withHint` · `allowCustomValue` · `allowCreate` · `open` · `inputValue` · `autocomplete` · `autocapitalize` · `autocorrect` · `inputmode` · `enterkeyhint` · `spellcheck` · `validationTarget` · `filter` · `dataSource` · `server` · `loading` · `filterDebounce` · `getTag` · `valueField` · `trackBy` · `backgroundColor` · `borderColor` · `borderWidth` · `boxShadow` · `backgroundColorCurrent` · `backgroundColorHover` · `textColorCurrent` · `textColorHover`
* **Java methods declared here** `bindDataSource` · `bindLoading` · `reload` · `setAllowCreate` · `setAutocapitalize` · `setAutocorrect` · `setBlurEvent` · `setChangeEvent` · `setClearEvent` · `setClearIcon` · `setClearable` · `setCreateEvent` · `setDisabled` · `setEmptySlot` · `setEnd` · `setEnterkeyhint` · `setErrorSlot` · `setFilterDebounce` · `setFocusEvent` · `setForm` · `setHideEvent` · `setHint` · `setInputEvent` · `setInputValue` · `setInputmode` · `setLabel` · `setLoading` · `setLoadingSlot` · `setMultiple` · `setNoResultsSlot` · `setOpen` · `setOptionsErrorEvent` · `setOptionsRequestEvent` · `setPlaceholder` · `setRequired` · `setServer` · `setShowEvent` · `setSize` · `setSpellcheck` · `setStart` · `setValue`

## wa-comparison

[WaComparison](https://webawesome.com/docs/components/comparison) · Standard · stable

* **Attributes** `position: number = 50`
* **Events** `change: Event`
* **Slots** `before` · `after` · `handle`
* **CSS variables** `--divider-width` · `--handle-size`
* **Parts** `base` · `comparison` · `before` · `after` · `divider` · `handle`
* **States** `dragging`
* **Part migrations** `base → comparison`
* **Angular outputs** `wa-change`
* **Angular inputs** `position` · `dividerColor` · `dividerWidth` · `handleColor` · `handleSize`
* **Java methods declared here** `setDividerColor` · `setDividerWidth` · `setHandleColor` · `setHandleSize` · `setIcon` · `setImage1` · `setImage2` · `setPosition`

## wa-copy-button

[WaCopyButton](https://webawesome.com/docs/components/copy) · Standard · stable

* **Attributes** `value: string = ''` · `from: string = ''` · `disabled: boolean = false` · `copy-label: string = ''` · `success-label: string = ''` · `error-label: string = ''` · `feedback-duration: number = 1000` · `tooltip-placement: 'top' | 'right' | 'bottom' | 'left' = 'top'` · `tooltip: 'full' | 'copy' | 'none' = 'full'`
* **Other fields** `copyIcon: HTMLSlotElement` · `successIcon: HTMLSlotElement` · `errorIcon: HTMLSlotElement` · `defaultSlot: HTMLSlotElement` · `shadowTooltip: WaTooltip` · `isCopying: boolean = false` · `status: 'rest' | 'success' | 'error' = 'rest'` · `hasCustomTrigger: boolean = false`
* **Events** `wa-copy` · `wa-error`
* **Slots** `(default)` · `copy-icon` · `success-icon` · `error-icon`
* **Parts** `button` · `copy-icon` · `success-icon` · `error-icon` · `feedback` · `copy-button`
* **States** `success` · `error`
* **Angular outputs** `wa-copy` · `wa-error`
* **Angular inputs** `value` · `from` · `copyLabel` · `successLabel` · `errorLabel` · `feedbackDuration` · `tooltip` · `tooltipPlacement` · `disabled` · `data-dialog` · `dialog` · `dataDialog`
* **Java methods declared here** `setCopyLabel` · `setDisabled` · `setErrorIcon` · `setErrorLabel` · `setFeedbackDuration` · `setFrom` · `setIcon` · `setSuccessIcon` · `setSuccessLabel` · `setTooltipPlacement` · `setValue`

## wa-counter

[WaCounter](https://webawesome.com/docs/components/counter) · Standard · experimental

* **Accessible naming and role inputs** `label`
* **Attributes** `date: Date | string` · `duration: number` · `direction: 'down' | 'up' = 'down'` · `label: string = ''` · `largest-unit: CounterUnit = 'days'` · `smallest-unit: CounterUnit = 'seconds'` · `format: 'long' | 'short' | 'narrow' = 'long'` · `without-labels: boolean = false` · `delimiter: string = ''` · `paused: boolean = false`
* **Other fields** `valueFormatter: (value: number, unit: CounterUnit) => string`
* **Events** `wa-finish`
* **Slots** `years` · `months` · `days` · `hours` · `minutes` · `seconds` · `finished`
* **Parts** `unit` · `value` · `label` · `delimiter`
* **States** `finished`
* **Angular outputs** `waFinish`
* **Angular inputs** `date` · `duration` · `direction` · `label` · `largestUnit` · `smallestUnit` · `format` · `withoutLabels` · `delimiter` · `paused` · `valueFormatter`
* **Java methods declared here** `addFinished` · `addUnitLabel` · `bindDate` · `bindDuration` · `bindValueFormatter` · `onFinish` · `setDate` · `setDelimiter` · `setDirection` · `setDuration` · `setFormat` · `setInstant` · `setLabel` · `setLargestUnit` · `setPaused` · `setSmallestUnit` · `setWithoutLabels`

## wa-data-grid

[WaDataGrid](https://webawesome.com/docs/components/data-grid) · Pro · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `row-key: string | null = null` · `selectable: '' | 'single' | 'multiple' | 'none' = 'none'` · `paginate: boolean = false` · `page-size: number = 20` · `page: number = 0` · `without-sort-removal: boolean = false` · `sort-desc-first: boolean = false` · `max-multi-sort: number = 0` · `with-search: boolean = false` · `resizable: boolean = false` · `reorderable: boolean = false` · `pinnable: boolean = false` · `with-column-menu: boolean = false` · `with-columns-menu: boolean = false` · `striped: boolean = false` · `child-rows: string | ((row: Row) => Row[] | undefined) | null = null` · `filter-from-leaf-rows: boolean = false` · `group-by: string | string[] | null = null` · `server: boolean = false` · `filter-debounce: number = 250` · `total: number = -1` · `loading: boolean = false` · `label: string | null = null` · `appearance: 'outlined' | 'plain' = 'outlined'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'`
* **Other fields** `data: Row[] = []` · `columns: DataGridColumn[] = []` · `selectableRows: ((row: Row) => boolean) | null = null` · `pageSizeOptions: number[] = [10, 20, 50, 100]` · `searchTerm: string = ''` · `rowDetail: ((row: Row) => string | TemplateResult | Node) | null = null` · `rowClass: ((row: Row) => string | null | undefined) | null = null` · `dataSource: ((request: DataGridRequest) => Promise<DataGridResponse>) | null = null` · `searchFn: ((value: unknown, searchTerm: string, row: Row) => boolean) | null = null` · `sort: SortingState` · `columnOrder: string[]` · `selectedKeys: (string | number)[]` · `selectedRows: Row[]` · `expandedKeys: (string | number)[]` · `pageCount: number` · `filteredCount: number` · `filters: { id: string; value: unknown }[]`
* **Methods** `pinColumn(columnId: string, side: 'left' | 'right' | false) → void` · `getColumnPin(columnId: string) → 'left' | 'right' | false` · `focus(options: FocusOptions) → void` · `expandRow(key: string | number) → void` · `collapseRow(key: string | number) → void` · `expandAllRows() → void` · `collapseAllRows() → void` · `getVisibleRows() → Row[]` · `getProcessedRows() → Row[]` · `getColumnFacets(columnId: string) → { uniqueValues: Map<unknown, number>; minMax: [number, number] | undefined }` · `reload() → void` · `toggleColumn(columnId: string, visible: boolean) → void` · `autoSizeColumn(columnId: string) → void` · `autoSizeColumns() → void` · `sizeColumnsToFit() → void` · `scrollToIndex(index: number, options: { align?: 'start' | 'center' | 'end' }) → see declaration` · `getDataAsCsv(options: { columnIds?: string[]; includeHeaders?: boolean; delimiter?: string; escapeFormulas?: boolean; }) → string` · `exportDataAsCsv(options: { fileName?: string; columnIds?: string[]; includeHeaders?: boolean; delimiter?: string; escapeFormulas?: boolean; }) → void` · `copySelectedRows(options: { columnIds?: string[]; includeHeaders?: boolean; format?: 'tsv' | 'csv'; escapeFormulas?: boolean; }) → Promise<number>` · `getState() → DataGridState` · `setState(state: DataGridState) → void` · `resetState() → void` · `resetColumns() → void`
* **Events** `request: WaDataRequestEvent` · `wa-sort-change` · `wa-row-select` · `wa-page-change` · `wa-filter-change` · `wa-row-expand` · `wa-row-collapse` · `wa-data-request` · `wa-data-error` · `wa-column-move` · `wa-column-resize` · `wa-column-visibility-change` · `wa-column-pin` · `wa-cell-click` · `wa-cell-contextmenu`
* **Slots** `empty` · `no-results` · `loading`
* **CSS variables** `--accent-color = var(--wa-color-brand-fill-loud)` · `--background-color = var(--wa-color-surface-default)` · `--text-color = var(--wa-color-text-normal)` · `--border-color = var(--wa-color-surface-border)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-m)` · `--max-height = 30rem` · `--row-height = 3.5rem` · `--header-row-height = var(--row-height)` · `--cell-padding = var(--wa-space-m)` · `--header-background = var(--wa-color-surface-lowered)` · `--header-text-color = var(--wa-color-text-normal)` · `--row-hover-background = var(--wa-color-neutral-fill-normal)` · `--stripe-background = var(--wa-color-neutral-fill-quiet)` · `--selected-background = var(--wa-color-brand-fill-quiet)` · `--focus-ring = var(--wa-focus-ring)` · `--transition-duration = var(--wa-transition-normal)` · `--indent-size = 1.25em`
* **Parts** `data-grid` · `toolbar` · `search` · `select-all-checkbox` · `columns-menu` · `table` · `header` · `header-cell` · `sort-indicator` · `sort-number` · `resize-handle` · `column-menu` · `column-menu-button` · `filter-button` · `filter-panel` · `pin-indicator` · `drag-ghost` · `body` · `empty` · `no-results` · `row` · `cell` · `expand-button` · `row-detail` · `loading-overlay` · `live-region` · `group-row` · `group-value` · `group-count` · `footer-row` · `footer-cell` · `footer` · `pager` · `pager-button` · `page` · `page-current` · `ellipsis` · `first-button` · `previous-button` · `next-button` · `last-button` · `page-size`
* **Angular outputs** `request` · `waSortChange` · `wa-sort-change` · `waRowSelect` · `wa-row-select` · `waPageChange` · `wa-page-change` · `waFilterChange` · `wa-filter-change` · `waRowExpand` · `wa-row-expand` · `waRowCollapse` · `wa-row-collapse` · `waDataRequest` · `wa-data-request` · `waDataError` · `wa-data-error` · `waColumnMove` · `wa-column-move` · `waColumnResize` · `wa-column-resize` · `waColumnVisibilityChange` · `wa-column-visibility-change` · `waColumnPin` · `wa-column-pin` · `waCellClick` · `wa-cell-click` · `waCellContextmenu` · `wa-cell-contextmenu`
* **Angular inputs** `data` · `columns` · `selectableRows` · `pageSizeOptions` · `page` · `searchTerm` · `rowDetail` · `rowClass` · `childRows` · `groupBy` · `dataSource` · `searchFn` · `total` · `loading` · `sort` · `columnOrder` · `selectedKeys` · `selectedRows` · `expandedKeys` · `filters` · `rowKey` · `selectable` · `paginate` · `pageSize` · `withoutSortRemoval` · `sortDescFirst` · `maxMultiSort` · `withSearch` · `resizable` · `reorderable` · `pinnable` · `withColumnMenu` · `withColumnsMenu` · `striped` · `filterFromLeafRows` · `server` · `filterDebounce` · `label` · `appearance` · `size` · `accentColor` · `backgroundColor` · `textColor` · `borderColor` · `borderWidth` · `borderRadius` · `maxHeight` · `rowHeight` · `headerRowHeight` · `cellPadding` · `headerBackground` · `headerTextColor` · `rowHoverBackground` · `stripeBackground` · `selectedBackground` · `focusRing` · `transitionDuration` · `indentSize`
* **Java methods declared here** `bindColumns` · `bindData` · `bindDataSource` · `bindExpandedKeys` · `bindFilters` · `bindLoading` · `bindSelectedKeys` · `bindSort` · `bindTotal` · `setAccentColor` · `setAppearance` · `setBackgroundColor` · `setBorderColor` · `setBorderRadius` · `setBorderWidth` · `setCellClickEvent` · `setCellContextmenuEvent` · `setCellPadding` · `setColumnMoveEvent` · `setColumnPinEvent` · `setColumnResizeEvent` · `setColumnVisibilityChangeEvent` · `setDataErrorEvent` · `setDataRequestEvent` · `setEmptySlot` · `setFilterChangeEvent` · `setFilterDebounce` · `setFilterFromLeafRows` · `setFocusRing` · `setHeaderBackground` · `setHeaderRowHeight` · `setHeaderTextColor` · `setIndentSize` · `setLabel` · `setLoadingSlot` · `setMaxHeight` · `setMaxMultiSort` · `setNoResultsSlot` · `setPageChangeEvent` · `setPageSize` · `setPaginate` · `setPinnable` · `setReorderable` · `setResizable` · `setRowCollapseEvent` · `setRowExpandEvent` · `setRowHeight` · `setRowHoverBackground` · `setRowKey` · `setRowSelectEvent` · `setSelectable` · `setSelectedBackground` · `setServer` · `setSize` · `setSortChangeEvent` · `setSortDescFirst` · `setStripeBackground` · `setStriped` · `setTextColor` · `setTransitionDuration` · `setWithColumnMenu` · `setWithColumnsMenu` · `setWithSearch` · `setWithoutSortRemoval`

## wa-date-input

[WaDateInput](https://webawesome.com/docs/components/date-input) · Pro · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string` · `required: boolean = false` · `readonly: boolean = false` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `hint: string = ''` · `autocomplete: string = ''` · `with-clear: boolean = false` · `with-label: boolean = false` · `with-hint: boolean = false` · `mode: WaDateInputMode = 'single'` · `min: string = ''` · `max: string = ''` · `today: string = ''` · `first-day-of-week: WaDateInputFirstDayOfWeek = 'auto'` · `disabled-dates: string | string[] | Date[] = ''` · `disabled-days-of-week: string = ''` · `disable-past: boolean = false` · `disable-future: boolean = false` · `min-range: number = 0` · `max-range: number = 0` · `months: 1 | 2 = 1` · `page-by: 'months' | 'single' = 'months'` · `with-outside-days: boolean = false` · `with-week-numbers: boolean = false` · `weekday-format: 'narrow' | 'short' | 'long' = 'short'` · `open: boolean = false` · `placement: WaDateInputPlacement = 'bottom-start'` · `distance: number = 0`
* **Other fields** `popupId: string` · `keyboardHelpId: string = '${this.popupId}-help'` · `popup: WaPopup` · `valueInput: HTMLInputElement` · `inputGroup: HTMLElement` · `calendar: WaDatePicker` · `validationTarget` · `value: string` · `isDateDisabled: (date: Date) => boolean | undefined` · `dayContent: WaDateInputDayContent | undefined` · `valueAsDate: Date | null` · `valueAsRange: { from: Date | null; to: Date | null }`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `show() → Promise<void>` · `hide() → Promise<void>` · `clear() → void` · `formStateRestoreCallback(state: string | File | FormData | null) → void`
* **Events** `input: InputEvent` · `change: Event` · `focus` · `blur` · `wa-clear` · `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide` · `wa-invalid`
* **Slots** `label` · `hint` · `start` · `end` · `clear-icon` · `expand-icon` · `footer` · `previous-icon` · `next-icon` · `day-YYYY-MM-DD`
* **CSS variables** `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)`
* **Parts** `form-control` · `form-control-label` · `label` · `form-control-input` · `hint` · `base` · `date-input` · `input-wrapper` · `start` · `end` · `input` · `segment` · `segment-literal` · `range-separator` · `clear-button` · `expand-button` · `expand-icon` · `popup` · `date-picker` · `date-picker__base` · `date-picker__date-picker` · `date-picker__header` · `date-picker__title` · `date-picker__previous` · `date-picker__next` · `date-picker__months` · `date-picker__month` · `date-picker__month-label` · `date-picker__weekdays` · `date-picker__weekday` · `date-picker__weeknumbers` · `date-picker__weeknumber` · `date-picker__grid` · `date-picker__day` · `date-picker__day-today` · `date-picker__day-outside` · `date-picker__day-weekend` · `date-picker__day-disabled` · `date-picker__day-selected` · `date-picker__day-range-start` · `date-picker__day-range-end` · `date-picker__day-range-inner` · `date-picker__day-range-preview` · `date-picker__day-label` · `date-picker__day-placeholder` · `date-picker__view-grid` · `date-picker__view-row` · `date-picker__view-cell` · `date-picker__view-item` · `date-picker__view-item-today` · `date-picker__view-item-selected` · `date-picker__view-item-disabled` · `date-picker__footer`
* **States** `blank` · `open` · `range` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → date-input` · `date-picker__base → date-picker__date-picker`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waClear` · `wa-clear` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `name` · `value` · `form` · `disabled` · `required` · `readonly` · `size` · `appearance` · `pill` · `label` · `hint` · `autocomplete` · `withClear` · `withLabel` · `withHint` · `mode` · `min` · `max` · `today` · `firstDayOfWeek` · `disabledDates` · `disabledDaysOfWeek` · `disablePast` · `disableFuture` · `minRange` · `maxRange` · `months` · `pageBy` · `withOutsideDays` · `withWeekNumbers` · `weekdayFormat` · `open` · `placement` · `distance` · `showDuration` · `hideDuration`
* **Java methods declared here** `bind` · `blur` · `clear` · `focus` · `hide` · `show`

## wa-date-picker

[WaDatePicker](https://webawesome.com/docs/components/date-picker) · Pro · stable

* **Attributes** `mode: WaDatePickerMode = 'single'` · `value: string` · `min: string = ''` · `max: string = ''` · `today: string = ''` · `focused-date: string = ''` · `view: WaDatePickerView = 'days'` · `months: 1 | 2 = 1` · `page-by: WaDatePickerPageBy = 'months'` · `first-day-of-week: WaDatePickerFirstDayOfWeek = 'auto'` · `with-outside-days: boolean = false` · `with-week-numbers: boolean = false` · `weekday-format: WaDatePickerWeekdayFormat = 'short'` · `disabled: boolean = false` · `readonly: boolean = false` · `disabled-dates: string | string[] | Date[]` · `disabled-days-of-week: string = ''` · `disable-past: boolean = false` · `disable-future: boolean = false` · `min-range: number = 0` · `max-range: number = 0` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `locale: string = ''`
* **Other fields** `isDateDisabled: (date: Date) => boolean | undefined` · `dayContent: WaDatePickerDayContent | undefined` · `valueAsDate: Date | null` · `valueAsRange: WaDatePickerRange`
* **Methods** `focus(options: FocusOptions) → void` · `goToDate(date: string | Date) → void` · `goToToday() → void` · `clear() → void`
* **Events** `input: InputEvent` · `change: Event` · `wa-focus-day` · `wa-view-change`
* **Slots** `previous-icon` · `next-icon` · `header` · `footer` · `day-YYYY-MM-DD`
* **Parts** `base` · `date-picker` · `header` · `title` · `nav` · `previous` · `next` · `months` · `month` · `month-label` · `weekdays` · `weekday` · `weeknumbers` · `weeknumber` · `grid` · `day` · `day-today` · `day-outside` · `day-weekend` · `day-disabled` · `day-selected` · `day-range-start` · `day-range-end` · `day-range-inner` · `day-range-preview` · `day-label` · `day-placeholder` · `view-grid` · `view-row` · `view-cell` · `view-item` · `view-item-today` · `view-item-selected` · `view-item-disabled` · `footer`
* **States** `disabled` · `readonly` · `range`
* **Part migrations** `base → date-picker`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocusDay` · `wa-focus-day` · `waViewChange` · `wa-view-change` · `valueChange`
* **Angular inputs** `mode` · `value` · `min` · `max` · `today` · `focusedDate` · `view` · `months` · `pageBy` · `firstDayOfWeek` · `withOutsideDays` · `withWeekNumbers` · `weekdayFormat` · `disabled` · `readonly` · `disabledDates` · `disabledDaysOfWeek` · `disablePast` · `disableFuture` · `minRange` · `maxRange` · `size` · `locale`
* **Java methods declared here** `bind` · `clear` · `focus` · `goToDate` · `goToToday`

## wa-details

[WaDetails](https://webawesome.com/docs/components/details) · Standard · stable

* **Attributes** `open: boolean = false` · `summary: string` · `name: string` · `disabled: boolean = false` · `appearance: 'filled' | 'outlined' | 'filled-outlined' | 'plain' = 'outlined'` · `icon-placement: 'start' | 'end' = 'end'`
* **Other fields** `details: HTMLDetailsElement` · `header: HTMLElement` · `body: HTMLElement` · `expandIconSlot: HTMLSlotElement` · `isAnimating: boolean = false`
* **Methods** `show() → Promise<void>` · `hide() → Promise<void>`
* **Events** `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide`
* **Slots** `(default)` · `summary` · `expand-icon` · `collapse-icon`
* **CSS variables** `--spacing` · `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)`
* **Parts** `base` · `details` · `header` · `summary` · `icon` · `content`
* **States** `animating`
* **Part migrations** `base → details`
* **Angular outputs** `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `openChange`
* **Angular inputs** `summary` · `disabled` · `appearance` · `open` · `iconPlacement` · `iconPosition` · `name` · `iconColor` · `spacing` · `showDuration` · `hideDuration` · `display`
* **Java methods declared here** `hide` · `setAfterHideEvent` · `setAfterShowEvent` · `setAppearance` · `setAppearanceRaw` · `setCollapseIcon` · `setDisabled` · `setDisplay` · `setExpandIcon` · `setHideDuration` · `setHideEvent` · `setIconColor` · `setIconPlacement` · `setIconPosition` · `setOpen` · `setShowDuration` · `setShowEvent` · `setSpacing` · `setSummary` · `setSummarySlot` · `show` · `summary`

## wa-dialog

[WaDialog](https://webawesome.com/docs/components/dialog) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `open: boolean = false` · `label: string = ''` · `without-header: boolean = false` · `light-dismiss: boolean = false` · `with-footer: boolean = false` · `with-label: boolean = false`
* **Other fields** `dialog: HTMLDialogElement`
* **Events** `wa-show` · `wa-after-show` · `wa-hide: { source: Element }` · `wa-after-hide`
* **Slots** `(default)` · `label` · `header-actions` · `footer`
* **CSS variables** `--spacing` · `--width` · `--backdrop-color = var(--wa-color-overlay-modal)` · `--backdrop-filter = none` · `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)`
* **Parts** `dialog` · `header` · `header-actions` · `title` · `close-button` · `close-button__base` · `close-button__button` · `body` · `footer`
* **Part migrations** `close-button__base → close-button__button`
* **Angular outputs** `openChange` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide`
* **Angular inputs** `open` · `withoutHeader` · `lightDismiss` · `light-dismiss` · `lightdismiss` · `label` · `withFooter` · `withLabel` · `backgroundColor` · `backdropColor` · `borderRadius` · `boxShadow` · `spacing` · `width` · `showDuration` · `hideDuration`
* **Java methods declared here** `addLazyContent` · `bindBackdropColor` · `bindTwoWayOpen` · `hide` · `onAfterHide` · `onAfterShow` · `onHide` · `onShow` · `setBackdropColor` · `setBackdropFilter` · `setBackgroundColor` · `setBorderRadius` · `setBoxShadow` · `setDialogHeaderDenyClose` · `setHideDuration` · `setLabel` · `setLightDismiss` · `setOpen` · `setScrolling` · `setShowDuration` · `setSpacing` · `setWidth` · `setWithFooterAttr` · `setWithLabel` · `setWithoutHeader` · `show` · `withCloseButton` · `withFooter` · `withHeader` · `withHeaderActionIcon` · `withHeaderActions` · `withInitialFocusOn` · `withOpener`

## wa-divider

[WaDivider](https://webawesome.com/docs/components/divider) · Standard · stable

* **Attributes** `orientation: 'horizontal' | 'vertical' = 'horizontal'` · `with-label: boolean = false` · `label-placement: 'start' | 'center' | 'end' = 'center'`
* **Slots** `(default)`
* **CSS variables** `--color` · `--width` · `--spacing` · `--label-spacing` · `--label-offset`
* **Parts** `label`
* **Angular outputs** `orientation` · `vertical` · `withLabel` · `labelPlacement` · `color` · `width` · `spacing` · `labelSpacing` · `labelOffset`
* **Angular inputs** `orientation` · `vertical` · `withLabel` · `labelPlacement` · `color` · `width` · `spacing` · `labelSpacing` · `labelOffset`
* **Java methods declared here** `setColor` · `setLabel` · `setLabelOffset` · `setLabelPlacement` · `setLabelSpacing` · `setOrientation` · `setSpacing` · `setVertical` · `setWidth` · `setWithLabel`

## wa-doughnut-chart

[WaDoughnutChart](https://webawesome.com/docs/components/doughnut-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-drawer

[WaDrawer](https://webawesome.com/docs/components/drawer) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `open: boolean = false` · `label: string = ''` · `placement: 'top' | 'end' | 'bottom' | 'start' = 'end'` · `without-header: boolean = false` · `light-dismiss: boolean = false` · `with-footer: boolean = false` · `with-label: boolean = false`
* **Other fields** `drawer: HTMLDialogElement`
* **Events** `wa-show` · `wa-after-show` · `wa-hide: { source: Element }` · `wa-after-hide`
* **Slots** `(default)` · `label` · `header-actions` · `footer`
* **CSS variables** `--spacing` · `--size` · `--backdrop-color = var(--wa-color-overlay-modal)` · `--backdrop-filter = none` · `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)`
* **Parts** `dialog` · `header` · `header-actions` · `title` · `close-button` · `close-button__base` · `close-button__button` · `body` · `footer`
* **Part migrations** `close-button__base → close-button__button`
* **Angular outputs** `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `openChange`
* **Angular inputs** `open` · `withoutHeader` · `lightDismiss` · `withFooter` · `withLabel` · `label` · `placement` · `backgroundColor` · `backdropColor` · `boxShadow` · `spacing` · `size` · `showDuration` · `hideDuration`
* **Java methods declared here** `bindBackdropColor` · `bindTwoWayOpen` · `hide` · `onAfterHide` · `onAfterShow` · `onHide` · `onShow` · `setBackdropColor` · `setBackdropFilter` · `setBackgroundColor` · `setBoxShadow` · `setDialogHeaderDenyClose` · `setHideDuration` · `setLabel` · `setLightDismiss` · `setOpen` · `setPlacement` · `setScrolling` · `setShowDuration` · `setSize` · `setSpacing` · `setWithFooterAttr` · `setWithLabel` · `setWithoutHeader` · `show` · `withCloseButton` · `withFooter` · `withHeader` · `withHeaderActionIcon` · `withHeaderActions` · `withInitialFocusOn`

## wa-dropdown

[WaDropDown](https://webawesome.com/docs/components/dropdown) · Standard · stable

* **Attributes** `open: boolean = false` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `placement: | 'top' | 'top-start' | 'top-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'right' | 'right-start' | 'right-end' | 'left' | 'left-start' | 'left-end' = 'bottom-start'` · `distance: number = 0` · `skidding: number = 0`
* **Other fields** `defaultSlot: HTMLSlotElement`
* **Events** `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide` · `wa-select`
* **Slots** `(default)` · `trigger`
* **CSS variables** `--show-duration` · `--hide-duration`
* **Parts** `base` · `menu`
* **Part migrations** `base → menu`
* **Angular outputs** `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waSelect` · `wa-select` · `valueChange`
* **Angular inputs** `placement` · `open` · `size` · `disabled` · `stayOpenOnSelect` · `containingElement` · `distance` · `skidding` · `sync` · `boxShadow`
* **Java methods declared here** `addItem` · `bind` · `create` · `hide` · `reposition` · `setAfterHideEvent` · `setAfterShowEvent` · `setBoxShadow` · `setButton` · `setContainingElement` · `setContent` · `setDisabled` · `setDistance` · `setHideEvent` · `setHoist` · `setOpen` · `setPlacement` · `setSelectEvent` · `setShowEvent` · `setSize` · `setSkidding` · `setStayOpenOnSelect` · `setSync` · `setValue` · `show`

## wa-dropdown-item

[WaDropdownItem](https://webawesome.com/docs/components/dropdown-item) · Standard · stable

* **Attributes** `variant: 'danger' | 'default' = 'default'` · `value: string` · `type: 'normal' | 'checkbox' = 'normal'` · `checked: boolean = false` · `disabled: boolean = false` · `submenuOpen: boolean = false` · `href: string` · `target: '_blank' | '_parent' | '_self' | '_top'` · `rel: string` · `download: string`
* **Other fields** `submenuElement: HTMLDivElement`
* **Methods** `openSubmenu() → Promise<void>` · `closeSubmenu() → Promise<void>`
* **Events** `blur` · `focus`
* **Slots** `(default)` · `icon` · `details` · `submenu`
* **Parts** `checkmark` · `icon` · `label` · `details` · `submenu-icon` · `submenu`
* **States** `active` · `checked` · `disabled` · `has-submenu` · `link` · `submenu-open`
* **Angular outputs** `blurEvent` · `focusEvent`
* **Angular inputs** `type` · `checked` · `value` · `loading` · `disabled` · `label` · `variant` · `submenuOpen` · `href` · `target` · `rel` · `download` · `backgroundColorHover` · `textColorHover` · `padding` · `margin` · `fontSize` · `data-dialog` · `dialog` · `dataDialog`
* **Java methods declared here** `setChecked` · `setDisabled` · `setDownload` · `setEndContent` · `setHref` · `setRel` · `setStartContent` · `setSubmenu` · `setSubmenuOpen` · `setTarget` · `setValue` · `setVariant`

## wa-file-input

[WaFileInput](https://webawesome.com/docs/components/file-input) · Pro · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `label: string = ''` · `hint: string = ''` · `multiple: boolean = false` · `accept: string = ''` · `required: boolean = false` · `capture: 'user' | 'environment'` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `dropzone: HTMLLabelElement` · `files: File[] = []` · `dragging: boolean = false` · `fileCount: number`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `input: Event` · `change: Event` · `focus` · `blur` · `wa-invalid`
* **Slots** `label` · `hint` · `dropzone`
* **Parts** `form-control-label` · `label` · `hint` · `base` · `file-input` · `dropzone` · `dropzone-icon` · `dropzone-text` · `file-list` · `file` · `file-thumbnail` · `file-image` · `file-icon` · `file-details` · `file-name` · `file-size` · `remove-button` · `remove-button__base` · `remove-button__button`
* **States** `blank` · `dragging` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → file-input` · `remove-button__base → remove-button__button`
* **Angular outputs** `input` · `change` · `focus` · `blur` · `wa-invalid` · `valueChange`
* **Angular inputs** `size` · `label` · `hint` · `multiple` · `accept` · `required` · `disabled` · `withLabel` · `withHint`
* **Java methods declared here** `setAccept` · `setBlurEvent` · `setButton` · `setChangeEvent` · `setDisabled` · `setFocusEvent` · `setForm` · `setHint` · `setLabel` · `setMultiple` · `setRequired` · `setSize`

## wa-format-bytes

[WaFormatBytes](https://webawesome.com/docs/components/format-bytes) · Standard · stable

* **Attributes** `value: number = 0` · `unit: 'byte' | 'bit' = 'byte'` · `display: 'long' | 'short' | 'narrow' = 'short'`
* **Angular outputs** `value` · `unit` · `display` · `lang`
* **Angular inputs** `value` · `unit` · `display` · `lang`
* **Java methods declared here** `setDisplay` · `setLang` · `setUnit` · `setValue`

## wa-format-date

[WaFormatDate](https://webawesome.com/docs/components/format-date) · Standard · stable

* **Attributes** `date: Date | string = new Date()` · `weekday: 'narrow' | 'short' | 'long'` · `era: 'narrow' | 'short' | 'long'` · `year: 'numeric' | '2-digit'` · `month: 'numeric' | '2-digit' | 'narrow' | 'short' | 'long'` · `day: 'numeric' | '2-digit'` · `hour: 'numeric' | '2-digit'` · `minute: 'numeric' | '2-digit'` · `second: 'numeric' | '2-digit'` · `time-zone-name: 'short' | 'long'` · `time-zone: string` · `hour-format: 'auto' | '12' | '24' = 'auto'`
* **Angular outputs** `date` · `weekday` · `era` · `year` · `month` · `day` · `hour` · `minute` · `second` · `timeZoneName` · `timeZone` · `hourFormat` · `lang` · `color` · `fontSize` · `fontWeight` · `backgroundColor` · `padding` · `margin` · `display`
* **Angular inputs** `date` · `weekday` · `era` · `year` · `month` · `day` · `hour` · `minute` · `second` · `timeZoneName` · `timeZone` · `hourFormat` · `lang` · `color` · `fontSize` · `fontWeight` · `backgroundColor` · `padding` · `margin` · `display`
* **Java methods declared here** `setBackgroundColor` · `setColor` · `setDate` · `setDay` · `setDisplay` · `setEra` · `setFontSize` · `setFontWeight` · `setHour` · `setHourFormat` · `setLang` · `setMargin` · `setMinute` · `setMonth` · `setPadding` · `setSecond` · `setTimeZone` · `setTimeZoneName` · `setWeekday` · `setYear`

## wa-format-number

[WaFormatNumber](https://webawesome.com/docs/components/format-number) · Standard · stable

* **Attributes** `value: number = 0` · `type: 'currency' | 'decimal' | 'percent' = 'decimal'` · `without-grouping: boolean = false` · `currency: string = 'USD'` · `currency-display: 'symbol' | 'narrowSymbol' | 'code' | 'name' = 'symbol'` · `minimum-integer-digits: number` · `minimum-fraction-digits: number` · `maximum-fraction-digits: number` · `minimum-significant-digits: number` · `maximum-significant-digits: number`
* **Angular outputs** `value` · `type` · `currency` · `currencyDisplay` · `lang` · `withoutGrouping` · `minimumIntegerDigits` · `minimumFractionDigits` · `maximumFractionDigits` · `minimumSignificantDigits` · `maximumSignificantDigits` · `color` · `fontSize` · `fontWeight` · `display` · `textAlign` · `padding`
* **Angular inputs** `value` · `type` · `currency` · `currencyDisplay` · `lang` · `withoutGrouping` · `minimumIntegerDigits` · `minimumFractionDigits` · `maximumFractionDigits` · `minimumSignificantDigits` · `maximumSignificantDigits` · `color` · `fontSize` · `fontWeight` · `display` · `textAlign` · `padding`
* **Java methods declared here** `setColor` · `setCurrency` · `setCurrencyDisplay` · `setDisplay` · `setFontSize` · `setFontWeight` · `setLang` · `setMaximumFractionDigits` · `setMaximumSignificantDigits` · `setMinimumFractionDigits` · `setMinimumIntegerDigits` · `setMinimumSignificantDigits` · `setNoGrouping` · `setPadding` · `setTextAlign` · `setType` · `setValue`

## wa-icon

[WaIcon](https://webawesome.com/docs/components/icon) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `name: string | undefined` · `family: string` · `variant: string` · `canvas: IconCanvas | undefined` · `auto-width: boolean = false` · `swap-opacity: boolean = false` · `src: string | undefined` · `label: string = ''` · `library: string = 'default'` · `rotate: number = 0` · `flip: 'x' | 'y' | 'both' | undefined` · `animation: IconAnimation | undefined`
* **Methods** `setIcon() → Promise<void>`
* **Events** `wa-load` · `wa-error`
* **CSS variables** `--animation-delay = 0` · `--animation-direction = normal` · `--animation-duration = 1s` · `--animation-iteration-count = infinite` · `--animation-timing` · `--beat-fade-opacity` · `--beat-fade-scale` · `--beat-scale` · `--bounce-height` · `--bounce-jump-scale-x` · `--bounce-jump-scale-y` · `--bounce-land-scale-x` · `--bounce-land-scale-y` · `--bounce-rebound` · `--bounce-start-scale-x` · `--bounce-start-scale-y` · `--fade-opacity` · `--flip-angle` · `--flip-x` · `--flip-y` · `--flip-z` · `--flip-anticipation-scale` · `--flip-overshoot` · `--bounce-anticipation` · `--buzz-distance` · `--wag-angle` · `--swing-angle` · `--jello-scale-x` · `--jello-scale-y` · `--float-height` · `--float-drift` · `--float-tilt` · `--float-squash-x` · `--float-squash-y` · `--float-stretch-x` · `--float-stretch-y` · `--primary-color = currentColor` · `--primary-opacity = 1` · `--secondary-color = currentColor` · `--secondary-opacity = 0.4`
* **Parts** `svg` · `use`
* **Angular outputs** `name` · `family` · `variant` · `library` · `src` · `label` · `withFixedWidth` · `autoWidth` · `swapOpacity` · `rotate` · `flip` · `animation` · `canvas` · `color` · `backgroundColor` · `fontSize` · `data-dialog` · `dialog` · `dataDialog` · `primaryColor` · `primaryOpacity` · `secondaryColor` · `secondaryOpacity`
* **Angular inputs** `name` · `family` · `variant` · `library` · `src` · `label` · `withFixedWidth` · `autoWidth` · `swapOpacity` · `rotate` · `flip` · `animation` · `canvas` · `color` · `backgroundColor` · `fontSize` · `data-dialog` · `dialog` · `dataDialog` · `primaryColor` · `primaryOpacity` · `secondaryColor` · `secondaryOpacity`
* **Java methods declared here** `getClassName` · `getIconComponent` · `setAnimation` · `setAutoWidth` · `setBackgroundColor` · `setCanvas` · `setColor` · `setFamily` · `setFixedWidth` · `setFlip` · `setFontSize` · `setLabel` · `setLibrary` · `setPrimaryColor` · `setPrimaryOpacity` · `setRotate` · `setSecondaryColor` · `setSecondaryOpacity` · `setSrc` · `setSwapOpacity` · `setVariant`

## wa-include

[WaInclude](https://webawesome.com/docs/components/include) · Standard · stable

* **Attributes** `src: string` · `mode: 'cors' | 'no-cors' | 'same-origin' = 'cors'` · `allow-scripts: boolean = false` · `without-fragment: boolean = false`
* **Events** `wa-load` · `wa-include-error: { status: number }`
* **Angular outputs** `wa-load` · `wa-error`
* **Angular inputs** `src` · `mode` · `withoutFragment` · `allowScripts`
* **Java methods declared here** `bindAllowScripts` · `bindSrc` · `bindWithoutFragment` · `onIncludeError` · `onLoad` · `setAllowScripts` · `setMode` · `setSrc` · `setWithoutFragment`

## wa-input

[WaInput](https://webawesome.com/docs/components/input) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `title: string = ''` · `type: | 'date' | 'datetime-local' | 'email' | 'number' | 'password' | 'search' | 'tel' | 'text' | 'time' | 'url' = 'text'` · `value: string | null` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `hint: string = ''` · `with-clear: boolean = false` · `placeholder: string = ''` · `readonly: boolean = false` · `password-toggle: boolean = false` · `password-visible: boolean = false` · `without-spin-buttons: boolean = false` · `required: boolean = false` · `pattern: string` · `minlength: number` · `maxlength: number` · `min: number | string` · `max: number | string` · `step: number | 'any'` · `autocapitalize: 'off' | 'none' | 'on' | 'sentences' | 'words' | 'characters'` · `autocorrect: boolean` · `autocomplete: string` · `autofocus: boolean` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `spellcheck: boolean = true` · `inputmode: 'none' | 'text' | 'decimal' | 'numeric' | 'tel' | 'search' | 'email' | 'url'` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `value`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `select() → void` · `setSelectionRange(selectionStart: number, selectionEnd: number, selectionDirection: 'forward' | 'backward' | 'none' = 'none') → void` · `setRangeText(replacement: string, start: number, end: number, selectMode: 'select' | 'start' | 'end' | 'preserve' = 'preserve') → void` · `showPicker() → void` · `stepUp() → void` · `stepDown() → void`
* **Events** `input: InputEvent` · `change: Event` · `blur` · `focus` · `wa-clear` · `wa-invalid`
* **Slots** `label` · `start` · `end` · `clear-icon` · `show-password-icon` · `hide-password-icon` · `hint`
* **Parts** `form-control-label` · `label` · `hint` · `base` · `input-wrapper` · `input` · `start` · `clear-button` · `password-toggle-button` · `end`
* **States** `blank` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → input-wrapper`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waClear` · `wa-clear` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `type` · `value` · `size` · `appearance` · `pill` · `label` · `hint` · `withClear` · `clearable` · `placeholder` · `readonly` · `passwordToggle` · `passwordVisible` · `withoutSpinButtons` · `noSpinButtons` · `form` · `required` · `pattern` · `minlength` · `maxlength` · `min` · `max` · `step` · `autocapitalize` · `autocorrect` · `autocomplete` · `autofocus` · `enterkeyhint` · `spellcheck` · `inputmode` · `withLabel` · `withHint` · `backgroundColor` · `borderColor` · `borderWidth` · `boxShadow`
* **Java methods declared here** `bind`

## wa-intersection-observer

[WaIntersectionObserver](https://webawesome.com/docs/components/intersection-observer) · Standard · stable

* **Attributes** `root: string | null = null` · `root-margin: string = '0px'` · `threshold: string = '0'` · `intersect-class: string = ''` · `once: boolean = false` · `disabled: boolean = false`
* **Events** `wa-intersect: { entry: IntersectionObserverEntry }`
* **Slots** `(default)`
* **Angular outputs** `threshold` · `rootMargin` · `root` · `intersectClass` · `once` · `disabled`
* **Angular inputs** `threshold` · `rootMargin` · `root` · `intersectClass` · `once` · `disabled`
* **Java methods declared here** `setIntersectClass` · `setOnce` · `setRoot`

## wa-known-date

[WaKnownDate](https://webawesome.com/docs/components/known-date) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string` · `required: boolean = false` · `readonly: boolean = false` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: WaKnownDateAppearance = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `hint: string = ''` · `autocomplete: string = ''` · `min: string = ''` · `max: string = ''` · `locale: string = ''` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `localize = new LocalizeController(this)` · `value: string` · `valueAsDate: Date | null`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `formStateRestoreCallback(state: string | File | FormData | null) → void`
* **Events** `input: InputEvent` · `change: Event` · `blur` · `focus` · `wa-invalid`
* **Slots** `label` · `hint`
* **Parts** `form-control` · `form-control-label` · `form-control-input` · `hint` · `label` · `base` · `known-date` · `fieldset` · `legend` · `fields` · `field` · `field-day` · `field-month` · `field-year` · `field-label` · `field-input`
* **States** `blank` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → known-date`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `name` · `value` · `form` · `disabled` · `required` · `readonly` · `size` · `appearance` · `pill` · `label` · `hint` · `autocomplete` · `min` · `max` · `locale` · `withLabel` · `withHint`
* **Java methods declared here** `bind` · `blur` · `focus`

## wa-lightbox

[WaLightbox](https://webawesome.com/docs/components/lightbox) · Standard · experimental

* **Accessible naming and role inputs** `label`
* **Attributes** `open: boolean = false` · `index: number = 0` · `label: string = ''` · `loop: boolean = false` · `with-thumbnails: boolean = false` · `without-navigation: boolean = false` · `without-counter: boolean = false` · `without-zoom: boolean = false`
* **Other fields** `dialog: HTMLDialogElement` · `backdrop: HTMLElement` · `slides: HTMLElement` · `chrome: HTMLElement` · `ghost: HTMLElement` · `ghostImage: HTMLImageElement` · `departingImage: HTMLImageElement` · `thumbnails: HTMLElement` · `items: WaLightboxItem[]` · `currentItem: WaLightboxItem | undefined`
* **Methods** `next() → void` · `previous() → void` · `zoomIn() → void` · `zoomOut() → void`
* **Events** `wa-show` · `wa-after-show` · `wa-hide: { source: Element }` · `wa-after-hide` · `wa-item-change: { index: number, previousIndex: number, item: WaLightboxItem, previousItem: WaLightboxItem | null }`
* **Slots** `(default)` · `actions` · `close-icon` · `previous-icon` · `next-icon` · `zoom-in-icon` · `zoom-out-icon`
* **CSS variables** `--backdrop-color = var(--wa-color-overlay-media)` · `--backdrop-filter = blur(1rem)` · `--media-border-radius = 0px` · `--controls-color = var(--wa-color-neutral-95)` · `--controls-background = rgb(0 0 0 / 0.5)` · `--show-duration = var(--wa-transition-slow)` · `--hide-duration = var(--wa-transition-slow)` · `--spacing = clamp(var(--wa-space-m), 3vw, var(--wa-space-2xl))` · `--slide-gap = var(--wa-space-xl)` · `--thumbnail-size = 3.5rem`
* **Parts** `dialog` · `backdrop` · `scroll-container` · `slide` · `image` · `video` · `toolbar` · `counter` · `zoom-button` · `close-button` · `navigation-button` · `navigation-button-previous` · `navigation-button-next` · `caption` · `thumbnails` · `thumbnail` · `thumbnail-active`
* **States** `open` · `zoomed`
* **Angular outputs** `openChange` · `indexChange` · `waShow` · `waAfterShow` · `waHide` · `waAfterHide` · `waItemChange`
* **Angular inputs** `index` · `label` · `loop` · `withThumbnails` · `withoutNavigation` · `withoutCounter` · `withoutZoom` · `open` · `backdropColor` · `backdropFilter` · `mediaBorderRadius` · `controlsColor` · `controlsBackground` · `showDuration` · `hideDuration` · `spacing` · `slideGap` · `thumbnailSize`
* **Java methods declared here** `addAction` · `addCloseIcon` · `addNextIcon` · `addPreviousIcon` · `addZoomInIcon` · `addZoomOutIcon` · `bindIndex` · `bindOpen` · `bindTwoWayIndex` · `bindTwoWayOpen` · `currentItem` · `items` · `next` · `onAfterHide` · `onAfterShow` · `onHide` · `onIndexChange` · `onItemChange` · `onOpenChange` · `onShow` · `previous` · `setBackdropColor` · `setBackdropFilter` · `setControlsBackground` · `setControlsColor` · `setHideDuration` · `setIndex` · `setLabel` · `setLoop` · `setMediaBorderRadius` · `setOpen` · `setShowDuration` · `setSlideGap` · `setSpacing` · `setThumbnailSize` · `setWithThumbnails` · `setWithoutCounter` · `setWithoutNavigation` · `setWithoutZoom` · `zoomIn` · `zoomOut`

## wa-lightbox-item

[WaLightboxItem](https://webawesome.com/docs/components/lightbox-item) · Standard · experimental

* **Accessible naming and role inputs** `alt`
* **Attributes** `type: 'image' | 'video' = 'image'` · `src: string = ''` · `srcset: string = ''` · `sizes: string = ''` · `alt: string = ''` · `caption: string = ''` · `thumbnail: string = ''` · `width: number` · `height: number`
* **Other fields** `trigger: HTMLAnchorElement` · `defaultSlot: HTMLSlotElement`
* **Methods** `focus(options: FocusOptions) → void`
* **Slots** `(default)` · `play-icon`
* **Parts** `trigger` · `play-button`
* **States** `active` · `empty` · `morphing`
* **Angular outputs** `type` · `src` · `srcset` · `sizes` · `alt` · `caption` · `thumbnail` · `width` · `height`
* **Angular inputs** `type` · `src` · `srcset` · `sizes` · `alt` · `caption` · `thumbnail` · `width` · `height`
* **Java methods declared here** `addPlayIcon` · `contentTemplate` · `focus` · `resolvedAlt` · `setAlt` · `setCaption` · `setHeight` · `setSizes` · `setSrc` · `setSrcset` · `setThumbnail` · `setType` · `setWidth` · `thumbnailElement` · `thumbnailSrc`

## wa-line-chart

[WaLineChart](https://webawesome.com/docs/components/line-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-markdown

[WaMarkdown](https://webawesome.com/docs/components/markdown) · Standard · experimental

* **Attributes** `tab-size: number = 4`
* **Other fields** `marked: Marked`
* **Angular outputs** `tabSize`
* **Angular inputs** `tabSize`
* **Java methods declared here** `setTabSize`

## wa-mutation-observer

[WaMutationObserver](https://webawesome.com/docs/components/mutation-observer) · Standard · stable

* **Attributes** `attr: string` · `attr-old-value: boolean = false` · `char-data: boolean = false` · `char-data-old-value: boolean = false` · `child-list: boolean = false` · `disabled: boolean = false`
* **Events** `wa-mutation: { mutationList: MutationRecord[] }`
* **Slots** `(default)`
* **Angular outputs** `target` · `options` · `attr` · `attrOldValue` · `charData` · `charDataOldValue` · `childList` · `disabled`
* **Angular inputs** `target` · `options` · `attr` · `attrOldValue` · `charData` · `charDataOldValue` · `childList` · `disabled`
* **Java methods declared here** `setAttr` · `setAttrOldValue` · `setCharData` · `setCharDataOldValue` · `setChildList` · `setDisabled` · `setMutationEvent`

## wa-number-input

[WaNumberInput](https://webawesome.com/docs/components/number-input) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `title: string = ''` · `value: string | null` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `hint: string = ''` · `placeholder: string = ''` · `readonly: boolean = false` · `required: boolean = false` · `min: number` · `max: number` · `step: number | 'any' = 1` · `without-steppers: boolean = false` · `autocomplete: string` · `autofocus: boolean` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `inputmode: 'numeric' | 'decimal' = 'numeric'` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `value`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `select() → void` · `stepUp() → void` · `stepDown() → void`
* **Events** `input: InputEvent` · `change: Event` · `blur` · `focus` · `beforeinput` · `wa-invalid`
* **Slots** `label` · `start` · `end` · `increment-icon` · `decrement-icon` · `hint`
* **Parts** `form-control-label` · `label` · `hint` · `base` · `number-input` · `input` · `start` · `end` · `stepper` · `stepper-increment` · `stepper-decrement`
* **States** `blank` · `focused` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → number-input`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `value` · `defaultValue` · `size` · `appearance` · `pill` · `label` · `hint` · `placeholder` · `readonly` · `required` · `min` · `max` · `step` · `withoutSteppers` · `autocomplete` · `autofocus` · `enterkeyhint` · `inputmode` · `withLabel` · `withHint` · `form`
* **Java methods declared here** `setBlurEvent` · `setChangeEvent` · `setDisabled` · `setEnd` · `setFocusEvent` · `setForm` · `setHint` · `setInputEvent` · `setLabel` · `setMax` · `setMin` · `setNoSpinButtons` · `setPlaceholder` · `setReadonly` · `setRequired` · `setSize` · `setStart` · `setStep` · `setValue`

## wa-number-ticker

[WaNumberTicker](https://webawesome.com/docs/components/number-ticker) · Standard · experimental

* **Attributes** `value: number = 0` · `start-value: number = 0` · `duration: number = 2000` · `delay: number = 0` · `easing = DEFAULT_EASING` · `eager: boolean = false` · `type: 'currency' | 'decimal' | 'percent' = 'decimal'` · `without-grouping: boolean = false` · `currency: string = 'USD'` · `currency-display: 'symbol' | 'narrowSymbol' | 'code' | 'name' = 'symbol'` · `minimum-integer-digits: number` · `minimum-fraction-digits: number` · `maximum-fraction-digits: number` · `minimum-significant-digits: number` · `maximum-significant-digits: number`
* **Other fields** `valueFormatter: (value: number) => string`
* **Methods** `restart() → void`
* **Events** `wa-finish`
* **States** `counting`
* **Angular outputs** `waFinish`
* **Angular inputs** `value` · `startValue` · `duration` · `delay` · `easing` · `eager` · `type` · `withoutGrouping` · `currency` · `currencyDisplay` · `minimumIntegerDigits` · `minimumFractionDigits` · `maximumFractionDigits` · `minimumSignificantDigits` · `maximumSignificantDigits` · `valueFormatter`
* **Java methods declared here** `bindStartValue` · `bindValue` · `bindValueFormatter` · `onFinish` · `restart` · `setCurrency` · `setCurrencyDisplay` · `setDelay` · `setDuration` · `setEager` · `setEasing` · `setLang` · `setMaximumFractionDigits` · `setMaximumSignificantDigits` · `setMinimumFractionDigits` · `setMinimumIntegerDigits` · `setMinimumSignificantDigits` · `setStartValue` · `setType` · `setValue` · `setWithoutGrouping`

## wa-option

[WaSelectOption](https://webawesome.com/docs/components/option) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `value: string = ''` · `disabled: boolean = false` · `selected: boolean = false` · `label: string`
* **Other fields** `defaultSlot: HTMLSlotElement` · `current: boolean = false` · `_label: string = ''` · `defaultLabel: string`
* **Methods** `syncDefaultSelected() → void`
* **Slots** `(default)` · `start` · `end`
* **CSS variables** `--current-text-color`
* **Parts** `checked-icon` · `label` · `start` · `end`
* **States** `current` · `selected` · `disabled` · `hover`
* **Angular outputs** `value` · `label` · `disabled` · `backgroundColorCurrent` · `backgroundColorHover` · `textColorCurrent` · `textColorHover`
* **Angular inputs** `value` · `label` · `disabled` · `backgroundColorCurrent` · `backgroundColorHover` · `textColorCurrent` · `textColorHover`
* **Java methods declared here** `setBackgroundColorCurrent` · `setBackgroundColorHover` · `setCurrentTextColor` · `setDisabled` · `setEnd` · `setStart` · `setTextColorCurrent` · `setTextColorHover` · `setValue`

## wa-otp-input

[WaOtpInput](https://webawesome.com/docs/components/otp-input) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string | null` · `length: number = 6` · `appearance: 'outlined' | 'filled' | 'filled-outlined' | 'contained' = 'outlined'` · `type: 'numeric' | 'alpha' | 'alphanumeric' = 'numeric'` · `mask: boolean = false` · `case: 'preserve' | 'upper' | 'lower' = 'preserve'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `label: string = ''` · `hint: string = ''` · `format: string = ''` · `autocomplete: string = 'one-time-code'` · `required: boolean = false` · `readonly: boolean = false` · `autosubmit: boolean = false` · `autofocus: boolean = false` · `with-mask: boolean = false`
* **Other fields** `value: string` · `effectiveLength: number`
* **Methods** `clear() → void` · `focus(options: FocusOptions) → void` · `blur() → void` · `select() → void`
* **Events** `input: InputEvent` · `change: Event` · `focus` · `blur` · `wa-complete` · `wa-clear` · `wa-invalid`
* **Slots** `label` · `hint`
* **CSS variables** `--segment-size = 2.5em` · `--segment-gap = var(--wa-space-xs)` · `--segment-border-radius = var(--wa-form-control-border-radius)` · `--mask-char = '•'`
* **Parts** `label` · `hint` · `segments` · `segment` · `segment-literal`
* **States** `--blank` · `--filled` · `disabled` · `readonly` · `user-invalid` · `required` · `optional` · `valid` · `invalid` · `user-valid`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waComplete` · `wa-complete` · `waClear` · `wa-clear` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `value` · `length` · `appearance` · `type` · `mask` · `case` · `size` · `label` · `hint` · `format` · `autocomplete` · `required` · `readonly` · `autosubmit` · `autofocus` · `withMask` · `name` · `disabled` · `form` · `segmentSize` · `segmentGap` · `segmentBorderRadius` · `maskChar`
* **Java methods declared here** `bindNgModel` · `bindValue` · `setAppearance` · `setAutocomplete` · `setAutofocus` · `setAutosubmit` · `setChangeEvent` · `setClearEvent` · `setCompleteEvent` · `setDisabled` · `setForm` · `setFormControlName` · `setFormat` · `setHint` · `setHintSlot` · `setInputEvent` · `setInvalidEvent` · `setLabel` · `setLabelSlot` · `setLength` · `setMask` · `setMaskChar` · `setName` · `setOtpCase` · `setReadonly` · `setRequired` · `setSegmentBorderRadius` · `setSegmentGap` · `setSegmentSize` · `setSize` · `setType` · `setValue` · `setWithMask`

## wa-page

[WaPage](https://webawesome.com/docs/components/page) · Standard · stable

* **Attributes** `view: 'mobile' | 'desktop' = 'desktop'` · `nonce: string | undefined` · `nav-open: boolean = false` · `mobile-breakpoint: string = '768px'` · `disable-sticky: undefined | null | string = null` · `navigation-placement: 'start' | 'end' = 'start'` · `disable-navigation-toggle: boolean = false`
* **Other fields** `header: HTMLElement` · `menu: HTMLElement` · `main: HTMLElement` · `aside: HTMLElement` · `subheader: HTMLElement` · `footer: HTMLElement` · `banner: HTMLElement` · `navigationDrawer: WaDrawer` · `navigationToggleSlot: HTMLSlotElement` · `pageResizeObserver`
* **Methods** `showNavigation() → void` · `hideNavigation() → void` · `toggleNavigation() → void`
* **Slots** `(default)` · `banner` · `header` · `subheader` · `menu` · `navigation-header` · `navigation` · `navigation-footer` · `navigation-toggle` · `navigation-toggle-icon` · `main-header` · `main-footer` · `aside` · `skip-to-content` · `footer`
* **CSS variables** `--menu-width = auto` · `--main-width = 1fr` · `--aside-width = auto` · `--banner-height = 0px` · `--header-height = 0px` · `--subheader-height = 0px`
* **Parts** `base` · `page` · `banner` · `header` · `subheader` · `body` · `menu` · `navigation` · `navigation-desktop` · `navigation-header` · `navigation-footer` · `navigation-toggle` · `navigation-toggle-icon` · `drawer` · `main` · `main-header` · `main-content` · `main-footer` · `aside` · `skip-to-content` · `footer`
* **Part migrations** `base → page`
* **Angular outputs** `mobileBreakpoint` · `navOpen` · `disableSticky` · `navigationPlacement` · `disableNavigationToggle` · `nonce` · `menuWidth` · `mainWidth` · `asideWidth` · `bannerHeight` · `headerHeight` · `subheaderHeight`
* **Angular inputs** `mobileBreakpoint` · `navOpen` · `disableSticky` · `navigationPlacement` · `disableNavigationToggle` · `nonce` · `menuWidth` · `mainWidth` · `asideWidth` · `bannerHeight` · `headerHeight` · `subheaderHeight`
* **Java methods declared here** `bindAsideWidth` · `bindBannerHeight` · `bindDisableSticky` · `bindHeaderHeight` · `bindMainWidth` · `bindMenuWidth` · `bindMobileBreakpoint` · `bindNavOpen` · `bindNavigationPlacement` · `bindSubheaderHeight` · `getAside` · `getBanner` · `getDialogWrapper` · `getFooter` · `getHeader` · `getMain` · `getMainFooter` · `getMainHeader` · `getMenu` · `getNavigation` · `getNavigationFooter` · `getNavigationHeader` · `getNavigationToggle` · `getNavigationToggleIcon` · `getSkipToContent` · `getSubHeader` · `hideNavigation` · `setAside` · `setAsideWidth` · `setBanner` · `setBannerHeight` · `setDialogWrapper` · `setDisableNavigationToggle` · `setDisableSticky` · `setFooter` · `setHeader` · `setHeaderHeight` · `setMain` · `setMainFooter` · `setMainHeader` · `setMainWidth` · `setMenu` · `setMenuWidth` · `setNavOpen` · `setNavigation` · `setNavigationFooter` · `setNavigationHeader` · `setNavigationPlacement` · `setNavigationToggle` · `setNavigationToggleIcon` · `setNonce` · `setSkipToContent` · `setSubHeader` · `setSubheaderHeight` · `setView` · `showNavigation` · `toggleNavigation`

## wa-pagination

[WaPagination](https://webawesome.com/docs/components/pagination) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `total: number = 0` · `page-size: number = 10` · `page: number = 1` · `sibling-count: number = 2` · `boundary-count: number = 1` · `without-nav: boolean = false` · `with-edges: boolean = false` · `with-summary: boolean = false` · `format: 'standard' | 'compact' = 'standard'` · `href-template: string | ((page: number) => string) = ''` · `hide-single-page: boolean = false` · `label: string = ''` · `appearance: 'outlined' | 'filled' | 'plain' = 'outlined'` · `disabled: boolean = false`
* **Other fields** `totalPages`
* **Events** `wa-before-page-change` · `wa-page-change`
* **Slots** `previous-icon` · `next-icon` · `first-icon` · `last-icon`
* **Parts** `base` · `pagination` · `button` · `previous-button` · `next-button` · `first-button` · `last-button` · `pages` · `page` · `page-current` · `ellipsis` · `summary` · `label`
* **States** `disabled`
* **Part migrations** `base → pagination`
* **Angular outputs** `waBeforePageChange` · `wa-before-page-change` · `waPageChange` · `wa-page-change`
* **Angular inputs** `total` · `pageSize` · `page` · `siblingCount` · `boundaryCount` · `withoutNav` · `withEdges` · `withSummary` · `format` · `hrefTemplate` · `hideSinglePage` · `label` · `appearance` · `disabled`
* **Java methods declared here** `bindHrefTemplate` · `bindPage` · `bindPageSize` · `bindTotal` · `setAppearance` · `setBeforePageChangeEvent` · `setBoundaryCount` · `setCurrentPage` · `setDisabled` · `setFirstIcon` · `setFormat` · `setHideSinglePage` · `setHrefTemplate` · `setLabel` · `setLastIcon` · `setNextIcon` · `setPage` · `setPageChangeEvent` · `setPageSize` · `setPreviousIcon` · `setSiblingCount` · `setSize` · `setTotal` · `setWithEdges` · `setWithSummary` · `setWithoutNav`

## wa-pie-chart

[WaPieChart](https://webawesome.com/docs/components/pie-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-polar-area-chart

[WaPolarAreaChart](https://webawesome.com/docs/components/polar-area-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-popover

[WaPopover](https://webawesome.com/docs/components/popover) · Standard · stable

* **Attributes** `placement: | 'top' | 'top-start' | 'top-end' | 'right' | 'right-start' | 'right-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'left' | 'left-start' | 'left-end' = 'top'` · `open: boolean = false` · `distance: number = 8` · `skidding: number = 0` · `for: string | null = null` · `without-arrow: boolean = false`
* **Other fields** `dialog: HTMLDialogElement` · `body: HTMLElement` · `popup: WaPopup` · `anchor: null | Element | VirtualElement = null`
* **Methods** `show() → Promise<void>` · `hide() → Promise<void>`
* **Events** `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide`
* **Slots** `(default)`
* **CSS variables** `--arrow-size = 0.375rem` · `--max-width = 25rem` · `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)`
* **Parts** `dialog` · `body` · `popup` · `popup__popup` · `popup__arrow`
* **States** `open`
* **Angular outputs** `waReposition` · `wa-reposition` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide`
* **Angular inputs** `anchor` · `for` · `htmlFor` · `placement` · `boundary` · `flipFallbackPlacements` · `flipFallbackStrategy` · `autoSize` · `sync` · `arrowPlacement` · `active` · `open` · `arrow` · `withoutArrow` · `flip` · `shift` · `hoverBridge` · `distance` · `skidding` · `arrowPadding` · `flipPadding` · `shiftPadding` · `autoSizePadding`
* **Java methods declared here** `addAutofocusAttribute` · `addCloseAttribute` · `bindAnchor` · `hide` · `hideExpression` · `onAfterHide` · `onAfterShow` · `onHide` · `onShow` · `repositionExpression` · `setArrowColor` · `setDistance` · `setForElement` · `setOpen` · `setPlacement` · `setPopoverBorderColor` · `setPopoverBorderRadius` · `setPopoverBorderWidth` · `setSkidding` · `setWithoutArrow` · `show` · `showExpression`

## wa-popup

[WaPopup](https://webawesome.com/docs/components/popup) · Standard · stable

* **Attributes** `anchor: Element | string | VirtualElement` · `active: boolean = false` · `placement: | 'top' | 'top-start' | 'top-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'right' | 'right-start' | 'right-end' | 'left' | 'left-start' | 'left-end' = 'top'` · `boundary: 'viewport' | 'scroll' = 'viewport'` · `distance: number = 0` · `skidding: number = 0` · `arrow: boolean = false` · `arrow-placement: 'start' | 'end' | 'center' | 'anchor' = 'anchor'` · `arrow-padding: number = 10` · `flip: boolean = false` · `flip-fallback-placements: string = ''` · `flip-fallback-strategy: 'best-fit' | 'initial' = 'best-fit'` · `flipBoundary: Element | Element[]` · `flip-padding: number = 0` · `shift: boolean = false` · `shiftBoundary: Element | Element[]` · `shift-padding: number = 0` · `auto-size: 'horizontal' | 'vertical' | 'both'` · `sync: 'width' | 'height' | 'both'` · `autoSizeBoundary: Element | Element[]` · `auto-size-padding: number = 0` · `hover-bridge: boolean = false`
* **Other fields** `popup: HTMLElement`
* **Methods** `reposition() → void`
* **Events** `wa-reposition`
* **Slots** `(default)` · `anchor`
* **CSS variables** `--arrow-size = 6px` · `--popup-border-width` · `--arrow-color = black` · `--auto-size-available-width` · `--auto-size-available-height` · `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)`
* **Parts** `arrow` · `popup` · `hover-bridge`
* **Angular outputs** `waReposition` · `wa-reposition`
* **Angular inputs** `anchor` · `placement` · `boundary` · `flipFallbackPlacements` · `flipFallbackStrategy` · `autoSize` · `sync` · `arrowPlacement` · `active` · `arrow` · `flip` · `shift` · `hoverBridge` · `distance` · `skidding` · `arrowPadding` · `flipPadding` · `shiftPadding` · `autoSizePadding`
* **Java methods declared here** `setActive` · `setAnchor` · `setArrow` · `setArrowPadding` · `setArrowPlacement` · `setAutoSize` · `setAutoSizePadding` · `setBoundary` · `setDistance` · `setFlip` · `setFlipFallbackPlacements` · `setFlipFallbackStrategy` · `setFlipPadding` · `setHoverBridge` · `setPlacement` · `setRepositionEvent` · `setShift` · `setShiftPadding` · `setSkidding` · `setStrategy` · `setSync`

## wa-progress-bar

[WaProgressBar](https://webawesome.com/docs/components/progress-bar) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `value: number = 0` · `indeterminate: boolean = false` · `label: string = ''`
* **Slots** `(default)`
* **CSS variables** `--track-height = 1rem` · `--track-color = var(--wa-color-neutral-fill-normal)` · `--indicator-color = var(--wa-color-brand-fill-loud)`
* **Parts** `base` · `progress-bar` · `indicator` · `label`
* **Part migrations** `base → progress-bar`
* **Angular outputs** `waFocus` · `wa-focus` · `waBlur` · `wa-blur`
* **Angular inputs** `value` · `indeterminate` · `label` · `data-dialog` · `dialog` · `dataDialog` · `indicatorColor` · `display` · `trackHeight`
* **Java methods declared here** `bind` · `setBlurEvent` · `setDisplay` · `setFocusEvent` · `setIndeterminate` · `setIndicatorColor` · `setLabel` · `setMax` · `setPrefix` · `setTrackHeight` · `setValue`

## wa-progress-ring

[WaProgressRing](https://webawesome.com/docs/components/progress-ring) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `value: number = 0` · `label: string = ''`
* **Other fields** `indicator: SVGCircleElement` · `indicatorOffset: string`
* **Slots** `(default)`
* **CSS variables** `--size` · `--track-width` · `--track-color` · `--indicator-width` · `--indicator-color` · `--indicator-transition-duration`
* **Parts** `base` · `progress-ring` · `label` · `track` · `indicator`
* **Part migrations** `base → progress-ring`
* **Angular outputs** `waFocus` · `wa-focus` · `waBlur` · `wa-blur`
* **Angular inputs** `value` · `label` · `data-dialog` · `dialog` · `dataDialog` · `size` · `trackWidth` · `trackColor` · `indicatorWidth` · `indicatorColor` · `indicatorTransitionDuration`
* **Java methods declared here** `bind` · `setBlurEvent` · `setFocusEvent` · `setIndicatorColor` · `setIndicatorTransitionDuration` · `setIndicatorWidth` · `setLabel` · `setPrefix` · `setSize` · `setTrackColor` · `setTrackWidth` · `setValue`

## wa-qr-code

[WaQRCode](https://webawesome.com/docs/components/qr-code) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `value: string = ''` · `label: string = ''` · `size: number = 128` · `fill: string = ''` · `background: string = ''` · `radius: number = 0` · `error-correction: 'L' | 'M' | 'Q' | 'H' = 'H'` · `image: string | null = null` · `image-background: string | null = null` · `image-coverage: number | null = null`
* **Other fields** `canvas: HTMLCanvasElement`
* **Methods** `generate() → void`
* **Parts** `base` · `qr-code`
* **Part migrations** `base → qr-code`
* **Angular outputs** `waFocus` · `wa-focus` · `waBlur` · `wa-blur`
* **Angular inputs** `value` · `label` · `size` · `image` · `imageBackground` · `imageCoverage` · `fill` · `background` · `radius` · `errorCorrection` · `styleSize` · `styleFill` · `styleBackground` · `styleRadius` · `styleColor` · `styleDisplay`
* **Java methods declared here** `bind` · `bindImage` · `bindImageBackground` · `bindImageCoverage` · `setBackground` · `setBlurEvent` · `setErrorCorrection` · `setFill` · `setFocusEvent` · `setImage` · `setImageBackground` · `setImageCoverage` · `setLabel` · `setPrefix` · `setRadius` · `setSize` · `setValue`

## wa-radar-chart

[WaRadarChart](https://webawesome.com/docs/components/radar-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-radio

[WaRadio](https://webawesome.com/docs/components/radio) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Attributes** `value: string` · `appearance: 'default' | 'button' = 'default'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl'`
* **Other fields** `checked: boolean = false`
* **Events** `blur` · `focus`
* **Slots** `(default)`
* **CSS variables** `--checked-icon-color` · `--checked-icon-scale`
* **Parts** `control` · `checked-icon` · `label`
* **States** `checked` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Angular outputs** `blur` · `focus`
* **Angular inputs** `value` · `form` · `checked` · `disabled` · `appearance` · `withPrefix` · `withSuffix` · `styleBackgroundColor` · `styleBackgroundColorChecked` · `styleBorderColor` · `styleBorderColorChecked` · `styleBorderStyle` · `styleBorderWidth` · `styleBoxShadow` · `styleCheckedIconColor` · `styleCheckedIconScale` · `styleToggleSize` · `styleIndicatorColor` · `styleIndicatorWidth` · `styleDisplay`
* **Java methods declared here** `setAppearance` · `setAsPill` · `setDisabled` · `setEnd` · `setFormId` · `setSize` · `setStart` · `setStyleBackgroundColor` · `setStyleBackgroundColorChecked` · `setStyleBorderColor` · `setStyleBorderColorChecked` · `setStyleBorderStyle` · `setStyleBorderWidth` · `setStyleBoxShadow` · `setStyleCheckedIconColor` · `setStyleCheckedIconScale` · `setStyleDisplay` · `setStyleIndicatorColor` · `setStyleIndicatorWidth` · `setStyleToggleSize` · `setValue` · `setWithEnd` · `setWithStart`

## wa-radio-group

[WaRadioGroup](https://webawesome.com/docs/components/radio-group) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `label: string = ''` · `hint: string = ''` · `orientation: 'horizontal' | 'vertical' = 'vertical'` · `value: string | null` · `size: 'xs' | 's' | 'm' | 'l' | 'xl'` · `required: boolean = false` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `defaultSlot: HTMLSlotElement` · `value`
* **Events** `input: InputEvent` · `change: Event` · `wa-invalid`
* **Slots** `(default)` · `label` · `hint`
* **Parts** `form-control` · `form-control-label` · `form-control-input` · `hint`
* **States** `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `value` · `label` · `hint` · `name` · `orientation` · `size` · `required` · `disabled` · `withLabel` · `withHint` · `styleRadiosGap`
* **Java methods declared here** `bind` · `bindValue` · `setBlurEvent` · `setChangeEvent` · `setDisabled` · `setFocusEvent` · `setHint` · `setInitialValue` · `setInputEvent` · `setInvalidEvent` · `setLabel` · `setOrientation` · `setRequired` · `setSize` · `setStyleRadiosGap` · `setWithHint` · `setWithLabel`

## wa-random-content

[WaRandomContent](https://webawesome.com/docs/components/random-content) · Standard · stable

* **Attributes** `items: number = 1` · `mode: 'random' | 'unique' | 'sequence' = 'unique'` · `autoplay: boolean = false` · `autoplay-interval: number = 3000` · `animation: 'none' | 'fade' | 'fade-up' | 'fade-down' | 'fade-left' | 'fade-right' = 'none'`
* **Methods** `randomize() → Element[]`
* **Events** `wa-content-change: { items: Element[] }`
* **Slots** `(default)`
* **CSS variables** `--animation-duration` · `--animation-easing` · `--animation-translate`
* **Angular outputs** `waContentChange` · `wa-content-change`
* **Angular inputs** `items` · `mode` · `autoplay` · `autoplayInterval` · `animation` · `animationDuration` · `animationEasing` · `animationTranslate`
* **Java methods declared here** `randomize` · `setAnimation` · `setAnimationDuration` · `setAnimationEasing` · `setAnimationTranslate` · `setAutoplay` · `setAutoplayInterval` · `setContentChangeEvent` · `setItems` · `setMode`

## wa-rating

[WaRating](https://webawesome.com/docs/components/rating) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `role` · `label`
* **Attributes** `role: string = 'slider'` · `label: string = ''` · `value: number = 0` · `default-value: number = 0` · `max: number = 5` · `precision: number = 1` · `readonly: boolean = false` · `required: boolean = false` · `getSymbol: (value: number, isSelected: boolean) => string` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'`
* **Events** `change` · `wa-hover: { phase: 'start' | 'move' | 'end', value: number }` · `wa-invalid`
* **CSS variables** `--symbol-color` · `--symbol-color-active` · `--symbol-spacing`
* **Parts** `base` · `rating`
* **States** `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `base → rating`
* **Angular outputs** `waChange` · `wa-change` · `waHover` · `wa-hover` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `data-dialog` · `dialog` · `dataDialog` · `label` · `value` · `max` · `precision` · `readonly` · `disabled` · `size` · `name` · `defaultValue` · `required` · `form` · `color` · `backgroundColor` · `fontSize` · `getSymbol`
* **Java methods declared here** `bind` · `bindBackgroundColor` · `bindColor` · `bindDisabled` · `bindFontSize` · `bindLabel` · `bindMax` · `bindPrecision` · `bindReadonly` · `bindSize` · `bindSymbolColor` · `bindSymbolColorActive` · `bindSymbolSpacing` · `setBackgroundColor` · `setColor` · `setDefaultValue` · `setDisabled` · `setFontSize` · `setForm` · `setFormName` · `setIcons` · `setLabel` · `setMax` · `setPrecision` · `setReadonly` · `setRequired` · `setSize` · `setSymbol` · `setSymbolColour` · `setSymbolColourActive` · `setSymbolSpacing` · `setValue`

## wa-relative-time

[WaRelativeTime](https://webawesome.com/docs/components/relative-time) · Standard · stable

* **Attributes** `date: Date | string = new Date()` · `format: 'long' | 'short' | 'narrow' = 'long'` · `numeric: 'always' | 'auto' = 'auto'` · `sync: boolean = false`
* **Angular outputs** `focusEvent` · `blurEvent`
* **Angular inputs** `date` · `format` · `numeric` · `lang` · `sync` · `display`
* **Java methods declared here** `bind` · `bindDisplay` · `bindFormat` · `bindLang` · `bindNumeric` · `bindSync` · `setDate` · `setDisplay` · `setFormat` · `setLang` · `setNumeric` · `setSync`

## wa-resize-observer

[WaResizeObserver](https://webawesome.com/docs/components/resize-observer) · Standard · stable

* **Attributes** `disabled: boolean = false`
* **Events** `wa-resize: { entries: ResizeObserverEntry[] }`
* **Slots** `(default)`
* **Angular outputs** `disabled`
* **Angular inputs** `disabled`
* **Java methods declared here** `setDisabled`

## wa-rich-text-editor

[WaRichTextEditor](https://webawesome.com/docs/components/rich-text-editor) · Pro · experimental

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string` · `format: 'html' | 'markdown' = 'html'` · `label: string = ''` · `hint: string = ''` · `with-label: boolean = false` · `with-hint: boolean = false` · `placeholder: string = ''` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `readonly: boolean = false` · `required: boolean = false` · `minlength: number` · `maxlength: number` · `with-count: boolean = false` · `toolbar: string = 'block | bold italic format-menu | link image table | lists | undo redo'` · `toolbar-placement: 'top' | 'bottom' = 'top'` · `icon-library: string = 'system'` · `disabled-features: string = ''` · `heading-levels: string = '1 2 3'` · `text-colors: string | (string | RichTextEditorSwatch)[] | undefined` · `highlight-colors: string | (string | RichTextEditorSwatch)[] | undefined` · `link-target: string = ''` · `link-rel: string = ''` · `without-smart-punctuation: boolean = false` · `without-markdown-shortcuts: boolean = false` · `without-autolink: boolean = false` · `autocapitalize: 'off' | 'none' | 'on' | 'sentences' | 'words' | 'characters'` · `autocorrect: boolean` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `spellcheck: boolean = true` · `inputmode: 'none' | 'text' | 'decimal' | 'numeric' | 'tel' | 'search' | 'email' | 'url'`
* **Other fields** `value: string` · `imageProvider: | ((file?: File) => Promise<RichTextEditorImage | null | undefined>) | undefined` · `embedProvider: | ((input: string) => Promise<RichTextEditorEmbed | null | undefined>) | undefined` · `suggestions: RichTextEditorSuggestionSource[] = []` · `view: EditorView | undefined` · `textValue: string` · `selectedText: string` · `canUndo: boolean` · `canRedo: boolean` · `dirty: boolean` · `validationTarget`
* **Methods** `runCommand(name: string, options: RichTextEditorCommandOptions = {}) → boolean` · `isActive(name: string) → boolean` · `insertHtml(html: string) → void` · `insertText(text: string) → void` · `deleteSelection() → void` · `selectAll() → void` · `undo() → boolean` · `redo() → boolean` · `getSelection() → { from: number; to: number; empty: boolean }` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `input: InputEvent` · `selectionchange: Event` · `change` · `focus` · `blur` · `wa-invalid` · `wa-select` · `wa-suggestions-error`
* **Slots** `(default)` · `label` · `hint` · `actions` · `table-actions`
* **CSS variables** `--content-min-height = 8em` · `--content-max-height = none` · `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)` · `--shadow-color = var(--wa-form-control-background-color)` · `--shadow-size = 2em`
* **Parts** `form-control-label` · `hint` · `count` · `rich-text-editor` · `toolbar` · `toolbar-button` · `toolbar-divider` · `content` · `link-popover` · `image-popover` · `embed-popover` · `color-menu` · `table-picker` · `table-menu` · `suggestion-menu` · `suggestion-item` · `suggestion-item-active`
* **States** `blank` · `dirty` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Angular outputs** `valueChange` · `waInput` · `waChange` · `waFocus` · `waBlur` · `selectionChange` · `waSelect` · `waInvalid` · `waSuggestionsError`
* **Angular inputs** `value` · `defaultValue` · `name` · `format` · `label` · `hint` · `withLabel` · `withHint` · `placeholder` · `size` · `appearance` · `disabled` · `readonly` · `required` · `minLength` · `maxLength` · `minlength` · `maxlength` · `withCount` · `toolbar` · `toolbarPlacement` · `iconLibrary` · `disabledFeatures` · `headingLevels` · `textColors` · `highlightColors` · `linkTarget` · `linkRel` · `withoutSmartPunctuation` · `withoutMarkdownShortcuts` · `withoutAutolink` · `autocapitalize` · `autocorrect` · `enterkeyhint` · `spellcheck` · `inputmode` · `imageProvider` · `embedProvider` · `suggestions` · `validationTarget` · `form` · `contentMinHeight` · `contentMaxHeight` · `showDuration` · `hideDuration` · `shadowColor` · `shadowSize`
* **Java methods declared here** `addAction` · `addHintSlot` · `addLabelSlot` · `addTableAction` · `bindDefaultValue` · `bindEmbedProvider` · `bindFormControl` · `bindHighlightColors` · `bindImageProvider` · `bindMaxLength` · `bindMinLength` · `bindNgModel` · `bindSuggestions` · `bindTextColors` · `bindTwoWayValue` · `bindValidationTarget` · `bindValue` · `blur` · `canRedo` · `canUndo` · `checkValidity` · `deleteSelection` · `dirty` · `focus` · `formStateRestoreCallback` · `getSelection` · `insertHtml` · `insertHtmlExpression` · `insertTable` · `insertText` · `insertTextExpression` · `isActive` · `onBlur` · `onChange` · `onFocus` · `onInput` · `onInvalid` · `onSelectionChange` · `onSuggestionsError` · `onTableSelect` · `onValueChange` · `redo` · `reportValidity` · `resetTableColumnWidths` · `resetValidity` · `runCommand` · `runCommandWithOptions` · `selectAll` · `selectTableColumn` · `selectTableRow` · `selectedText` · `setAppearance` · `setAutocapitalize` · `setAutocorrect` · `setContentMaxHeight` · `setContentMinHeight` · `setCustomValidity` · `setCustomValidityExpression` · `setDefaultValue` · `setDisabled` · `setDisabledFeatures` · `setEnterkeyhint` · `setForm` · `setFormControlName` · `setFormat` · `setHeadingLevels` · `setHideDuration` · `setHighlightColors` · `setHint` · `setIconLibrary` · `setInputmode` · `setLabel` · `setLinkRel` · `setLinkTarget` · `setMaxLength` · `setMinLength` · `setPlaceholder` · `setReadOnly` · `setRequired` · `setShadowColor` · `setShadowSize` · `setShowDuration` · `setSize` · `setSpellcheck` · `setTextColors` · `setToolbar` · `setToolbarPlacement` · `setValue` · `setWithCount` · `setWithHint` · `setWithLabel` · `setWithoutAutolink` · `setWithoutMarkdownShortcuts` · `setWithoutSmartPunctuation` · `textValue` · `undo` · `validationMessage` · `validity` · `view`

## wa-scatter-chart

[WaScatterChart](https://webawesome.com/docs/components/scatter-chart) · Pro · stable

* **Accessible naming and role inputs** `label` · `description`
* **Slots** `(default)`
* **CSS variables** `--fill-color-1 = color-mix(in srgb, var(--wa-color-blue-60) 40%, transparent)` · `--fill-color-2 = color-mix(in srgb, var(--wa-color-pink-60) 40%, transparent)` · `--fill-color-3 = color-mix(in srgb, var(--wa-color-green-60) 40%, transparent)` · `--fill-color-4 = color-mix(in srgb, var(--wa-color-yellow-60) 40%, transparent)` · `--fill-color-5 = color-mix(in srgb, var(--wa-color-purple-60) 40%, transparent)` · `--fill-color-6 = color-mix(in srgb, var(--wa-color-orange-60) 40%, transparent)` · `--border-color-1 = var(--wa-color-blue-60)` · `--border-color-2 = var(--wa-color-pink-60)` · `--border-color-3 = var(--wa-color-green-60)` · `--border-color-4 = var(--wa-color-yellow-60)` · `--border-color-5 = var(--wa-color-purple-60)` · `--border-color-6 = var(--wa-color-orange-60)` · `--grid-color = var(--wa-color-neutral-border-quiet)` · `--border-width = var(--wa-border-width-s)` · `--border-radius = var(--wa-border-radius-s)` · `--grid-border-width = var(--wa-border-width-s)` · `--line-border-width = var(--wa-border-width-m)` · `--point-radius = var(--wa-border-width-m)`
* **Angular outputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`
* **Angular inputs** `label` · `description` · `xLabel` · `yLabel` · `legendPosition` · `stacked` · `indexAxis` · `grid` · `min` · `max` · `withoutAnimation` · `withoutLegend` · `withoutTooltip` · `config` · `plugins` · `fillColor1` · `fillColor2` · `fillColor3` · `fillColor4` · `fillColor5` · `fillColor6` · `borderColor1` · `borderColor2` · `borderColor3` · `borderColor4` · `borderColor5` · `borderColor6` · `gridColor` · `borderWidth` · `borderRadius` · `gridBorderWidth` · `lineBorderWidth` · `pointRadius`

## wa-scroller

[WaScroller](https://webawesome.com/docs/components/scroller) · Standard · stable

* **Attributes** `orientation: 'horizontal' | 'vertical' = 'horizontal'` · `without-scrollbar: boolean = false` · `without-shadow: boolean = false`
* **Other fields** `content: HTMLElement` · `canScroll: boolean = false`
* **Slots** `(default)`
* **CSS variables** `--shadow-color = var(--wa-color-surface-default)` · `--shadow-size = 2rem`
* **Parts** `content` · `start-shadow` · `end-shadow`
* **States** `focus-visible`
* **Angular outputs** `orientation` · `withoutScrollbar` · `withoutShadow` · `shadowColor` · `shadowSize`
* **Angular inputs** `orientation` · `withoutScrollbar` · `withoutShadow` · `shadowColor` · `shadowSize`
* **Java methods declared here** `bindHeight` · `bindOrientation` · `bindWidth` · `bindWithoutScrollbar` · `bindWithoutShadow` · `setHeight` · `setOrientation` · `setWidth` · `setWithoutScrollbar` · `setWithoutShadow`

## wa-select

[WaSelect](https://webawesome.com/docs/components/select) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `placeholder: string = ''` · `multiple: boolean = false` · `max-options-visible: number = 3` · `with-clear: boolean = false` · `open: boolean = false` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `placement: 'top' | 'bottom' = 'bottom'` · `hint: string = ''` · `with-label: boolean = false` · `with-hint: boolean = false` · `required: boolean = false`
* **Other fields** `popup: WaPopup` · `combobox: HTMLSlotElement` · `displayInput: HTMLInputElement` · `valueInput: HTMLInputElement` · `listbox: HTMLSlotElement` · `displayLabel: string = ''` · `currentOption: WaOption` · `selectedOptions: WaOption[] = []` · `defaultValue` · `getTag: (option: WaOption, index: number) => TemplateResult | string | HTMLElement`
* **Methods** `show() → Promise<void>` · `hide() → Promise<void>` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `input: InputEvent` · `change: Event` · `focus` · `blur` · `wa-clear` · `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide` · `wa-invalid`
* **Slots** `(default)` · `label` · `start` · `end` · `clear-icon` · `expand-icon` · `hint`
* **CSS variables** `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)` · `--tag-max-size = 10ch`
* **Parts** `form-control` · `form-control-label` · `label` · `form-control-input` · `hint` · `combobox` · `start` · `end` · `display-input` · `listbox` · `tags` · `tag` · `tag__content` · `tag__remove-button` · `tag__remove-button__base` · `tag__remove-button__button` · `clear-button` · `expand-icon`
* **States** `blank` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `tag__remove-button__base → tag__remove-button__button`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waClear` · `wa-clear` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `value` · `label` · `hint` · `placeholder` · `appearance` · `pill` · `withClear` · `disabled` · `multiple` · `size` · `placement` · `required` · `maxOptionsVisible` · `maxSelected` · `name` · `open` · `withLabel` · `withHint` · `form` · `getTag` · `backgroundColor` · `borderColor` · `borderWidth` · `boxShadow` · `backgroundColorCurrent` · `backgroundColorHover` · `textColorCurrent` · `textColorHover` · `valueField` · `trackBy`
* **Java methods declared here** `bind` · `setAfterHideEvent` · `setAfterShowEvent` · `setAppearance` · `setBackgroundColor` · `setBackgroundColorCurrent` · `setBackgroundColorHover` · `setBlurEvent` · `setBorderColor` · `setBorderWidth` · `setBoxShadow` · `setChangeEvent` · `setClearEvent` · `setClearable` · `setDisabled` · `setEnd` · `setFocusEvent` · `setForm` · `setHideEvent` · `setHint` · `setInputEvent` · `setInvalidEvent` · `setLabel` · `setMaxOptionsVisible` · `setMultiple` · `setOpen` · `setPill` · `setPlaceholder` · `setPlacement` · `setRequired` · `setShowEvent` · `setSize` · `setStart` · `setTextColorCurrent` · `setTextColorHover` · `setValue` · `setWithHint` · `setWithLabel`

## wa-skeleton

[WaSkeleton](https://webawesome.com/docs/components/skeleton) · Standard · stable

* **Attributes** `effect: 'pulse' | 'sheen' | 'none' = 'none'`
* **CSS variables** `--color` · `--sheen-color`
* **Parts** `indicator`
* **Angular outputs** `effect` · `borderRadius` · `color` · `sheenColor`
* **Angular inputs** `effect` · `borderRadius` · `color` · `sheenColor`
* **Java methods declared here** `bindBorderRadius` · `bindColour` · `bindEffect` · `bindSheenColour` · `setBorderRadius` · `setColour` · `setEffect` · `setSheenColour`

## wa-slider

[WaRange](https://webawesome.com/docs/components/slider) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `label: string = ''` · `hint: string = ''` · `min-value: number = 0` · `max-value: number = 50` · `value: number` · `range: boolean = false` · `readonly: boolean = false` · `orientation: 'horizontal' | 'vertical' = 'horizontal'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `indicator-offset: number` · `min: number = 0` · `max: number = 100` · `step: number = 1` · `autofocus: boolean` · `tooltip-distance: number = 8` · `tooltip-placement: 'top' | 'right' | 'bottom' | 'left' = 'top'` · `with-markers: boolean = false` · `with-tooltip: boolean = false` · `with-label: boolean = false` · `with-hint: boolean = false`
* **Other fields** `slider: HTMLElement` · `thumb: HTMLElement` · `thumbMin: HTMLElement` · `thumbMax: HTMLElement` · `track: HTMLElement` · `tooltip: WaTooltip` · `value: number` · `isRange: boolean` · `valueFormatter: (value: number) => string`
* **Events** `change: Event` · `blur: FocusEvent` · `focus: FocusEvent` · `input: InputEvent` · `wa-invalid`
* **Slots** `label` · `hint` · `reference`
* **CSS variables** `--track-size = 0.75em` · `--marker-width = 0.1875em` · `--marker-height = 0.1875em` · `--thumb-width = 1.25em` · `--thumb-height = 1.25em`
* **Parts** `label` · `hint` · `slider` · `track` · `indicator` · `markers` · `marker` · `references` · `thumb` · `thumb-min` · `thumb-max` · `tooltip` · `tooltip__base` · `tooltip__tooltip` · `tooltip__body` · `tooltip__arrow`
* **States** `disabled` · `dragging` · `focused` · `user-valid` · `user-invalid` · `required` · `optional` · `valid` · `invalid`
* **Part migrations** `tooltip__base → tooltip__tooltip`
* **Angular outputs** `waBlur` · `wa-blur` · `waFocus` · `wa-focus` · `waChange` · `wa-change` · `waInput` · `wa-input` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `min` · `max` · `step` · `disabled` · `readonly` · `required` · `label` · `hint` · `name` · `form` · `withLabel` · `withHint` · `range` · `minValue` · `maxValue` · `orientation` · `size` · `indicatorOffset` · `withMarkers` · `withTooltip` · `tooltipDistance` · `tooltipPlacement` · `autofocus` · `trackSize` · `markerWidth` · `markerHeight` · `thumbWidth` · `thumbHeight`
* **Java methods declared here** `setAutofocus` · `setDefaultValue` · `setDisabled` · `setForm` · `setHint` · `setIndicatorOffset` · `setLabel` · `setMarkerHeight` · `setMarkerWidth` · `setMax` · `setMaxValue` · `setMin` · `setMinValue` · `setOrientation` · `setRange` · `setReadonly` · `setRequired` · `setSize` · `setStep` · `setThumbColor` · `setThumbGap` · `setThumbHeight` · `setThumbShadow` · `setThumbSize` · `setThumbWidth` · `setTooltipDistance` · `setTooltipFormatter` · `setTooltipOffset` · `setTooltipPlacement` · `setTooltipPosition` · `setTrackActiveOffset` · `setTrackColourActive` · `setTrackColourInactive` · `setTrackHeight` · `setTrackSize` · `setValue` · `setWithHint` · `setWithLabel` · `setWithMarkers` · `setWithTooltip`

## wa-sparkline

[WaSparkline](https://webawesome.com/docs/components/sparkline) · Pro · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `label: string = ''` · `data: string = ''` · `appearance: 'gradient' | 'line' | 'solid' = 'solid'` · `trend: 'positive' | 'negative' | 'neutral'` · `curve: 'linear' | 'natural' | 'step' = 'linear'`
* **CSS variables** `--fill-color` · `--line-color` · `--line-width`
* **Parts** `base` · `sparkline` · `line` · `fill`
* **Part migrations** `base → sparkline`
* **Angular outputs** `label` · `data` · `appearance` · `trend` · `curve` · `fillColor` · `lineColor` · `lineWidth`
* **Angular inputs** `label` · `data` · `appearance` · `trend` · `curve` · `fillColor` · `lineColor` · `lineWidth`

## wa-spinner

[WaSpinner](https://webawesome.com/docs/components/spinner) · Standard · stable

* **CSS variables** `--track-width` · `--track-color` · `--indicator-color` · `--speed`
* **Parts** `base` · `spinner`
* **Part migrations** `base → spinner`
* **Angular outputs** `fontSize` · `trackWidth` · `trackColor` · `indicatorColor` · `speed`
* **Angular inputs** `fontSize` · `trackWidth` · `trackColor` · `indicatorColor` · `speed`
* **Java methods declared here** `bindFontSize` · `bindIndicatorColor` · `bindSpeed` · `bindTrackColor` · `bindTrackWidth` · `setFontSize` · `setIndicatorColor` · `setSpeed` · `setTrackColor` · `setTrackWidth`

## wa-split-panel

[WaSplitPanel](https://webawesome.com/docs/components/split-panel) · Standard · stable

* **Attributes** `position: number = 50` · `position-in-pixels: number` · `orientation: 'horizontal' | 'vertical' = 'horizontal'` · `disabled: boolean = false` · `primary: 'start' | 'end' | undefined` · `snap: string | undefined` · `snap-threshold: number = 12`
* **Other fields** `divider: HTMLElement`
* **Events** `wa-reposition`
* **Slots** `start` · `end` · `divider`
* **CSS variables** `--divider-width = 4px` · `--divider-hit-area = 12px` · `--min = 0` · `--max = 100%`
* **Parts** `start` · `end` · `panel` · `divider`
* **Angular outputs** `wa-reposition`
* **Angular inputs** `position` · `positionInPixels` · `orientation` · `vertical` · `disabled` · `primary` · `snap` · `snapThreshold` · `dividerColor` · `dividerWidth` · `dividerHitArea` · `min` · `max`
* **Java methods declared here** `bindDisabled` · `bindDividerColor` · `bindDividerHitArea` · `bindDividerWidth` · `bindMax` · `bindMin` · `bindOrientation` · `bindPosition` · `bindPositionInPixels` · `bindPrimary` · `bindSnap` · `bindSnapThreshold` · `bindVertical` · `setDisabled` · `setDividerColor` · `setDividerHitArea` · `setDividerIcon` · `setDividerWidth` · `setEnd` · `setMax` · `setMin` · `setOrientation` · `setPosition` · `setPositionInPixels` · `setPrimary` · `setSnap` · `setSnapThreshold` · `setStart` · `setVertical` · `split`

## wa-step

[WaStep](https://webawesome.com/docs/components/step) · Standard · stable

* **Accessible naming and role inputs** `role`
* **Attributes** `name: string = ''` · `completed: boolean = false` · `loading: boolean = false` · `disabled: boolean = false` · `variant: 'neutral' | 'brand' | 'success' | 'warning' | 'danger' = 'brand'` · `attention: 'none' | 'pulse' | 'bounce' = 'none'` · `with-description: boolean = false` · `active: boolean = false` · `role: string = 'listitem'`
* **Slots** `(default)` · `description` · `icon`
* **CSS variables** `--pulse-color`
* **Parts** `step` · `connector` · `button` · `marker` · `spinner` · `content` · `label` · `status` · `description`
* **States** `active` · `completed` · `loading` · `disabled` · `locked` · `clickable`
* **Angular outputs** `name` · `completed` · `loading` · `disabled` · `variant` · `attention` · `withDescription` · `active`
* **Angular inputs** `name` · `completed` · `loading` · `disabled` · `variant` · `attention` · `withDescription` · `active`
* **Java methods declared here** `setActive` · `setAttention` · `setCompleted` · `setDescription` · `setDisabled` · `setIcon` · `setLoading` · `setName` · `setPulseColor` · `setVariant` · `setWithDescription`

## wa-stepper

[WaStepper](https://webawesome.com/docs/components/stepper) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `active: string = ''` · `orientation: 'horizontal' | 'vertical' | 'auto' = 'horizontal'` · `linear: boolean = false` · `clickable: boolean = false` · `label: string = ''`
* **Other fields** `stepsEl: HTMLOListElement` · `defaultSlot: HTMLSlotElement`
* **Methods** `goTo(name: string) → void` · `next() → void` · `previous() → void`
* **Events** `detail: WaStepChangeEvent` · `wa-before-step-change: { name: string, previousName: string | null, step: WaStep, previousStep: WaStep | null }` · `wa-step-change: { name: string, previousName: string | null, step: WaStep, previousStep: WaStep | null }`
* **Slots** `(default)`
* **CSS variables** `--gap = var(--wa-space-l)` · `--marker-size = 2em` · `--connector-color = var(--wa-color-neutral-fill-normal)` · `--connector-color-active` · `--connector-width = var(--wa-border-width-m)` · `--connector-gap = 0.35em`
* **Parts** `stepper` · `summary` · `steps`
* **States** `completed` · `loading` · `stacked`
* **Angular outputs** `waBeforeStepChange` · `wa-before-step-change` · `waStepChange` · `wa-step-change` · `activeChange`
* **Angular inputs** `active` · `orientation` · `linear` · `clickable` · `label`
* **Java methods declared here** `bindActive` · `goTo` · `next` · `previous` · `setActive` · `setBeforeStepChangeEvent` · `setClickable` · `setConnectorColor` · `setConnectorColorActive` · `setConnectorGap` · `setConnectorWidth` · `setLabel` · `setLinear` · `setMarkerSize` · `setOrientation` · `setStepChangeEvent`

## wa-switch

[WaSwitch](https://webawesome.com/docs/components/switch) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `hint`
* **Attributes** `title: string = ''` · `value: string | null` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `checked: boolean` · `required: boolean = false` · `hint: string = ''` · `with-hint: boolean = false`
* **Other fields** `_checked: boolean | null = null` · `checked`
* **Methods** `click() → void` · `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `change: Event` · `input: InputEvent` · `blur` · `focus` · `wa-invalid`
* **Slots** `(default)` · `hint`
* **CSS variables** `--width` · `--height` · `--thumb-size`
* **Parts** `base` · `switch` · `control` · `thumb` · `label` · `hint`
* **States** `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `base → switch`
* **Angular outputs** `wa-change` · `wa-input` · `wa-focus` · `wa-blur` · `checkedChange`
* **Angular inputs** `data-dialog` · `dialog` · `dataDialog` · `name` · `value` · `checked` · `disabled` · `required` · `hint` · `withHint` · `size` · `backgroundColor` · `backgroundColorChecked` · `borderColor` · `borderColorChecked` · `borderStyle` · `borderWidth` · `boxShadow` · `height` · `thumbColor` · `thumbColorChecked` · `thumbShadow` · `thumbSize` · `width`
* **Java methods declared here** `bind` · `bindBackgroundColor` · `bindBackgroundColorChecked` · `bindBorderColor` · `bindBorderColorChecked` · `bindBorderStyle` · `bindBorderWidth` · `bindBoxShadow` · `bindChecked` · `bindDisabled` · `bindHeight` · `bindHint` · `bindSize` · `bindThumbColor` · `bindThumbColorChecked` · `bindThumbShadow` · `bindThumbSize` · `bindWidth` · `onBlur` · `onChange` · `onFocus` · `onInput` · `setBackgroundColor` · `setBackgroundColorChecked` · `setBorderColor` · `setBorderColorChecked` · `setBorderStyle` · `setBorderWidth` · `setBoxShadow` · `setChecked` · `setDisabled` · `setHeight` · `setHint` · `setRequired` · `setSize` · `setThumbColor` · `setThumbColorChecked` · `setThumbShadow` · `setThumbSize` · `setValue` · `setWidth` · `setWithHint`

## wa-tab

[WaTab](https://webawesome.com/docs/components/tab) · Standard · stable

* **Accessible naming and role inputs** `role`
* **Attributes** `panel: string = ''` · `disabled: boolean = false` · `role: string = 'tab'`
* **Other fields** `tab: HTMLElement`
* **Slots** `(default)`
* **Parts** `base` · `tab`
* **Part migrations** `base → tab`
* **Angular outputs** `waTabShow` · `waTabHide` · `valueChange`
* **Angular inputs** `placement` · `activation` · `withoutScrollControls` · `active` · `value` · `indicatorColor` · `trackColor` · `trackWidth`
* **Java methods declared here** `bindActiveTabColor` · `bindDisabled` · `bindPanel` · `setActiveTabColor` · `setDisabled` · `setPanel`

## wa-tab-group

[WaTabGroup](https://webawesome.com/docs/components/tab-group) · Standard · stable

* **Attributes** `active: string = ''` · `placement: 'top' | 'bottom' | 'start' | 'end' = 'top'` · `activation: 'auto' | 'manual' = 'auto'` · `without-scroll-controls: boolean = false`
* **Other fields** `tabGroup: HTMLElement` · `nav: HTMLElement`
* **Methods** `updateActiveTab() → void` · `updateScrollControls() → void`
* **Events** `wa-tab-show: { name: String }` · `wa-tab-hide: { name: String }`
* **Slots** `(default)` · `nav`
* **CSS variables** `--indicator-color` · `--track-color` · `--track-width`
* **Parts** `base` · `tab-group` · `nav` · `tabs` · `body` · `scroll-button` · `scroll-button-start` · `scroll-button-end` · `scroll-button__base` · `scroll-button__button`
* **Part migrations** `base → tab-group` · `scroll-button__base → scroll-button__button`
* **Angular outputs** `waTabShow` · `waTabHide` · `valueChange`
* **Angular inputs** `placement` · `activation` · `withoutScrollControls` · `active` · `value` · `indicatorColor` · `trackColor` · `trackWidth`
* **Java methods declared here** `addTab` · `bindActivation` · `bindActive` · `bindIndicatorColor` · `bindNoScrollControls` · `bindPlacement` · `bindTrackColor` · `bindTrackWidth` · `setActivation` · `setActive` · `setIndicatorColor` · `setNoScrollControls` · `setPlacement` · `setTrackColor` · `setTrackWidth`

## wa-tab-panel

[WaTabPanel](https://webawesome.com/docs/components/tab-panel) · Standard · stable

* **Accessible naming and role inputs** `role`
* **Attributes** `name: string = ''` · `active: boolean = false` · `role: string = 'tabpanel'`
* **Slots** `(default)`
* **CSS variables** `--padding`
* **Parts** `base` · `tab-panel`
* **Part migrations** `base → tab-panel`
* **Angular outputs** `name` · `active` · `lazy` · `padding`
* **Angular inputs** `name` · `active` · `lazy` · `padding`
* **Java methods declared here** `add` · `bindActive` · `bindPadding` · `bindPanelName` · `setActive` · `setPadding` · `setPanelTemplate`

## wa-tag

[WaTag](https://webawesome.com/docs/components/tag) · Standard · stable

* **Attributes** `variant: 'brand' | 'neutral' | 'success' | 'warning' | 'danger' = 'neutral'` · `appearance: 'accent' | 'filled' | 'outlined' | 'filled-outlined' = 'filled-outlined'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `pill: boolean = false` · `with-remove: boolean = false`
* **Events** `wa-remove`
* **Slots** `(default)`
* **Parts** `base` · `content` · `remove-button` · `remove-button__base` · `remove-button__button`
* **Part migrations** `remove-button__base → remove-button__button`
* **Angular outputs** `waRemove`
* **Angular inputs** `variant` · `appearance` · `size` · `pill` · `removable` · `withRemove`
* **Java methods declared here** `bindAppearance` · `bindPill` · `bindRemovable` · `bindSize` · `bindVariant` · `onRemove` · `setAppearance` · `setPill` · `setRemovable` · `setSize` · `setVariant` · `setWithRemove`

## wa-tag-input

[WaTagInput](https://webawesome.com/docs/components/tag-input) · Standard · experimental

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string | null` · `delimiter: string = ','` · `max-tags: number` · `min-tags: number` · `allow-duplicates: boolean = false` · `with-clear: boolean = false` · `placeholder: string = ''` · `label: string = ''` · `hint: string = ''` · `with-label: boolean = false` · `with-hint: boolean = false` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `readonly: boolean = false` · `required: boolean = false` · `autocapitalize: 'off' | 'none' | 'on' | 'sentences' | 'words' | 'characters'` · `autocorrect: boolean` · `autocomplete: string` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `spellcheck: boolean = true` · `inputmode: 'none' | 'text' | 'decimal' | 'numeric' | 'tel' | 'search' | 'email' | 'url'`
* **Other fields** `value: string[]` · `inputValue: string = ''`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void`
* **Events** `input: InputEvent` · `change: Event` · `blur` · `focus` · `wa-create` · `wa-clear` · `wa-invalid`
* **Slots** `label` · `start` · `end` · `clear-icon` · `hint`
* **Parts** `form-control-label` · `tag-input` · `start` · `tags` · `tag` · `tag__content` · `tag__remove-button` · `tag__remove-button__base` · `tag__remove-button__button` · `input` · `clear-button` · `end` · `hint`
* **States** `blank` · `readonly` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `tag__remove-button__base → tag__remove-button__button`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waCreate` · `wa-create` · `waClear` · `wa-clear` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `value` · `defaultValue` · `inputValue` · `delimiter` · `maxTags` · `minTags` · `allowDuplicates` · `withClear` · `placeholder` · `label` · `hint` · `withLabel` · `withHint` · `size` · `appearance` · `pill` · `readonly` · `required` · `autocapitalize` · `autocorrect` · `autocomplete` · `enterkeyhint` · `spellcheck` · `inputmode` · `name` · `disabled` · `form` · `validators` · `validationTarget`
* **Java methods declared here** `bindInputValue` · `bindValidationTarget` · `bindValidators` · `bindValue` · `blur` · `focus` · `resetValidity` · `setAllowDuplicates` · `setAppearance` · `setAutocapitalize` · `setAutocomplete` · `setAutocorrect` · `setBlurEvent` · `setChangeEvent` · `setClearEvent` · `setClearIcon` · `setCreateEvent` · `setCustomValidity` · `setDefaultValue` · `setDelimiter` · `setDisabled` · `setEnd` · `setEnterkeyhint` · `setFocusEvent` · `setForm` · `setHint` · `setHintSlot` · `setInputEvent` · `setInputValue` · `setInputmode` · `setInvalidEvent` · `setLabel` · `setLabelSlot` · `setMaxTags` · `setMinTags` · `setName` · `setPill` · `setPlaceholder` · `setReadOnly` · `setRequired` · `setSize` · `setSpellcheck` · `setStart` · `setValue` · `setWithClear` · `setWithHint` · `setWithLabel`

## wa-textarea

[WaTextArea](https://webawesome.com/docs/components/textarea) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `title: string = ''` · `value: string` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `label: string = ''` · `hint: string = ''` · `placeholder: string = ''` · `rows: number = 4` · `resize: 'none' | 'vertical' | 'horizontal' | 'both' | 'auto' = 'vertical'` · `readonly: boolean = false` · `required: boolean = false` · `minlength: number` · `maxlength: number` · `autocapitalize: 'off' | 'none' | 'on' | 'sentences' | 'words' | 'characters'` · `autocorrect: boolean` · `autocomplete: string` · `autofocus: boolean` · `enterkeyhint: 'enter' | 'done' | 'go' | 'next' | 'previous' | 'search' | 'send'` · `spellcheck: boolean = true` · `inputmode: 'none' | 'text' | 'decimal' | 'numeric' | 'tel' | 'search' | 'email' | 'url'` · `with-label: boolean = false` · `with-hint: boolean = false` · `with-count: boolean = false`
* **Other fields** `base: HTMLDivElement` · `sizeAdjuster: HTMLTextAreaElement` · `value`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `select() → void` · `scrollPosition(position: { top?: number; left?: number }) → { top: number; left: number } | undefined` · `setSelectionRange(selectionStart: number, selectionEnd: number, selectionDirection: 'forward' | 'backward' | 'none' = 'none') → void` · `setRangeText(replacement: string, start: number, end: number, selectMode: 'select' | 'start' | 'end' | 'preserve' = 'preserve') → void`
* **Events** `blur` · `change` · `focus` · `input` · `wa-invalid`
* **Slots** `label` · `hint`
* **Parts** `form-control-label` · `label` · `hint` · `textarea` · `base` · `textarea-wrapper` · `textarea-adjuster` · `count`
* **States** `blank` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → textarea-wrapper`
* **Angular outputs** `waFocus` · `waBlur` · `waInput` · `waChange` · `waInvalid` · `valueChange`
* **Angular inputs** `label` · `hint` · `placeholder` · `rows` · `resize` · `size` · `appearance` · `name` · `required` · `minlength` · `maxlength` · `autocapitalize` · `autocorrect` · `autocomplete` · `autofocus` · `enterkeyhint` · `spellcheck` · `inputmode` · `readonly` · `disabled` · `withLabel` · `withHint` · `withCount` · `backgroundColor` · `borderColor` · `borderWidth` · `boxShadow`
* **Java methods declared here** `bindAppearance` · `bindDisabled` · `bindFormName` · `bindHint` · `bindLabel` · `bindPlaceholder` · `bindReadonly` · `bindRequired` · `bindResize` · `bindRows` · `bindSize` · `bindValue` · `onBlur` · `onChange` · `onFocus` · `onInput` · `onInvalid` · `scrollPosition` · `setAppearance` · `setAutocapitalize` · `setAutocomplete` · `setAutocorrect` · `setAutofocus` · `setBackgroundColor` · `setBorderColor` · `setBorderWidth` · `setBoxShadow` · `setDisabled` · `setEnterkeyhint` · `setHint` · `setInputmode` · `setLabel` · `setMaxlength` · `setMinlength` · `setPlaceholder` · `setReadonly` · `setRequired` · `setResize` · `setRows` · `setSize` · `setSpellcheck` · `setValue` · `setWithCount` · `setWithHint` · `setWithLabel`

## wa-time-input

[WaTimeInput](https://webawesome.com/docs/components/time-input) · Standard · stable

* Native form-associated control. Check name, validity, reset and disabled state.
* **Accessible naming and role inputs** `label` · `hint`
* **Attributes** `value: string` · `required: boolean = false` · `readonly: boolean = false` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `appearance: 'filled' | 'outlined' | 'filled-outlined' = 'outlined'` · `pill: boolean = false` · `label: string = ''` · `hint: string = ''` · `autocomplete: string = ''` · `with-clear: boolean = false` · `with-now: boolean = false` · `with-label: boolean = false` · `with-hint: boolean = false` · `min: string = ''` · `max: string = ''` · `step: number | 'any' = 60` · `hour-format: WaTimeInputHourFormat = 'auto'` · `open: boolean = false` · `placement: WaTimeInputPlacement = 'bottom-start'` · `distance: number = 0`
* **Other fields** `popup: WaPopup` · `valueInput: HTMLInputElement` · `validationTarget` · `value: string` · `valueAsDate: Date | null` · `valueAsNumber: number`
* **Methods** `focus(options: FocusOptions) → void` · `blur() → void` · `show() → Promise<void>` · `hide() → Promise<void>` · `formStateRestoreCallback(state: string | File | FormData | null) → void`
* **Events** `input: InputEvent` · `change: Event` · `focus` · `blur` · `wa-clear` · `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide` · `wa-invalid`
* **Slots** `label` · `hint` · `start` · `end` · `clear-icon` · `expand-icon` · `footer`
* **CSS variables** `--show-duration = var(--wa-transition-fast)` · `--hide-duration = var(--wa-transition-fast)` · `--column-item-height = 2.25em` · `--column-width = 3em`
* **Parts** `form-control` · `form-control-label` · `label` · `form-control-input` · `hint` · `base` · `time-input` · `input-wrapper` · `start` · `end` · `input` · `segment` · `segment-literal` · `clear-button` · `expand-button` · `expand-icon` · `popup` · `columns` · `column` · `column-item` · `column-item-selected` · `now-button`
* **States** `blank` · `open` · `disabled` · `required` · `optional` · `valid` · `invalid` · `user-valid` · `user-invalid`
* **Part migrations** `label → form-control-label` · `base → time-input`
* **Angular outputs** `waInput` · `wa-input` · `waChange` · `wa-change` · `waFocus` · `wa-focus` · `waBlur` · `wa-blur` · `waClear` · `wa-clear` · `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide` · `waInvalid` · `wa-invalid` · `valueChange`
* **Angular inputs** `name` · `value` · `form` · `disabled` · `required` · `readonly` · `size` · `appearance` · `pill` · `label` · `hint` · `autocomplete` · `withClear` · `withNow` · `withLabel` · `withHint` · `min` · `max` · `step` · `hourFormat` · `open` · `placement` · `distance` · `showDuration` · `hideDuration` · `columnItemHeight` · `columnWidth`
* **Java methods declared here** `bind` · `blur` · `focus` · `hide` · `show`

## wa-timeline

[WaTimeline](https://webawesome.com/docs/components/timeline) · Standard · experimental

* **Accessible naming and role inputs** `label`
* **Attributes** `orientation: 'horizontal' | 'vertical' | 'auto' = 'vertical'` · `marker-placement: 'start' | 'end' | 'alternate' = 'start'` · `marker-alignment: 'start' | 'center' = 'start'` · `label: string = ''`
* **Slots** `(default)`
* **CSS variables** `--gap = var(--wa-space-l)` · `--marker-size = 1em` · `--icon-marker-size = 2em` · `--connector-color = var(--wa-color-neutral-fill-normal)` · `--connector-width = var(--wa-border-width-m)` · `--connector-gap = 0.35em`
* **Parts** `timeline`
* **States** `stacked`
* **Angular outputs** `orientation` · `markerPlacement` · `markerAlignment` · `label`
* **Angular inputs** `orientation` · `markerPlacement` · `markerAlignment` · `label`
* **Java methods declared here** `addItem` · `setConnectorColor` · `setConnectorGap` · `setConnectorWidth` · `setGap` · `setIconMarkerSize` · `setLabel` · `setMarkerAlignment` · `setMarkerPlacement` · `setMarkerSize` · `setOrientation`

## wa-timeline-item

[WaTimelineItem](https://webawesome.com/docs/components/timeline-item) · Standard · experimental

* **Accessible naming and role inputs** `role`
* **Attributes** `variant: 'neutral' | 'brand' | 'success' | 'warning' | 'danger' = 'neutral'` · `with-opposite: boolean = false` · `with-icon: boolean = false` · `role: string = 'listitem'`
* **Slots** `(default)` · `opposite` · `icon`
* **CSS variables** `--marker-size` · `--icon-marker-size` · `--connector-gap`
* **Parts** `timeline-item` · `marker` · `connector` · `content` · `opposite`
* **Angular outputs** `variant` · `withOpposite` · `withIcon`
* **Angular inputs** `variant` · `withOpposite` · `withIcon`
* **Java methods declared here** `addIcon` · `addOpposite` · `setConnectorGap` · `setIconMarkerSize` · `setMarkerSize` · `setVariant` · `setWithIcon` · `setWithOpposite`

## wa-toast

[WaToast](https://webawesome.com/docs/components/toast) · Pro · stable

* **Attributes** `placement: | 'top-start' | 'top-center' | 'top-end' | 'bottom-start' | 'bottom-center' | 'bottom-end' = 'top-end'`
* **Other fields** `stack: HTMLElement`
* **Methods** `create(message: string, options: ToastCreateOptions) → Promise<WaToastItem>`
* **Slots** `(default)`
* **CSS variables** `--gap = var(--wa-space-s)` · `--width = 28rem`
* **Parts** `stack`
* **States** `visible`
* **Angular outputs** `placement`
* **Angular inputs** `placement`
* **Java methods declared here** `create` · `setGap` · `setPlacement` · `setWidth`

## wa-toast-item

[WaToastItemElement](https://webawesome.com/docs/components/toast) · Pro · stable

* **Attributes** `variant: 'brand' | 'success' | 'warning' | 'danger' | 'neutral' = 'neutral'` · `size: 'xs' | 's' | 'm' | 'l' | 'xl' = 'm'` · `duration: number = 5000` · `with-icon: boolean = false`
* **Other fields** `toastItemElement: HTMLElement`
* **Methods** `hide() → Promise<void>`
* **Events** `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide`
* **Slots** `(default)` · `icon`
* **CSS variables** `--accent-width` · `--padding` · `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)`
* **Parts** `toast-item` · `accent` · `icon` · `content` · `close-button` · `progress-ring` · `progress-ring__base` · `progress-ring__progress-ring` · `progress-ring__label` · `progress-ring__track` · `progress-ring__indicator` · `close-icon` · `close-icon__svg`
* **Part migrations** `progress-ring__base → progress-ring__progress-ring`
* **Angular outputs** `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide`
* **Angular inputs** `variant` · `size` · `duration` · `withIcon` · `padding`
* **Java methods declared here** `addIcon` · `hide` · `onAfterHide` · `onAfterShow` · `onHide` · `onShow` · `setDuration` · `setPadding` · `setSize` · `setVariant` · `startTimer` · `stopTimer` · `timeLeft`

## wa-tooltip

[WaTooltip](https://webawesome.com/docs/components/tooltip) · Standard · stable

* **Attributes** `placement: | 'top' | 'top-start' | 'top-end' | 'right' | 'right-start' | 'right-end' | 'bottom' | 'bottom-start' | 'bottom-end' | 'left' | 'left-start' | 'left-end' = 'top'` · `disabled: boolean = false` · `distance: number = 8` · `open: boolean = false` · `skidding: number = 0` · `show-delay: number = 150` · `hide-delay: number = 0` · `trigger: string = 'hover focus'` · `without-arrow: boolean = false` · `for: string | null = null`
* **Other fields** `defaultSlot: HTMLSlotElement` · `body: HTMLElement` · `popup: WaPopup` · `anchor: null | Element = null`
* **Methods** `show() → Promise<void>` · `hide() → Promise<void>`
* **Events** `wa-show` · `wa-after-show` · `wa-hide` · `wa-after-hide`
* **Slots** `(default)`
* **CSS variables** `--max-width`
* **Parts** `base` · `tooltip` · `base__popup` · `base__arrow` · `tooltip__popup` · `tooltip__arrow` · `body`
* **Part migrations** `base → tooltip` · `base__popup → tooltip__popup` · `base__arrow → tooltip__arrow`
* **Angular outputs** `waShow` · `wa-show` · `waAfterShow` · `wa-after-show` · `waHide` · `wa-hide` · `waAfterHide` · `wa-after-hide`
* **Angular inputs** `content` · `for` · `placement` · `disabled` · `distance` · `skidding` · `open` · `hoist` · `showDelay` · `hideDelay` · `trigger` · `withoutArrow` · `backgroundColor` · `borderRadius` · `maxWidth` · `padding` · `arrowSize`
* **Java methods declared here** `anchorExpression` · `bindBackgroundColor` · `bindBorderRadius` · `bindDisabled` · `bindDistance` · `bindForId` · `bindHideDelay` · `bindHoist` · `bindMaxWidth` · `bindOpen` · `bindPadding` · `bindPlacement` · `bindShowDelay` · `bindSkidding` · `bindTrigger` · `hideExpression` · `onAfterHide` · `onAfterShow` · `onHide` · `onShow` · `setBackgroundColor` · `setBorderRadius` · `setDisabled` · `setDistance` · `setForId` · `setHideDelay` · `setHoist` · `setMaxWidth` · `setNoArrow` · `setOpen` · `setPadding` · `setPlacement` · `setShowDelay` · `setSkidding` · `setTrigger` · `showExpression`

## wa-tree

[WaTree](https://webawesome.com/docs/components/tree) · Standard · stable

* **Accessible naming and role inputs** `role`
* **Attributes** `selection: 'single' | 'multiple' | 'leaf' | 'leaf-multiple' = 'single'` · `tabindex: number = 0` · `role: string = 'tree'`
* **Other fields** `defaultSlot: HTMLSlotElement` · `expandedIconSlot: HTMLSlotElement` · `collapsedIconSlot: HTMLSlotElement`
* **Events** `wa-selection-change: { selection: WaTreeItem[] }`
* **Slots** `(default)` · `expand-icon` · `collapse-icon`
* **CSS variables** `--indent-size = var(--wa-space-m)` · `--indent-guide-color = var(--wa-color-surface-border)` · `--indent-guide-offset = 0` · `--indent-guide-style = solid` · `--indent-guide-width = 0`
* **Parts** `base` · `tree`
* **Part migrations** `base → tree`
* **Angular outputs** `waSelectionChange`
* **Angular inputs** `selection` · `name` · `indentSize` · `indentGuideColor` · `indentGuideOffset` · `indentGuideStyle` · `indentGuideWidth`
* **Java methods declared here** `add` · `bind` · `bindIndentGuideColor` · `bindIndentGuideOffset` · `bindIndentGuideStyle` · `bindIndentGuideWidth` · `bindIndentSize` · `bindSelection` · `onSelectionChange` · `setIndentGuideColor` · `setIndentGuideOffset` · `setIndentGuideStyle` · `setIndentGuideWidth` · `setIndentSize` · `setSelection`

## wa-tree-item

[WaTreeItem](https://webawesome.com/docs/components/tree-item) · Standard · stable

* **Accessible naming and role inputs** `role`
* **Attributes** `expanded: boolean = false` · `selected: boolean = false` · `disabled: boolean = false` · `lazy: boolean = false` · `tabindex: number = -1` · `role: string = 'treeitem'`
* **Other fields** `indeterminate: boolean = false` · `isLeaf: boolean = false` · `loading: boolean = false` · `selectable: boolean = false` · `_treeItemContext: TreeItemContext = { depth: 0, expanded: this.expanded }` · `_parentTreeContext: TreeItemContext | null = null` · `defaultSlot: HTMLSlotElement` · `childrenSlot: HTMLSlotElement` · `itemElement: HTMLDivElement` · `childrenContainer: HTMLDivElement` · `expandButtonSlot: HTMLSlotElement`
* **Methods** `getChildrenItems({ includeDisabled = true }: { includeDisabled?: boolean } = {}) → WaTreeItem[]`
* **Events** `wa-expand` · `wa-after-expand` · `wa-collapse` · `wa-after-collapse` · `wa-lazy-change` · `wa-lazy-load`
* **Slots** `(default)` · `expand-icon` · `collapse-icon`
* **CSS variables** `--show-duration = var(--wa-transition-normal)` · `--hide-duration = var(--wa-transition-normal)`
* **Parts** `base` · `tree-item` · `item` · `indentation` · `expand-button` · `spinner` · `spinner__base` · `spinner__spinner` · `label` · `children` · `checkbox` · `checkbox__base` · `checkbox__checkbox` · `checkbox__control` · `checkbox__checked-icon` · `checkbox__indeterminate-icon` · `checkbox__label`
* **States** `disabled` · `expanded` · `indeterminate` · `selected`
* **Part migrations** `base → tree-item` · `spinner__base → spinner__spinner` · `checkbox__base → checkbox__checkbox`
* **Angular outputs** `waExpand` · `waAfterExpand` · `waCollapse` · `waAfterCollapse` · `lazyChange` · `waLazyLoad`
* **Angular inputs** `expanded` · `selected` · `disabled` · `lazy` · `data` · `value` · `selectionBackgroundColor` · `selectionIndicatorColor` · `expandButtonColor` · `showDuration` · `hideDuration`
* **Java methods declared here** `add` · `bindDisabled` · `bindExpandButtonColor` · `bindExpanded` · `bindHideDuration` · `bindLazyLoading` · `bindSelected` · `bindSelectionBackgroundColor` · `bindSelectionIndicatorColor` · `bindShowDuration` · `onAfterCollapse` · `onAfterExpand` · `onCollapse` · `onExpand` · `onLazyChange` · `onLazyLoad` · `setCollapseIcon` · `setDisabled` · `setExpandButtonColor` · `setExpandIcon` · `setExpanded` · `setHideDuration` · `setLazyLoading` · `setSelected` · `setSelectionBackgroundColor` · `setSelectionIndicatorColor` · `setShowDuration`

## wa-video

[WaVideo](https://webawesome.com/docs/components/video) · Pro · stable

* **Attributes** `controls: 'none' | 'standard' | 'full' = 'standard'` · `thumbnails: string = ''` · `src: string = ''` · `poster: string = ''` · `title: string = ''` · `playing: boolean = false` · `muted: boolean = false` · `volume: number = 1` · `duration: number = 0` · `currentTime: number = 0` · `autoplay: boolean = false` · `loop: boolean = false` · `autoplay-muted: boolean = false` · `autoplay-on-visible: boolean = false` · `preload: 'auto' | 'metadata' | 'none' = 'metadata'` · `icon-library: string = 'system'`
* **Events** `timeupdate: Event` · `play` · `pause` · `volumechange` · `error` · `ended` · `loadedmetadata`
* **Slots** `(default)` · `controls-start` · `controls-after-play` · `poster-icon` · `play-icon` · `pause-icon` · `volume-icon` · `mute-icon` · `fullscreen-icon` · `exit-fullscreen-icon`
* **CSS variables** `--controls-color = white` · `--controls-background = var(--wa-color-surface-default)` · `--poster-play-button-background = var(--wa-color-surface-default)` · `--aspect-ratio = 16 / 9`
* **Parts** `base` · `video-wrapper` · `body` · `player` · `video` · `controls` · `controls-overlay` · `timeline` · `thumbnail` · `poster-overlay` · `poster-play-button` · `video-title-overlay` · `caption-overlay` · `caption` · `timeline-track` · `timeline-indicator` · `timeline-thumb`
* **Part migrations** `base → video-wrapper`
* **Angular outputs** `waPlay` · `play` · `waPause` · `pause` · `waTimeupdate` · `timeupdate` · `waVolumechange` · `volumechange` · `waError` · `error` · `waEnded` · `ended` · `waLoadedmetadata` · `loadedmetadata`
* **Angular inputs** `controls` · `thumbnails` · `src` · `poster` · `title` · `playing` · `muted` · `volume` · `duration` · `currentTime` · `autoplay` · `loop` · `autoplayMuted` · `autoplayOnVisible` · `preload` · `iconLibrary`
* **Java methods declared here** `exitFullscreen` · `pause` · `play` · `requestFullscreen` · `seek` · `setAspectRatio` · `setAutoplay` · `setAutoplayMuted` · `setAutoplayOnVisible` · `setControls` · `setControlsAfterPlay` · `setControlsBackground` · `setControlsColor` · `setControlsStart` · `setCurrentTime` · `setDuration` · `setEndedEvent` · `setErrorEvent` · `setExitFullscreenIcon` · `setFullscreenIcon` · `setIconLibrary` · `setLoadedmetadataEvent` · `setLoop` · `setMuteIcon` · `setMuted` · `setPauseEvent` · `setPauseIcon` · `setPlayEvent` · `setPlayIcon` · `setPlaybackRate` · `setPlaybackVolume` · `setPlaying` · `setPoster` · `setPosterIcon` · `setPosterPlayButtonBackground` · `setPreload` · `setSrc` · `setThumbnails` · `setTimeupdateEvent` · `setTitle` · `setVolume` · `setVolumeIcon` · `setVolumechangeEvent` · `toggleMute` · `togglePlay`

## wa-video-playlist

[WaVideoPlaylist](https://webawesome.com/docs/components/video-playlist) · Pro · stable

* **Attributes** `controls: 'none' | 'standard' | 'full' = 'full'` · `icon-library: string = 'system'`
* **Events** `wa-video-change`
* **Slots** `(default)`
* **Parts** `base` · `video-playlist` · `playlist` · `playlist-item` · `playlist-thumbnail` · `playlist-title` · `playlist-duration`
* **Part migrations** `base → video-playlist`
* **Angular outputs** `waVideoChange` · `wa-video-change`
* **Angular inputs** `controls` · `iconLibrary`
* **Java methods declared here** `goTo` · `next` · `previous` · `setControls` · `setIconLibrary` · `setVideoChangeEvent`

## wa-zoomable-frame

[WaZoomableFrame](https://webawesome.com/docs/components/zoomable-frame) · Standard · stable

* **Accessible naming and role inputs** `label`
* **Attributes** `src: string` · `srcdoc: string` · `allow: string` · `allowfullscreen: boolean = false` · `loading: 'eager' | 'lazy' = 'eager'` · `name: string` · `referrerpolicy: string` · `sandbox: string` · `label: string = ''` · `zoom: number = 1` · `zoom-levels: string = '25% 50% 75% 100% 125% 150% 175% 200%'` · `without-controls: boolean = false` · `without-interaction: boolean = false` · `with-theme-sync: boolean = false`
* **Other fields** `iframe: HTMLIFrameElement`
* **Events** `load: Event` · `error: Event`
* **Slots** `zoom-in-icon` · `zoom-out-icon`
* **Parts** `iframe` · `controls` · `zoom-in-button` · `zoom-out-button`
* **Angular outputs** `load` · `error`
* **Angular inputs** `src` · `srcdoc` · `allowfullscreen` · `loading` · `referrerpolicy` · `sandbox` · `allow` · `name` · `label` · `zoom` · `zoomLevels` · `withoutControls` · `withoutInteraction` · `withThemeSync`
* **Java methods declared here** `bindDisabled` · `bindHeight` · `bindMaxZoom` · `bindMinZoom` · `bindPanX` · `bindPanY` · `bindWidth` · `bindZoom` · `setAllow` · `setDisabled` · `setHeight` · `setLabel` · `setMaxZoom` · `setMinZoom` · `setName` · `setPanX` · `setPanY` · `setWidth` · `setWithThemeSync` · `setZoom` · `setZoomLevels` · `zoomIn` · `zoomOut`
