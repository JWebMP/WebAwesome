package com.jwebmp.webawesome.test.text;

import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.components.formatbytes.WaFormatBytes;
import com.jwebmp.webawesome.components.formatdate.WaFormatDate;
import com.jwebmp.webawesome.components.markdown.WaMarkdown;
import com.jwebmp.webawesome.components.text.FormatBytes;
import com.jwebmp.webawesome.components.text.FormatDate;
import com.jwebmp.webawesome.components.text.FormatTypes;
import com.jwebmp.webawesome.components.text.WaMonthFormat;
import com.jwebmp.webawesome.components.text.WaTimezoneNameFormat;
import com.jwebmp.webawesome.components.text.WaTwoDigitFormat;
import com.jwebmp.webawesome.components.text.WaWeekdayFormat;
import com.jwebmp.webawesome.components.numberinput.WaNumberInput;
import com.jwebmp.webawesome.components.observer.WaIntersectionObserver;
import com.jwebmp.webawesome.components.observer.WaMutationObserver;
import com.jwebmp.webawesome.components.observer.WaResizeObserver;
import com.jwebmp.webawesome.components.variant.WaVariantContainer;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Rendering tests for the Web Awesome number input, format, observer, markdown and variant wrappers.
 */
class WaUtilityComponentsTest {
    @Test
    void numberInputRendersConfiguredAttributes() {
        String html = new WaNumberInput<>("Quantity", 1, 10, 1)
                .setValue(5)
                .setHint("pick one")
                .setNoSpinButtons(true)
                .setRequired(true)
                .toString(true);

        assertTrue(html.startsWith("<wa-number-input"), html);
        assertTrue(html.contains("label=\"Quantity\""), html);
        assertTrue(html.contains("min=\"1\"") && html.contains("max=\"10\"") && html.contains("step=\"1\""), html);
        assertTrue(html.contains("value=\"5\""), html);
        assertTrue(html.contains("hint=\"pick one\""), html);
        assertTrue(html.contains("without-steppers"), html);
        assertTrue(html.contains("required"), html);
    }

    @Test
    void numberInputOmitsUnsetAndFalseAttributes() {
        String html = new WaNumberInput<>().setDisabled(false).setReadonly(false).toString(true);
        assertTrue(html.startsWith("<wa-number-input"), html);
        assertFalse(html.contains("disabled"), html);
        assertFalse(html.contains("readonly"), html);
        assertFalse(html.contains("min="), html);
        assertFalse(html.contains("label="), html);
    }

    @Test
    void numberInputBindsEventsAndProjectsSlots() {
        var start = new WaFormatBytes<>(1);
        String html = new WaNumberInput<>()
                .setChangeEvent("onChange($event)")
                .setStart(start)
                .toString(true);
        assertTrue(html.contains("(wa-change)=\"onChange($event)\""), html);
        assertTrue(html.contains("slot=\"start\""), html);
    }

    @Test
    void formatBytesRendersValueUnitAndDisplay() {
        String html = new WaFormatBytes<>(1024).setUnit("byte").setDisplay("long").setLang("en").toString(true);
        assertTrue(html.startsWith("<wa-format-bytes"), html);
        assertTrue(html.contains("value=\"1024\""), html);
        assertTrue(html.contains("unit=\"byte\""), html);
        assertTrue(html.contains("display=\"long\""), html);
        assertTrue(html.contains("lang=\"en\""), html);
    }

    @Test
    void formatBytesWithoutValueRendersNoValueAttribute() {
        String html = new WaFormatBytes<>().toString(true);
        assertTrue(html.startsWith("<wa-format-bytes"), html);
        assertFalse(html.contains("value="), html);
    }

    @Test
    void formatDateRendersIsoInstantForJavaDates() {
        Date date = new Date(0L);
        String html = new WaFormatDate<>(date).setYear("numeric").setMonth("long").setTimeZone("UTC").toString(true);
        assertTrue(html.startsWith("<wa-format-date"), html);
        assertTrue(html.contains("date=\"1970-01-01T00:00:00Z\""), html);
        assertTrue(html.contains("year=\"numeric\""), html);
        assertTrue(html.contains("month=\"long\""), html);
        assertTrue(html.contains("time-zone=\"UTC\""), html);
    }

    @Test
    void formatDateAcceptsAnIsoStringAndOmitsUnsetParts() {
        String html = new WaFormatDate<>("2024-02-29T10:00:00Z").toString(true);
        assertTrue(html.contains("date=\"2024-02-29T10:00:00Z\""), html);
        assertFalse(html.contains("weekday="), html);
        assertFalse(html.contains("hour-format="), html);
    }

    @Test
    void intersectionObserverRendersItsAttributes() {
        String html = new WaIntersectionObserver<>().setRoot("#scroller").setIntersectClass("visible")
                .setOnce(true).toString(true);
        assertTrue(html.startsWith("<wa-intersection-observer"), html);
        assertTrue(html.contains("root=\"#scroller\""), html);
        assertTrue(html.contains("intersect-class=\"visible\""), html);
        assertTrue(html.contains("once"), html);
        assertFalse(new WaIntersectionObserver<>().setOnce(false).toString(true).contains("once"));
    }

    @Test
    void mutationObserverRendersFlagsAndEventBinding() {
        String html = new WaMutationObserver<>().setAttr("class,id").setChildList(true).setCharData(true)
                .setAttrOldValue(true).setCharDataOldValue(true).setDisabled(true)
                .setMutationEvent("seen($event)").toString(true);
        assertTrue(html.startsWith("<wa-mutation-observer"), html);
        assertTrue(html.contains("attr=\"class,id\""), html);
        assertTrue(html.contains("child-list"), html);
        assertTrue(html.contains("char-data"), html);
        assertTrue(html.contains("attr-old-value"), html);
        assertTrue(html.contains("char-data-old-value"), html);
        assertTrue(html.contains("disabled"), html);
        assertTrue(html.contains("(wa-mutation)=\"seen($event)\""), html);
    }

    @Test
    void resizeObserverDisabledFlagIsOptional() {
        assertFalse(new WaResizeObserver<>().toString(true).contains("disabled"));
        String html = new WaResizeObserver<>().setDisabled(true).toString(true);
        assertTrue(html.startsWith("<wa-resize-observer"), html);
        assertTrue(html.contains("disabled"), html);
    }

    @Test
    void markdownRendersTabSizeOnlyWhenSet() {
        String html = new WaMarkdown<>().setTabSize(4).toString(true);
        assertTrue(html.startsWith("<wa-markdown"), html);
        assertTrue(html.contains("tab-size=\"4\""), html);
        assertFalse(new WaMarkdown<>().toString(true).contains("tab-size"));
    }

    @Test
    void variantContainerUsesTheWaVariantDirectiveNotAnUnknownElement() {
        String html = new WaVariantContainer<>(Variant.Danger).toString(true);
        assertTrue(html.startsWith("<div"), html);
        assertTrue(html.contains("waVariant=\"danger\""), html);
        assertFalse(html.contains("<wa-variant"), "wa-variant is not a Web Awesome element: " + html);
    }

    @Test
    void variantContainerInheritAndUnsetRenderNoVariant() {
        assertFalse(new WaVariantContainer<>(Variant.Inherit).toString(true).contains("waVariant"));
        assertFalse(new WaVariantContainer<>().toString(true).contains("waVariant"));
    }

    @Test
    void legacyFormatDateUsesTheAttributeNamesOfWaFormatDate() {
        String html = new FormatDate<>()
                .setWeekdayFormat(WaWeekdayFormat.Long)
                .setEraFormat(WaWeekdayFormat.Short)
                .setYear(WaTwoDigitFormat.TwoDigit)
                .setMonth(WaMonthFormat.Long)
                .setTimezoneNameFormat(WaTimezoneNameFormat.Short)
                .setTimezone("UTC")
                .toString(true);
        assertTrue(html.startsWith("<wa-format-date"), html);
        assertTrue(html.contains("weekday=\"long\""), html);
        assertTrue(html.contains("era=\"short\""), html);
        assertTrue(html.contains("year=\"2-digit\""), html);
        assertTrue(html.contains("month=\"long\""), html);
        assertTrue(html.contains("time-zone-name=\"short\""), html);
        assertTrue(html.contains("time-zone=\"UTC\""), html);
        assertFalse(html.contains("weekday-format") || html.contains("era-format") || html.contains("timezone-name"),
                html);
    }

    @Test
    void legacyFormatBytesRendersUnitAndOmitsUnsetValue() {
        String html = new FormatBytes<>().setValue(2048).setUnit(FormatTypes.bit).toString(true);
        assertTrue(html.contains("value=\"2048\"") && html.contains("unit=\"bit\""), html);
        assertFalse(new FormatBytes<>().toString(true).contains("value="));
    }
}
