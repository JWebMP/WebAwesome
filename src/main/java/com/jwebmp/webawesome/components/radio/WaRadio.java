package com.jwebmp.webawesome.components.radio;

import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.Size;
import lombok.Getter;
/**
 * Represents a Web Awesome radio component.
 * This class provides methods to configure the radio component's attributes.
 * <p>
 * Attributes:
 * - `value`: The value of the radio component
 * - `disabled`: Whether the radio component is disabled
 * - `size`: The size of the radio component (small, medium, large)
 * - `appearance`: Visual appearance style (default is standard radio, "button" for button-like appearance)
 * - `asPill`: Whether to display the radio button with rounded pill-shaped edges (when appearance="button")
 * <p>
 * Slots:
 * - default: The text content of the radio
 * - start: Icon or element before the text (when appearance="button")
 * - end: Icon or element after the text (when appearance="button")
 * <p>
 * Styling Properties for standard radio:
 * - `styleBackgroundColor`: Sets the --background-color CSS property
 * - `styleBackgroundColorChecked`: Sets the --background-color-checked CSS property
 * - `styleBorderColor`: Sets the --border-color CSS property
 * - `styleBorderColorChecked`: Sets the --border-color-checked CSS property
 * - `styleBorderStyle`: Sets the --border-style CSS property
 * - `styleBorderWidth`: Sets the --border-width CSS property
 * - `styleBoxShadow`: Sets the --box-shadow CSS property
 * - `styleCheckedIconColor`: Sets the --checked-icon-color CSS property
 * - `styleCheckedIconScale`: Sets the --checked-icon-scale CSS property
 * - `styleToggleSize`: Sets the --toggle-size CSS property
 * <p>
 * Additional styling properties when appearance="button":
 * - `styleIndicatorColor`: Sets the --indicator-color CSS property
 * - `styleIndicatorWidth`: Sets the --indicator-width CSS property
 * - `styleDisplay`: Sets the --display CSS property
 * <p>
 * Usage examples:
 * <pre>
 * // Basic radio
 * WaRadio radio = new WaRadio();
 * radio.setValue("option1");
 * radio.setText("Option 1");
 *
 * // Radio button (replaces deprecated WaRadioButton)
 * WaRadio radioButton = new WaRadio();
 * radioButton.setValue("option1");
 * radioButton.setText("Option 1");
 * radioButton.setAppearance("button");
 * radioButton.setAsPill(true);
 *
 * // Radio button with icon
 * WaRadio radioWithIcon = new WaRadio();
 * radioWithIcon.setValue("happy");
 * radioWithIcon.setText("Happy");
 * radioWithIcon.setAppearance("button");
 * radioWithIcon.setStart(new WaIcon("face-smile"));
 * radioWithIcon.setWithStart(true); // For SSR
 * </pre>
 */
@Getter
@NgImportReference(value = "WaRadioDirective", reference = "angular-awesome")
@NgImportModule("WaRadioDirective")
public class WaRadio<J extends WaRadio<J>> extends DivSimple<J> implements SpaceTokenCapable<J>, FocusTokenCapable<J> {
    /**
     * The value of the radio component.
     * This can be null if not set.
     */
    private String value;

    /**
     * Indicates whether the radio component is disabled.
     * This can be null if not set.
     */
    private Boolean disabled;

    /**
     * The size of the radio component.
     * This can be null if not set.
     */
    private Size size;

    /**
     * The form ID associated with the radio component.
     * This can be null if not set.
     */
    private String formId;

    /**
     * The appearance of the radio component.
     * Set to "button" to use as a replacement for WaRadioButton.
     */
    private RadioAppearance appearance;

    /**
     * Whether to display the radio button with rounded pill-shaped edges.
     * Only applicable when appearance="button".
     */
    private Boolean asPill;

    /**
     * Icon or element before the text.
     * Only applicable when appearance="button".
     */
    private IComponentHierarchyBase<?, ?> start;

    /**
     * Icon or element after the text.
     * Only applicable when appearance="button".
     */
    private IComponentHierarchyBase<?, ?> end;

    /**
     * SSR-friendly flag for the start slot.
     * Only applicable when appearance="button".
     */
    private Boolean withStart;

    /**
     * SSR-friendly flag for the end slot.
     * Only applicable when appearance="button".
     */
    private Boolean withEnd;

    /**
     * Custom background color for the radio component.
     * This can be null if not set.
     */
    private String styleBackgroundColor;

    /**
     * Custom background color for the radio component when checked.
     * This can be null if not set.
     */
    private String styleBackgroundColorChecked;

    /**
     * Custom border color for the radio component.
     * This can be null if not set.
     */
    private String styleBorderColor;

    /**
     * Custom border color for the radio component when checked.
     * This can be null if not set.
     */
    private String styleBorderColorChecked;

    /**
     * Custom border style for the radio component.
     * This can be null if not set.
     */
    private String styleBorderStyle;

    /**
     * Custom border width for the radio component.
     * This can be null if not set.
     */
    private String styleBorderWidth;

    /**
     * Custom box shadow for the radio component.
     * This can be null if not set.
     */
    private String styleBoxShadow;

    /**
     * Custom color for the checked icon.
     * This can be null if not set.
     */
    private String styleCheckedIconColor;

    /**
     * Custom scale for the checked icon.
     * This can be null if not set.
     */
    private String styleCheckedIconScale;

    /**
     * Custom size for the toggle.
     * This can be null if not set.
     */
    private String styleToggleSize;

    /**
     * Custom indicator color for the radio button.
     * Only applicable when appearance="button".
     */
    private String styleIndicatorColor;

    /**
     * Custom indicator width for the radio button.
     * Only applicable when appearance="button".
     */
    private String styleIndicatorWidth;

    /**
     * Custom display value for the radio button.
     * Only applicable when appearance="button".
     */
    private String styleDisplay;

    /**
     * Default constructor for the WaRadio class.
     * Initializes the component with a default tag of `wa-radio`.
     */
    @SuppressWarnings("unchecked")
    public J setValue(String value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the disabled property: indicates whether the radio component is disabled. This can be null if not set.
     *
     * @param disabled indicates whether the radio component is disabled. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the size property: the size of the radio component. This can be null if not set.
     *
     * @param size the size of the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the form id property: the form ID associated with the radio component. This can be null if not set.
     *
     * @param formId the form ID associated with the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFormId(String formId) {
        this.formId = formId;
        return (J) this;
    }

    /**
     * Sets the appearance property: the appearance of the radio component. Set to "button" to use as a replacement for WaRadioButton.
     *
     * @param appearance the appearance of the radio component. Set to "button" to use as a replacement for WaRadioButton
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAppearance(RadioAppearance appearance) {
        this.appearance = appearance;
        return (J) this;
    }

    /**
     * Sets the as pill property: whether to display the radio button with rounded pill-shaped edges. Only applicable when appearance="button".
     *
     * @param asPill whether to display the radio button with rounded pill-shaped edges. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAsPill(Boolean asPill) {
        this.asPill = asPill;
        return (J) this;
    }

    /**
     * Sets the start property: icon or element before the text. Only applicable when appearance="button".
     *
     * @param start icon or element before the text. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStart(IComponentHierarchyBase<?, ?> start) {
        this.start = start;
        return (J) this;
    }

    /**
     * Sets the end property: icon or element after the text. Only applicable when appearance="button".
     *
     * @param end icon or element after the text. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setEnd(IComponentHierarchyBase<?, ?> end) {
        this.end = end;
        return (J) this;
    }

    /**
     * Sets the with start property: SSR-friendly flag for the start slot. Only applicable when appearance="button".
     *
     * @param withStart SSR-friendly flag for the start slot. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithStart(Boolean withStart) {
        this.withStart = withStart;
        return (J) this;
    }

    /**
     * Sets the with end property: SSR-friendly flag for the end slot. Only applicable when appearance="button".
     *
     * @param withEnd SSR-friendly flag for the end slot. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithEnd(Boolean withEnd) {
        this.withEnd = withEnd;
        return (J) this;
    }

    /**
     * Sets the style background color property: custom background color for the radio component. This can be null if not set.
     *
     * @param styleBackgroundColor custom background color for the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBackgroundColor(String styleBackgroundColor) {
        this.styleBackgroundColor = styleBackgroundColor;
        return (J) this;
    }

    /**
     * Sets the style background color checked property: custom background color for the radio component when checked. This can be null if not set.
     *
     * @param styleBackgroundColorChecked custom background color for the radio component when checked. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBackgroundColorChecked(String styleBackgroundColorChecked) {
        this.styleBackgroundColorChecked = styleBackgroundColorChecked;
        return (J) this;
    }

    /**
     * Sets the style border color property: custom border color for the radio component. This can be null if not set.
     *
     * @param styleBorderColor custom border color for the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBorderColor(String styleBorderColor) {
        this.styleBorderColor = styleBorderColor;
        return (J) this;
    }

    /**
     * Sets the style border color checked property: custom border color for the radio component when checked. This can be null if not set.
     *
     * @param styleBorderColorChecked custom border color for the radio component when checked. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBorderColorChecked(String styleBorderColorChecked) {
        this.styleBorderColorChecked = styleBorderColorChecked;
        return (J) this;
    }

    /**
     * Sets the style border style property: custom border style for the radio component. This can be null if not set.
     *
     * @param styleBorderStyle custom border style for the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBorderStyle(String styleBorderStyle) {
        this.styleBorderStyle = styleBorderStyle;
        return (J) this;
    }

    /**
     * Sets the style border width property: custom border width for the radio component. This can be null if not set.
     *
     * @param styleBorderWidth custom border width for the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBorderWidth(String styleBorderWidth) {
        this.styleBorderWidth = styleBorderWidth;
        return (J) this;
    }

    /**
     * Sets the style box shadow property: custom box shadow for the radio component. This can be null if not set.
     *
     * @param styleBoxShadow custom box shadow for the radio component. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleBoxShadow(String styleBoxShadow) {
        this.styleBoxShadow = styleBoxShadow;
        return (J) this;
    }

    /**
     * Sets the style checked icon color property: custom color for the checked icon. This can be null if not set.
     *
     * @param styleCheckedIconColor custom color for the checked icon. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleCheckedIconColor(String styleCheckedIconColor) {
        this.styleCheckedIconColor = styleCheckedIconColor;
        return (J) this;
    }

    /**
     * Sets the style checked icon scale property: custom scale for the checked icon. This can be null if not set.
     *
     * @param styleCheckedIconScale custom scale for the checked icon. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleCheckedIconScale(String styleCheckedIconScale) {
        this.styleCheckedIconScale = styleCheckedIconScale;
        return (J) this;
    }

    /**
     * Sets the style toggle size property: custom size for the toggle. This can be null if not set.
     *
     * @param styleToggleSize custom size for the toggle. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleToggleSize(String styleToggleSize) {
        this.styleToggleSize = styleToggleSize;
        return (J) this;
    }

    /**
     * Sets the style indicator color property: custom indicator color for the radio button. Only applicable when appearance="button".
     *
     * @param styleIndicatorColor custom indicator color for the radio button. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleIndicatorColor(String styleIndicatorColor) {
        this.styleIndicatorColor = styleIndicatorColor;
        return (J) this;
    }

    /**
     * Sets the style indicator width property: custom indicator width for the radio button. Only applicable when appearance="button".
     *
     * @param styleIndicatorWidth custom indicator width for the radio button. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleIndicatorWidth(String styleIndicatorWidth) {
        this.styleIndicatorWidth = styleIndicatorWidth;
        return (J) this;
    }

    /**
     * Sets the style display property: custom display value for the radio button. Only applicable when appearance="button".
     *
     * @param styleDisplay custom display value for the radio button. Only applicable when appearance="button"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleDisplay(String styleDisplay) {
        this.styleDisplay = styleDisplay;
        return (J) this;
    }

    public WaRadio() {
        setTag("wa-radio");
    }

    /**
     * Constructor that initializes the radio with a value.
     *
     * @param value The value of the radio
     */
    public WaRadio(String value) {
        this();
        this.value = value;
    }

    /**
     * Constructor that initializes the radio with a value and text.
     *
     * @param value The value of the radio
     * @param text  The text content of the radio
     */
    public WaRadio(String value, String text) {
        this(value);
        setText(text);
    }

    /**
     * Initializes the component.
     * Adds the attributes to the component.
     */
    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(value)) {
                addAttribute("value", value);
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (size != null) {
                addAttribute("size", size.name().toLowerCase());
            }
            if (!Strings.isNullOrEmpty(formId)) {
                addAttribute("form", formId);
            }
            if (appearance != null) {
                addAttribute("appearance", appearance.toString());
            }
            if (asPill != null && asPill) {
                addAttribute("as-pill", "");
            }
            if (start != null) {
                start.asAttributeBase().addAttribute("slot", "start");
                add(start);
            }
            if (end != null) {
                end.asAttributeBase().addAttribute("slot", "end");
                add(end);
            }
            if (withStart != null && withStart) {
                addAttribute("with-start", "");
            }
            if (withEnd != null && withEnd) {
                addAttribute("with-end", "");
            }

            // Add CSS custom properties if specified
            if (!Strings.isNullOrEmpty(styleBackgroundColor)) {
                addStyle("--background-color", styleBackgroundColor);
            }
            if (!Strings.isNullOrEmpty(styleBackgroundColorChecked)) {
                addStyle("--background-color-checked", styleBackgroundColorChecked);
            }
            if (!Strings.isNullOrEmpty(styleBorderColor)) {
                addStyle("--border-color", styleBorderColor);
            }
            if (!Strings.isNullOrEmpty(styleBorderColorChecked)) {
                addStyle("--border-color-checked", styleBorderColorChecked);
            }
            if (!Strings.isNullOrEmpty(styleBorderStyle)) {
                addStyle("--border-style", styleBorderStyle);
            }
            if (!Strings.isNullOrEmpty(styleBorderWidth)) {
                addStyle("--border-width", styleBorderWidth);
            }
            if (!Strings.isNullOrEmpty(styleBoxShadow)) {
                addStyle("--box-shadow", styleBoxShadow);
            }
            if (!Strings.isNullOrEmpty(styleCheckedIconColor)) {
                addStyle("--checked-icon-color", styleCheckedIconColor);
            }
            if (!Strings.isNullOrEmpty(styleCheckedIconScale)) {
                addStyle("--checked-icon-scale", styleCheckedIconScale);
            }
            if (!Strings.isNullOrEmpty(styleToggleSize)) {
                addStyle("--toggle-size", styleToggleSize);
            }
            if (!Strings.isNullOrEmpty(styleIndicatorColor)) {
                addStyle("--indicator-color", styleIndicatorColor);
            }
            if (!Strings.isNullOrEmpty(styleIndicatorWidth)) {
                addStyle("--indicator-width", styleIndicatorWidth);
            }
            if (!Strings.isNullOrEmpty(styleDisplay)) {
                addStyle("--display", styleDisplay);
            }
        }
        super.init();
    }
    /**
     * Backwards-compatible setter that accepts a String appearance value and maps it to the enum.
     * Accepts "button" (case-insensitive). Any other non-empty value clears the appearance (no attribute).
     * @param appearance the appearance string
     * @return this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setAppearance(String appearance) {
        if (Strings.isNullOrEmpty(appearance)) {
            this.appearance = null;
        } else if ("button".equalsIgnoreCase(appearance)) {
            this.appearance = RadioAppearance.Button;
        } else {
            this.appearance = null;
        }
        return (J) this;
    }
}
