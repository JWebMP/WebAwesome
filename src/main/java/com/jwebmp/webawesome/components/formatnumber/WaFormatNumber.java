package com.jwebmp.webawesome.components.formatnumber;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;
/**
 * The WaFormatNumber component formats a number according to various formatting options.
 * It supports different types (decimal, currency, percent), currency options, and localization.
 */
@Getter
@NgImportReference(value = "WaFormatNumberDirective", reference = "angular-awesome")
@NgImportModule("WaFormatNumberDirective")
public class WaFormatNumber<J extends WaFormatNumber<J>> extends DivSimple<J> {
    /**
     * The number to format.
     */
    private Number value;

    /**
     * The number formatting style. Valid values: 'currency', 'decimal', 'percent'.
     * Default is 'decimal'.
     */
    private String type;

    /**
     * ISO 4217 code (e.g. USD, EUR). Only used when type="currency".
     */
    private String currency;

    /**
     * How currency should be displayed. Valid values: 'symbol', 'narrowSymbol', 'code', 'name'.
     */
    private String currencyDisplay;

    /**
     * Locale string (e.g. en, de, ru).
     */
    private String lang;

    /**
     * Disables thousands separators.
     */
    private Boolean noGrouping;

    /**
     * Minimum integer digits (1-21).
     */
    private Integer minimumIntegerDigits;

    /**
     * Minimum fraction digits (0-100).
     */
    private Integer minimumFractionDigits;

    /**
     * Maximum fraction digits (0-100).
     */
    private Integer maximumFractionDigits;

    /**
     * Minimum significant digits (1-21).
     */
    private Integer minimumSignificantDigits;

    /**
     * Maximum significant digits (1-21).
     */
    private Integer maximumSignificantDigits;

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
     * Sets the value property: the number to format.
     *
     * @param value the number to format
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setValue(Number value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the type property: the number formatting style. Valid values: 'currency', 'decimal', 'percent'. Default is 'decimal'.
     *
     * @param type the number formatting style. Valid values: 'currency', 'decimal', 'percent'. Default is 'decimal'
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setType(String type) {
        this.type = type;
        return (J) this;
    }

    /**
     * Sets the currency property: ISO 4217 code (e.g. USD, EUR). Only used when type="currency".
     *
     * @param currency ISO 4217 code (e.g. USD, EUR). Only used when type="currency"
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setCurrency(String currency) {
        this.currency = currency;
        return (J) this;
    }

    /**
     * Sets the currency display property: how currency should be displayed. Valid values: 'symbol', 'narrowSymbol', 'code', 'name'.
     *
     * @param currencyDisplay how currency should be displayed. Valid values: 'symbol', 'narrowSymbol', 'code', 'name'
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setCurrencyDisplay(String currencyDisplay) {
        this.currencyDisplay = currencyDisplay;
        return (J) this;
    }

    /**
     * Sets the lang property: locale string (e.g. en, de, ru).
     *
     * @param lang locale string (e.g. en, de, ru)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLang(String lang) {
        this.lang = lang;
        return (J) this;
    }

    /**
     * Sets the no grouping property: disables thousands separators.
     *
     * @param noGrouping disables thousands separators
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setNoGrouping(Boolean noGrouping) {
        this.noGrouping = noGrouping;
        return (J) this;
    }

    /**
     * Sets the minimum integer digits property: minimum integer digits (1-21).
     *
     * @param minimumIntegerDigits minimum integer digits (1-21)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMinimumIntegerDigits(Integer minimumIntegerDigits) {
        this.minimumIntegerDigits = minimumIntegerDigits;
        return (J) this;
    }

    /**
     * Sets the minimum fraction digits property: minimum fraction digits (0-100).
     *
     * @param minimumFractionDigits minimum fraction digits (0-100)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMinimumFractionDigits(Integer minimumFractionDigits) {
        this.minimumFractionDigits = minimumFractionDigits;
        return (J) this;
    }

    /**
     * Sets the maximum fraction digits property: maximum fraction digits (0-100).
     *
     * @param maximumFractionDigits maximum fraction digits (0-100)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMaximumFractionDigits(Integer maximumFractionDigits) {
        this.maximumFractionDigits = maximumFractionDigits;
        return (J) this;
    }

    /**
     * Sets the minimum significant digits property: minimum significant digits (1-21).
     *
     * @param minimumSignificantDigits minimum significant digits (1-21)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMinimumSignificantDigits(Integer minimumSignificantDigits) {
        this.minimumSignificantDigits = minimumSignificantDigits;
        return (J) this;
    }

    /**
     * Sets the maximum significant digits property: maximum significant digits (1-21).
     *
     * @param maximumSignificantDigits maximum significant digits (1-21)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMaximumSignificantDigits(Integer maximumSignificantDigits) {
        this.maximumSignificantDigits = maximumSignificantDigits;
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

    public WaFormatNumber() {
        setTag("wa-format-number");
    }

    /**
     * Creates a new WaFormatNumber component with the specified value.
     *
     * @param value The number to format
     */
    public WaFormatNumber(Number value) {
        this();
        this.value = value;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (value != null) {
                addAttribute("value", value.toString());
            }
            if (!Strings.isNullOrEmpty(type)) {
                addAttribute("type", type);
            }
            if (!Strings.isNullOrEmpty(currency)) {
                addAttribute("currency", currency);
            }
            if (!Strings.isNullOrEmpty(currencyDisplay)) {
                addAttribute("currency-display", currencyDisplay);
            }
            if (!Strings.isNullOrEmpty(lang)) {
                addAttribute("lang", lang);
            }
            if (noGrouping != null && noGrouping) {
                addAttribute("without-grouping", "");
            }
            if (minimumIntegerDigits != null) {
                addAttribute("minimum-integer-digits", minimumIntegerDigits.toString());
            }
            if (minimumFractionDigits != null) {
                addAttribute("minimum-fraction-digits", minimumFractionDigits.toString());
            }
            if (maximumFractionDigits != null) {
                addAttribute("maximum-fraction-digits", maximumFractionDigits.toString());
            }
            if (minimumSignificantDigits != null) {
                addAttribute("minimum-significant-digits", minimumSignificantDigits.toString());
            }
            if (maximumSignificantDigits != null) {
                addAttribute("maximum-significant-digits", maximumSignificantDigits.toString());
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
