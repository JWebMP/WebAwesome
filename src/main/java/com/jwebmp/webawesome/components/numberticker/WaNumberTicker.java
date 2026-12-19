package com.jwebmp.webawesome.components.numberticker;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Animates and formats a locale-aware number. */
@NgImportReference(value = "WaNumberTickerDirective", reference = "angular-awesome")
@NgImportModule("WaNumberTickerDirective")
public class WaNumberTicker<J extends WaNumberTicker<J>> extends WaElement<J> {
    public WaNumberTicker() {
        super("wa-number-ticker");
    }

    public J setValue(Number value) {
        return attribute("value", value);
    }

    public J setStartValue(Number value) {
        return reflectedInput("start-value", "startValue", value);
    }

    public J setDuration(Number value) {
        return attribute("duration", value);
    }

    public J setDelay(Number value) {
        return attribute("delay", value);
    }

    public J setEasing(String value) {
        return attribute("easing", value);
    }

    public J setEager(Boolean value) {
        return booleanAttribute("eager", value);
    }

    public J setType(NumberTickerType value) {
        return attribute("type", value);
    }

    public J setWithoutGrouping(Boolean value) {
        return reflectedInput("without-grouping", "withoutGrouping", value);
    }

    public J setCurrency(String value) {
        return attribute("currency", value);
    }

    public J setCurrencyDisplay(CurrencyDisplay value) {
        return reflectedInput("currency-display", "currencyDisplay", value);
    }

    public J setMinimumIntegerDigits(Integer value) {
        return reflectedInput("minimum-integer-digits", "minimumIntegerDigits", value);
    }

    public J setMinimumFractionDigits(Integer value) {
        return reflectedInput("minimum-fraction-digits", "minimumFractionDigits", value);
    }

    public J setMaximumFractionDigits(Integer value) {
        return reflectedInput("maximum-fraction-digits", "maximumFractionDigits", value);
    }

    public J setMinimumSignificantDigits(Integer value) {
        return reflectedInput("minimum-significant-digits", "minimumSignificantDigits", value);
    }

    public J setMaximumSignificantDigits(Integer value) {
        return reflectedInput("maximum-significant-digits", "maximumSignificantDigits", value);
    }

    public J setLang(String value) {
        return attribute("lang", value);
    }

    public J onFinish(String expression) {
        return event("waFinish", expression);
    }

    public J bindValue(String expression) {
        return bindInput("value", expression);
    }

    public J bindStartValue(String expression) {
        return bindInput("startValue", expression);
    }

    public J bindValueFormatter(String expression) {
        return bindInput("valueFormatter", expression);
    }

    /** Returns an Angular expression that starts the ticker again from its start value. */
    public String restart() {
        return WaTemplate.call(this, "restart");
    }
}
