package com.jwebmp.webawesome.components.numberticker;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Animates and formats a locale-aware number. */
@NgImportReference(value = "WaNumberTickerDirective", reference = "angular-awesome")
@NgImportModule("WaNumberTickerDirective")
public class WaNumberTicker<J extends WaNumberTicker<J>> extends WaElement<J>
{
    public WaNumberTicker()
    {
        super("wa-number-ticker");
    }

    public J setValue(Number value)
    {
        return attribute("value", value);
    }

    public J setStartValue(Number value)
    {
        return attribute("start-value", value);
    }

    public J setDuration(Number value)
    {
        return attribute("duration", value);
    }

    public J setDelay(Number value)
    {
        return attribute("delay", value);
    }

    public J setEasing(String value)
    {
        return attribute("easing", value);
    }

    public J setEager(Boolean value)
    {
        return booleanAttribute("eager", value);
    }

    public J setType(NumberTickerType value)
    {
        return attribute("type", value);
    }

    public J setWithoutGrouping(Boolean value)
    {
        return booleanAttribute("without-grouping", value);
    }

    public J setCurrency(String value)
    {
        return attribute("currency", value);
    }

    public J setCurrencyDisplay(CurrencyDisplay value)
    {
        return attribute("currency-display", value);
    }

    public J setMinimumIntegerDigits(Integer value)
    {
        return attribute("minimum-integer-digits", value);
    }

    public J setMinimumFractionDigits(Integer value)
    {
        return attribute("minimum-fraction-digits", value);
    }

    public J setMaximumFractionDigits(Integer value)
    {
        return attribute("maximum-fraction-digits", value);
    }

    public J setMinimumSignificantDigits(Integer value)
    {
        return attribute("minimum-significant-digits", value);
    }

    public J setMaximumSignificantDigits(Integer value)
    {
        return attribute("maximum-significant-digits", value);
    }

    public J setLang(String value)
    {
        return attribute("lang", value);
    }

    public J onFinish(String expression)
    {
        return event("waFinish", expression);
    }

    public J bindValue(String expression)
    {
        return bindInput("value", expression);
    }

    public J bindStartValue(String expression)
    {
        return bindInput("startValue", expression);
    }

    public J bindValueFormatter(String expression)
    {
        return bindInput("valueFormatter", expression);
    }

    /** Returns an Angular expression that starts the ticker again from its start value. */
    public String restart()
    {
        return WaTemplate.call(this, "restart");
    }
}
