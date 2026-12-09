package com.jwebmp.webawesome.components.range;

import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.Script;
import lombok.Getter;
/**
 * The WaRange component is a slider input that allows users to select a value from a range.
 * It supports features like labeling, hints, min/max values, tooltips, and custom styling.
 * <p>
 * This component renders as a wa-slider HTML element and supports various customization options
 * through properties and CSS custom properties.
 */
@Getter
@NgImportReference(value = "WaSliderDirective", reference = "angular-awesome")
@NgImportModule("WaSliderDirective")
public class WaRange<J extends WaRange<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, FocusTokenCapable<J>, ComponentGroupTokenCapable<J> {
    /**
     * Hint text to display below the slider
     */
    private String hint;

    /**
     * Label text to display above the slider
     */
    private String label;

    /**
     * Default value of the slider
     */
    private Number defaultValue;

    /**
     * Current value of the slider
     */
    private Number value;

    /**
     * Whether the slider is disabled
     */
    private Boolean disabled;

    /**
     * Whether the slider is read-only
     */
    private Boolean readonly;

    /**
     * Whether the slider is required
     */
    private Boolean required;

    /**
     * Form association (by id)
     */
    private String form;

    /**
     * SSR optimization for label slot
     */
    private Boolean withLabel;

    /**
     * SSR optimization for hint slot
     */
    private Boolean withHint;

    /**
     * Enables dual-thumb range selection
     */
    private Boolean range;

    /**
     * Min value for range selection
     */
    private Number minValue;

    /**
     * Max value for range selection
     */
    private Number maxValue;

    /**
     * Slider orientation (horizontal or vertical)
     */
    private String orientation;

    /**
     * Slider size (small, medium, large)
     */
    private String size;

    /**
     * Starting value for the filled indicator
     */
    private Number indicatorOffset;

    /**
     * Shows markers at each step
     */
    private Boolean withMarkers;

    /**
     * Shows tooltip with current value
     */
    private Boolean withTooltip;

    /**
     * Distance of tooltip from thumb
     */
    private Number tooltipDistance;

    /**
     * Tooltip placement
     */
    private RangeTooltipPosition tooltipPlacement;

    /**
     * Autofocus the slider when page loads
     */
    private Boolean autofocus;

    /**
     * Minimum value allowed
     */
    private Number min;

    /**
     * Maximum value allowed
     */
    private Number max;

    /**
     * Step size for value changes, measured from the minimum value.
     */
    private Number step;

    /**
     * Position of the tooltip (Top, Bottom, None)
     * @deprecated Use tooltipPlacement and withTooltip instead
     */
    @Deprecated
    private RangeTooltipPosition tooltipPosition;

    /**
     * Color of the active (filled) part of the track
     */
    private String trackColourActive;

    /**
     * Color of the inactive (unfilled) part of the track
     */
    private String trackColourInactive;

    /**
     * Height of the track
     */
    private String trackHeight;

    /**
     * Offset of the active track
     */
    private Number trackActiveOffset;

    /**
     * Color of the thumb
     */
    private String thumbColor;

    /**
     * Size of the thumb
     */
    private String thumbSize;

    /**
     * Shadow effect for the thumb
     */
    private String thumbShadow;

    /**
     * Gap around the thumb
     */
    private String thumbGap;

    /**
     * Offset of the tooltip from the thumb
     */
    private String tooltipOffset;

    /**
     * Width of the track
     */
    private String trackSize;

    /**
     * Width of the marker
     */
    private String markerWidth;

    /**
     * Height of the marker
     */
    private String markerHeight;

    /**
     * Width of the thumb
     */
    private String thumbWidth;

    /**
     * Height of the thumb
     */
    private String thumbHeight;

    /**
     * Custom formatter for the tooltip value
     */
    private String tooltipFormatter;

    /**
     * Sets the hint property: hint text to display below the slider.
     *
     * @param hint hint text to display below the slider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHint(String hint) {
        this.hint = hint;
        return (J) this;
    }

    /**
     * Sets the label property: label text to display above the slider.
     *
     * @param label label text to display above the slider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the default value property: default value of the slider.
     *
     * @param defaultValue default value of the slider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDefaultValue(Number defaultValue) {
        this.defaultValue = defaultValue;
        return (J) this;
    }

    /**
     * Sets the value property: current value of the slider.
     *
     * @param value current value of the slider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setValue(Number value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the disabled property: whether the slider is disabled.
     *
     * @param disabled whether the slider is disabled
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the readonly property: whether the slider is read-only.
     *
     * @param readonly whether the slider is read-only
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setReadonly(Boolean readonly) {
        this.readonly = readonly;
        return (J) this;
    }

    /**
     * Sets the required property: whether the slider is required.
     *
     * @param required whether the slider is required
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRequired(Boolean required) {
        this.required = required;
        return (J) this;
    }

    /**
     * Sets the form property: form association (by id).
     *
     * @param form form association (by id)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setForm(String form) {
        this.form = form;
        return (J) this;
    }

    /**
     * Sets the with label property: SSR optimization for label slot.
     *
     * @param withLabel SSR optimization for label slot
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithLabel(Boolean withLabel) {
        this.withLabel = withLabel;
        return (J) this;
    }

    /**
     * Sets the with hint property: SSR optimization for hint slot.
     *
     * @param withHint SSR optimization for hint slot
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithHint(Boolean withHint) {
        this.withHint = withHint;
        return (J) this;
    }

    /**
     * Sets the range property: enables dual-thumb range selection.
     *
     * @param range enables dual-thumb range selection
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRange(Boolean range) {
        this.range = range;
        return (J) this;
    }

    /**
     * Sets the min value property: min value for range selection.
     *
     * @param minValue min value for range selection
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMinValue(Number minValue) {
        this.minValue = minValue;
        return (J) this;
    }

    /**
     * Sets the max value property: max value for range selection.
     *
     * @param maxValue max value for range selection
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMaxValue(Number maxValue) {
        this.maxValue = maxValue;
        return (J) this;
    }

    /**
     * Sets the orientation property: slider orientation (horizontal or vertical).
     *
     * @param orientation slider orientation (horizontal or vertical)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOrientation(String orientation) {
        this.orientation = orientation;
        return (J) this;
    }

    /**
     * Sets the size property: slider size (small, medium, large).
     *
     * @param size slider size (small, medium, large)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(String size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the indicator offset property: starting value for the filled indicator.
     *
     * @param indicatorOffset starting value for the filled indicator
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIndicatorOffset(Number indicatorOffset) {
        this.indicatorOffset = indicatorOffset;
        return (J) this;
    }

    /**
     * Sets the with markers property: shows markers at each step.
     *
     * @param withMarkers shows markers at each step
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithMarkers(Boolean withMarkers) {
        this.withMarkers = withMarkers;
        return (J) this;
    }

    /**
     * Sets the with tooltip property: shows tooltip with current value.
     *
     * @param withTooltip shows tooltip with current value
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithTooltip(Boolean withTooltip) {
        this.withTooltip = withTooltip;
        return (J) this;
    }

    /**
     * Sets the tooltip distance property: distance of tooltip from thumb.
     *
     * @param tooltipDistance distance of tooltip from thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTooltipDistance(Number tooltipDistance) {
        this.tooltipDistance = tooltipDistance;
        return (J) this;
    }

    /**
     * Sets the tooltip placement property: tooltip placement.
     *
     * @param tooltipPlacement tooltip placement
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTooltipPlacement(RangeTooltipPosition tooltipPlacement) {
        this.tooltipPlacement = tooltipPlacement;
        return (J) this;
    }

    /**
     * Sets the autofocus property: autofocus the slider when page loads.
     *
     * @param autofocus autofocus the slider when page loads
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAutofocus(Boolean autofocus) {
        this.autofocus = autofocus;
        return (J) this;
    }

    /**
     * Sets the min property: minimum value allowed.
     *
     * @param min minimum value allowed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMin(Number min) {
        this.min = min;
        return (J) this;
    }

    /**
     * Sets the max property: maximum value allowed.
     *
     * @param max maximum value allowed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMax(Number max) {
        this.max = max;
        return (J) this;
    }

    /**
     * Sets the step property: step size for value changes, measured from the minimum value.
     *
     * @param step step size for value changes, measured from the minimum value
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStep(Number step) {
        this.step = step;
        return (J) this;
    }

    /**
     * Sets the tooltip position property: position of the tooltip (Top, Bottom, None).
     *
     * @param tooltipPosition position of the tooltip (Top, Bottom, None)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTooltipPosition(RangeTooltipPosition tooltipPosition) {
        this.tooltipPosition = tooltipPosition;
        return (J) this;
    }

    /**
     * Sets the track colour active property: color of the active (filled) part of the track.
     *
     * @param trackColourActive color of the active (filled) part of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackColourActive(String trackColourActive) {
        this.trackColourActive = trackColourActive;
        return (J) this;
    }

    /**
     * Sets the track colour inactive property: color of the inactive (unfilled) part of the track.
     *
     * @param trackColourInactive color of the inactive (unfilled) part of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackColourInactive(String trackColourInactive) {
        this.trackColourInactive = trackColourInactive;
        return (J) this;
    }

    /**
     * Sets the track height property: height of the track.
     *
     * @param trackHeight height of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackHeight(String trackHeight) {
        this.trackHeight = trackHeight;
        return (J) this;
    }

    /**
     * Sets the track active offset property: offset of the active track.
     *
     * @param trackActiveOffset offset of the active track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackActiveOffset(Number trackActiveOffset) {
        this.trackActiveOffset = trackActiveOffset;
        return (J) this;
    }

    /**
     * Sets the thumb color property: color of the thumb.
     *
     * @param thumbColor color of the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbColor(String thumbColor) {
        this.thumbColor = thumbColor;
        return (J) this;
    }

    /**
     * Sets the thumb size property: size of the thumb.
     *
     * @param thumbSize size of the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbSize(String thumbSize) {
        this.thumbSize = thumbSize;
        return (J) this;
    }

    /**
     * Sets the thumb shadow property: shadow effect for the thumb.
     *
     * @param thumbShadow shadow effect for the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbShadow(String thumbShadow) {
        this.thumbShadow = thumbShadow;
        return (J) this;
    }

    /**
     * Sets the thumb gap property: gap around the thumb.
     *
     * @param thumbGap gap around the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbGap(String thumbGap) {
        this.thumbGap = thumbGap;
        return (J) this;
    }

    /**
     * Sets the tooltip offset property: offset of the tooltip from the thumb.
     *
     * @param tooltipOffset offset of the tooltip from the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTooltipOffset(String tooltipOffset) {
        this.tooltipOffset = tooltipOffset;
        return (J) this;
    }

    /**
     * Sets the track size property: width of the track.
     *
     * @param trackSize width of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackSize(String trackSize) {
        this.trackSize = trackSize;
        return (J) this;
    }

    /**
     * Sets the marker width property: width of the marker.
     *
     * @param markerWidth width of the marker
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMarkerWidth(String markerWidth) {
        this.markerWidth = markerWidth;
        return (J) this;
    }

    /**
     * Sets the marker height property: height of the marker.
     *
     * @param markerHeight height of the marker
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMarkerHeight(String markerHeight) {
        this.markerHeight = markerHeight;
        return (J) this;
    }

    /**
     * Sets the thumb width property: width of the thumb.
     *
     * @param thumbWidth width of the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbWidth(String thumbWidth) {
        this.thumbWidth = thumbWidth;
        return (J) this;
    }

    /**
     * Sets the thumb height property: height of the thumb.
     *
     * @param thumbHeight height of the thumb
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setThumbHeight(String thumbHeight) {
        this.thumbHeight = thumbHeight;
        return (J) this;
    }

    /**
     * Sets the tooltip formatter property: custom formatter for the tooltip value.
     *
     * @param tooltipFormatter custom formatter for the tooltip value
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTooltipFormatter(String tooltipFormatter) {
        this.tooltipFormatter = tooltipFormatter;
        return (J) this;
    }

    public WaRange() {
        setTag("wa-slider");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (hint != null) {
                addAttribute("hint", hint);
            }
            if (label != null) {
                addAttribute("label", label);
            }
            if (!Strings.isNullOrEmpty(getName())) {
                addAttribute("name", getName());
            }
            if (!Strings.isNullOrEmpty(form)) {
                addAttribute("form", form);
            }
            if (defaultValue != null) {
                addAttribute("default-value", defaultValue.toString());
            }
            if (value != null) {
                addAttribute("value", value.toString());
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (readonly != null && readonly) {
                addAttribute("readonly", "");
            }
            if (required != null && required) {
                addAttribute("required", "");
            }
            if (withLabel != null && withLabel) {
                addAttribute("with-label", "");
            }
            if (withHint != null && withHint) {
                addAttribute("with-hint", "");
            }
            if (range != null && range) {
                addAttribute("range", "");
            }
            if (minValue != null) {
                addAttribute("min-value", minValue.toString());
            }
            if (maxValue != null) {
                addAttribute("max-value", maxValue.toString());
            }
            if (!Strings.isNullOrEmpty(orientation)) {
                addAttribute("orientation", orientation);
            }
            if (!Strings.isNullOrEmpty(size)) {
                addAttribute("size", size);
            }
            if (indicatorOffset != null) {
                addAttribute("indicator-offset", indicatorOffset.toString());
            }
            if (withMarkers != null && withMarkers) {
                addAttribute("with-markers", "");
            }
            if (withTooltip != null && withTooltip) {
                addAttribute("with-tooltip", "");
            }
            if (tooltipDistance != null) {
                addAttribute("tooltip-distance", tooltipDistance.toString());
            }
            if (tooltipPlacement != null) {
                addAttribute("tooltip-placement", tooltipPlacement.toString());
            }
            if (autofocus != null && autofocus) {
                addAttribute("autofocus", "");
            }
            if (min != null) {
                addAttribute("min", min.toString());
            }
            if (max != null) {
                addAttribute("max", max.toString());
            }
            if (step != null) {
                addAttribute("step", step.toString());
            }
            // Handle deprecated tooltipPosition for backward compatibility
            if (tooltipPosition != null) {
                if (tooltipPosition != RangeTooltipPosition.None) {
                    if (withTooltip == null) {
                        addAttribute("with-tooltip", "");
                    }
                    if (tooltipPlacement == null) {
                        addAttribute("tooltip-placement", tooltipPosition.toString());
                    }
                }
                // For backward compatibility
                addAttribute("tooltip", tooltipPosition.toString());
            }
            if (!Strings.isNullOrEmpty(trackColourActive)) {
                addStyle("--track-color-active", trackColourActive);
            }
            if (!Strings.isNullOrEmpty(trackColourInactive)) {
                addStyle("--track-color-inactive", trackColourInactive);
            }
            if (!Strings.isNullOrEmpty(trackHeight)) {
                addStyle("--track-height", trackHeight);
            }
            if (trackActiveOffset != null) {
                addStyle("--track-active-offset", trackActiveOffset.toString());
            }
            if (!Strings.isNullOrEmpty(thumbColor)) {
                addStyle("--thumb-color", thumbColor);
            }
            if (!Strings.isNullOrEmpty(thumbSize)) {
                addStyle("--thumb-size", thumbSize);
            }
            if (!Strings.isNullOrEmpty(thumbShadow)) {
                addStyle("--thumb-shadow", thumbShadow);
            }
            if (!Strings.isNullOrEmpty(thumbGap)) {
                addStyle("--thumb-gap", thumbGap);
            }
            if (!Strings.isNullOrEmpty(tooltipOffset)) {
                addStyle("--tooltip-offset", tooltipOffset);
            }
            if (!Strings.isNullOrEmpty(trackSize)) {
                addStyle("--track-size", trackSize);
            }
            if (!Strings.isNullOrEmpty(markerWidth)) {
                addStyle("--marker-width", markerWidth);
            }
            if (!Strings.isNullOrEmpty(markerHeight)) {
                addStyle("--marker-height", markerHeight);
            }
            if (!Strings.isNullOrEmpty(thumbWidth)) {
                addStyle("--thumb-width", thumbWidth);
            }
            if (!Strings.isNullOrEmpty(thumbHeight)) {
                addStyle("--thumb-height", thumbHeight);
            }
        }
        super.init();
    }

    @Override
    protected StringBuilder renderAfterTag() {
        var sb = super.renderAfterTag();
        if (sb == null) {
            sb = new StringBuilder();
        }
        if (tooltipFormatter == null) {
            return sb;
        }

        Script<?, ?> script = new Script<>();
        script.setText("""
                const range = document.querySelector('%s');
                range.tooltipFormatter = value => `%s`;
                """.formatted(getID(true), tooltipFormatter));
        sb.append(script.toString(0));
        return sb;
    }
}
