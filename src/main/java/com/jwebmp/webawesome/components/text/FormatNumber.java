package com.jwebmp.webawesome.components.text;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Getter;
/**
 * A component for formatting and displaying numeric values in a web application.
 * The component supports various options for grouping, currency, language, and digit constraints.
 * <p>
 * Example usage:
 * <pre>{@code
 * FormatNumber formatNumber = new FormatNumber<>();
 * formatNumber.setValue(1234.567);
 * formatNumber.setType(FormatNumber.NumberType.DECIMAL);
 * formatNumber.setMinFractionDigits(2);
 * formatNumber.setMaxFractionDigits(4);
 * }</pre>
 * </p>
 */
@Getter
@NgImportReference(value = "WaFormatNumberDirective", reference = "angular-awesome")
@NgImportModule("WaFormatNumberDirective")
public class FormatNumber<J extends FormatNumber<J>> extends DivSimple<J> {
    /**
     * Enum for number formatting types.
     */
    public enum NumberType {
        DECIMAL,
        CURRENCY,
        PERCENT;

        @Override
        public String toString() {
            return name().toLowerCase();
        }
    }

    /**
     * Enum for currency display options.
     */
    public enum CurrencyDisplay {
        SYMBOL,
        NARROW_SYMBOL,
        CODE,
        NAME;

        @Override
        public String toString() {
            return name().toLowerCase().replace('_', '-');
        }
    }

    /**
     * The numeric value to be formatted.
     * Example: {@code 12345.67}
     */
    private Number value;

    /**
     * The type of formatting to apply, such as DECIMAL, PERCENT, etc.
     */
    private NumberType type;

    /**
     * If true, disables grouping separators (e.g., thousands separators).
     * Default: false.
     */
    private Boolean noGrouping;

    /**
     * The currency to format the number with (e.g., USD, EUR).
     * Used only when the {@code type} field is set to CURRENCY.
     */
    private String currency;

    /**
     * Specifies how to display the currency (e.g., symbol, code, or name).
     * Example: {@code CurrencyDisplay.SYMBOL}
     */
    private CurrencyDisplay currencyDisplay;

    /**
     * The language to format the number in, specified as a language code (e.g., en-US, fr-FR).
     * Example: {@code "en-US"}
     */
    private String language;

    /**
     * The minimum number of fraction digits to display (0-20).
     * Useful for ensuring consistent decimal precision.
     * Example: {@code 2}
     */
    @Min(0)
    @Max(20)
    private Integer minFractionDigits;

    /**
     * The maximum number of fraction digits to display (0-20).
     * Example: {@code 4}
     */
    @Min(0)
    @Max(20)
    private Integer maxFractionDigits;

    /**
     * The minimum number of integer digits to display (1-21).
     * Example: {@code 1}.
     */
    @Min(1)
    @Max(21)
    private Integer minIntegerDigits;

    /**
     * The maximum number of integer digits to display (1-21).
     * Example: {@code 6}.
     */
    @Min(1)
    @Max(21)
    private Integer maxIntegerDigits;

    /**
     * Text color of the formatted number.
     */
    private String color;

    /**
     * Font size of the formatted number.
     */
    private String fontSize;

    /**
     * Font weight of the formatted number.
     */
    private String fontWeight;

    /**
     * Display property of the formatted number.
     */
    private String display;

    /**
     * Text alignment of the formatted number.
     */
    private String textAlign;

    /**
     * Padding around the formatted number.
     */
    private String padding;

    /**
     * Constructs a new {@link FormatNumber} instance and sets the HTML tag to "wa-format-number".
     */
    @SuppressWarnings("unchecked")
    public J setValue(Number value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the type property: the type of formatting to apply, such as DECIMAL, PERCENT, etc.
     *
     * @param type the type of formatting to apply, such as DECIMAL, PERCENT, etc
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setType(NumberType type) {
        this.type = type;
        return (J) this;
    }

    /**
     * Sets the no grouping property: if true, disables grouping separators (e.g., thousands separators). Default: false.
     *
     * @param noGrouping if true, disables grouping separators (e.g., thousands separators). Default: false
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setNoGrouping(Boolean noGrouping) {
        this.noGrouping = noGrouping;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCurrency(String currency) {
        this.currency = currency;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setCurrencyDisplay(CurrencyDisplay currencyDisplay) {
        this.currencyDisplay = currencyDisplay;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setLanguage(String language) {
        this.language = language;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setMinFractionDigits(Integer minFractionDigits) {
        this.minFractionDigits = minFractionDigits;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setMaxFractionDigits(Integer maxFractionDigits) {
        this.maxFractionDigits = maxFractionDigits;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setMinIntegerDigits(Integer minIntegerDigits) {
        this.minIntegerDigits = minIntegerDigits;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setMaxIntegerDigits(Integer maxIntegerDigits) {
        this.maxIntegerDigits = maxIntegerDigits;
        return (J) this;
    }

    /**
     * Sets the color property: text color of the formatted number.
     *
     * @param color text color of the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setColor(String color) {
        this.color = color;
        return (J) this;
    }

    /**
     * Sets the font size property: font size of the formatted number.
     *
     * @param fontSize font size of the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFontSize(String fontSize) {
        this.fontSize = fontSize;
        return (J) this;
    }

    /**
     * Sets the font weight property: font weight of the formatted number.
     *
     * @param fontWeight font weight of the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFontWeight(String fontWeight) {
        this.fontWeight = fontWeight;
        return (J) this;
    }

    /**
     * Sets the display property: display property of the formatted number.
     *
     * @param display display property of the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisplay(String display) {
        this.display = display;
        return (J) this;
    }

    /**
     * Sets the text align property: text alignment of the formatted number.
     *
     * @param textAlign text alignment of the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTextAlign(String textAlign) {
        this.textAlign = textAlign;
        return (J) this;
    }

    /**
     * Sets the padding property: padding around the formatted number.
     *
     * @param padding padding around the formatted number
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPadding(String padding) {
        this.padding = padding;
        return (J) this;
    }

    public FormatNumber() {
        setTag("wa-format-number");
    }

    /**
     * Creates a new FormatNumber component with the specified value.
     *
     * @param value The number to format
     */
    public FormatNumber(Number value) {
        this();
        this.value = value;
    }

    /**
     * Initializes the format number component and sets attributes
     * based on the provided configuration properties.
     * This method is called during component rendering.
     */
    @Override
    protected void init() {
        if (!isInitialized()) {
            if (value != null) {
                addAttribute("value", value.toString());
            }
            if (type != null) {
                addAttribute("type", type.toString());
            }
            if (noGrouping != null && noGrouping) {
                addAttribute("without-grouping", "");
            }
            if (!Strings.isNullOrEmpty(currency)) {
                addAttribute("currency", currency);
            }
            if (currencyDisplay != null) {
                addAttribute("currency-display", currencyDisplay.toString());
            }
            if (!Strings.isNullOrEmpty(language)) {
                addAttribute("lang", language);
            }
            if (minFractionDigits != null) {
                addAttribute("minimum-fraction-digits", minFractionDigits.toString());
            }
            if (maxFractionDigits != null) {
                addAttribute("maximum-fraction-digits", maxFractionDigits.toString());
            }
            if (minIntegerDigits != null) {
                addAttribute("minimum-integer-digits", minIntegerDigits.toString());
            }
            if (maxIntegerDigits != null) {
                addAttribute("maximum-integer-digits", maxIntegerDigits.toString());
            }

            // Apply styling
            if (!Strings.isNullOrEmpty(color)) {
                addStyle("color", color);
            }
            if (!Strings.isNullOrEmpty(fontSize)) {
                addStyle("font-size", fontSize);
            }
            if (!Strings.isNullOrEmpty(fontWeight)) {
                addStyle("font-weight", fontWeight);
            }
            if (!Strings.isNullOrEmpty(display)) {
                addStyle("display", display);
            }
            if (!Strings.isNullOrEmpty(textAlign)) {
                addStyle("text-align", textAlign);
            }
            if (!Strings.isNullOrEmpty(padding)) {
                addStyle("padding", padding);
            }
        }
        super.init();
    }
}
