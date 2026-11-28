package com.jwebmp.webawesome.components.counter;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;
import java.time.Instant;

/** Counts down from a duration or to an ISO 8601 date, or counts up from a date. */
@NgImportReference(value = "WaCounterDirective", reference = "angular-awesome")
@NgImportModule("WaCounterDirective")
public class WaCounter<J extends WaCounter<J>> extends WaElement<J>
{
    public WaCounter()
    {
        super("wa-counter");
    }

    public J setDate(String value)
    {
        return attribute("date", value);
    }

    public J setDuration(Number value)
    {
        return attribute("duration", value);
    }

    public J setDirection(CounterDirection value)
    {
        return attribute("direction", value);
    }

    public J setLabel(String value)
    {
        return attribute("label", value);
    }

    public J setLargestUnit(CounterUnit value)
    {
        return attribute("largest-unit", value);
    }

    public J setSmallestUnit(CounterUnit value)
    {
        return attribute("smallest-unit", value);
    }

    public J setFormat(CounterFormat value)
    {
        return attribute("format", value);
    }

    public J setWithoutLabels(Boolean value)
    {
        return booleanAttribute("without-labels", value);
    }

    public J setDelimiter(String value)
    {
        return attribute("delimiter", value);
    }

    public J setPaused(Boolean value)
    {
        return booleanAttribute("paused", value);
    }

    public J addFinished(IComponentHierarchyBase<?, ?> content)
    {
        return addSlot("finished", content);
    }

    public J onFinish(String expression)
    {
        return event("waFinish", expression);
    }

    public J bindDate(String expression)
    {
        return bindInput("date", expression);
    }

    public J bindDuration(String expression)
    {
        return bindInput("duration", expression);
    }

    public J bindValueFormatter(String expression)
    {
        return bindInput("valueFormatter", expression);
    }

    /** Sets the target date as an ISO 8601 instant. */
    public J setInstant(Instant date)
    {
        return setDate(date == null ? null : date.toString());
    }

    public J addUnitLabel(CounterUnit unit, IComponentHierarchyBase<?, ?> content)
    {
        return addSlot(unit.toString(), content);
    }
}
