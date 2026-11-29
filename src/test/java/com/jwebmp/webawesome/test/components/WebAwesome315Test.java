package com.jwebmp.webawesome.test.components;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.button.WaButtonGroup;
import com.jwebmp.webawesome.components.codehighlighter.WaCodeHighlighter;
import com.jwebmp.webawesome.components.counter.CounterDirection;
import com.jwebmp.webawesome.components.counter.CounterUnit;
import com.jwebmp.webawesome.components.counter.WaCounter;
import com.jwebmp.webawesome.components.dialog.WaDialog;
import com.jwebmp.webawesome.components.drawer.WaDrawer;
import com.jwebmp.webawesome.components.lightbox.WaLightbox;
import com.jwebmp.webawesome.components.lightbox.WaLightboxItem;
import com.jwebmp.webawesome.components.numberticker.CurrencyDisplay;
import com.jwebmp.webawesome.components.numberticker.WaNumberTicker;
import com.jwebmp.webawesome.components.page.WaPage;
import com.jwebmp.webawesome.components.popover.WaPopover;
import com.jwebmp.webawesome.components.textarea.WaTextArea;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class WebAwesome315Test {
    @Test
    void rendersCodeAsAnAngularLiteralAndClearsAfterRendering() {
        var highlighter = new WaCodeHighlighter<>()
                .setLanguage("html")
                .setWrap(true)
                .setCode("<b title=\"quote\">Tom's & {{text}}</b>\r\n\\")
                .setKeywordColor("rebeccapurple")
                .onLoad("ready($event)");
        highlighter.add(new DivSimple<>("Fallback source"));
        String html = highlighter.toString(true);
        assertTrue(html.contains("<wa-code-highlighter"), html);
        assertTrue(html.contains("language=\"html\"") && html.contains(" wrap"), html);
        assertTrue(
                html.contains(
                        "[code]=\"&#39;&lt;b title=&quot;quote&quot;&gt;Tom\\u0027s &amp; \\u007b\\u007btext}}&lt;/b&gt;\\r\\n\\\\&#39;\""),
                html);
        assertTrue(html.contains("--keyword-color:rebeccapurple"), html);
        assertTrue(html.contains("(waLoad)=\"ready($event)\""), html);

        html = highlighter
                .setLanguage(null)
                .setWrap(false)
                .setCode(null)
                .setKeywordColor(null)
                .onLoad(null)
                .toString(true);
        assertFalse(
                html.contains("language")
                        || html.contains(" wrap")
                        || html.contains("[code]")
                        || html.contains("--keyword-color")
                        || html.contains("(waLoad)"),
                html);
        assertTrue(html.contains(">Fallback source</div>"), html);
    }

    @Test
    void rendersCounterDateSlotsAndTickerFormatting() {
        var counter = new WaCounter<>()
                .setInstant(Instant.parse("2027-03-02T12:00:00Z"))
                .setDirection(CounterDirection.Down)
                .setSmallestUnit(CounterUnit.Minutes)
                .addUnitLabel(CounterUnit.Minutes, new DivSimple<>("minutes"))
                .addFinished(new DivSimple<>("Finished"))
                .bindValueFormatter("formatUnit")
                .onFinish("done($event)");
        String html = counter.toString(true);
        assertTrue(html.contains("date=\"2027-03-02T12:00:00Z\""), html);
        assertTrue(html.contains("smallest-unit=\"minutes\""), html);
        assertTrue(html.contains("slot=\"finished\"") && html.contains("slot=\"minutes\""), html);
        assertTrue(html.contains("[valueFormatter]=\"formatUnit\"") && html.contains("(waFinish)"), html);
        assertFalse(counter.setInstant(null).toString(true).contains("date="));

        var ticker = new WaNumberTicker<>()
                .setID("ticker")
                .setEager(true)
                .setStartValue(15)
                .setValue(100)
                .setCurrencyDisplay(CurrencyDisplay.NarrowSymbol)
                .setMaximumFractionDigits(2);
        assertEquals("$any(wa_7469636b6572).restart()", ticker.restart());
        html = ticker.toString(true);
        assertTrue(html.contains("#wa_7469636b6572"), html);
        assertTrue(html.contains("start-value=\"15\"") && html.contains("currency-display=\"narrowSymbol\""), html);
        assertTrue(html.contains("maximum-fraction-digits=\"2\"") && html.contains(" eager"), html);
    }

    @Test
    void rendersGallerySlotsAndPreservesCancelableEventExpressions() {
        var gallery = new WaLightbox<>()
                .setID("gallery")
                .setWithThumbnails(true)
                .addAction(new DivSimple<>("Download"))
                .onShow("$event.preventDefault()")
                .onHide("guard($event, $event.detail.source)")
                .onItemChange("changed($event.detail.index, $event.detail.previousItem)");
        gallery.add(new WaLightboxItem<>()
                .setSrc("/media/large.jpg")
                .setWidth(800)
                .setHeight(600)
                .addPlayIcon(new DivSimple<>("Play")));

        assertTrue(gallery.next().endsWith(".next()"));
        assertTrue(gallery.previous().endsWith(".previous()"));
        assertTrue(gallery.zoomIn().endsWith(".zoomIn()"));
        assertTrue(gallery.zoomOut().endsWith(".zoomOut()"));
        assertTrue(gallery.currentItem().endsWith(".currentItem"));
        String html = gallery.toString(true);
        assertTrue(html.contains(" with-thumbnails") && html.contains("slot=\"actions\""), html);
        assertTrue(html.contains("<wa-lightbox-item") && html.contains("slot=\"play-icon\""), html);
        assertTrue(html.contains("(waShow)=\"$event.preventDefault()\""), html);
        assertTrue(html.contains("(waHide)=\"guard($event, $event.detail.source)\""), html);
        assertTrue(html.contains("(waItemChange)=\"changed($event.detail.index, $event.detail.previousItem)\""), html);
    }

    @Test
    void supportsExistingWrappersAndClearsTheirOverrides() {
        var popover = new WaPopover<>()
                .setForElement("trigger")
                .bindAnchor("virtualAnchor")
                .show();
        assertTrue(popover.showExpression().endsWith(".show()"));
        assertTrue(popover.hideExpression().endsWith(".hide()"));
        assertTrue(popover.repositionExpression().contains(".popup?.reposition()"));
        String html = popover.toString(true);
        assertTrue(html.contains("for=\"trigger\"") && html.contains("[anchor]=\"virtualAnchor\""), html);
        assertFalse(popover.hide()
                .setForElement((String) null)
                .bindAnchor(null)
                .toString(true)
                .contains(" open"));

        var textarea = new WaTextArea<>();
        assertTrue(textarea.scrollPosition().endsWith(".scrollPosition()"));
        assertTrue(textarea.scrollPosition("{ top: 20, left: 10 }").endsWith(".scrollPosition({ top: 20, left: 10 })"));
        var page = new WaPage<>().setDisableSticky("banner header").bindDisableSticky("sections");
        assertTrue(page.toString(true).contains("[disableSticky]=\"sections\""));
        html = page.setDisableSticky(null).bindDisableSticky(null).toString(true);
        assertFalse(html.contains("disable-sticky") || html.contains("disableSticky"), html);

        var dialog = new WaDialog<>("Dialog").setBackdropColor("red");
        assertTrue(dialog.toString(true).contains("--backdrop-color:red"));
        assertFalse(dialog.setBackdropColor(null).toString(true).contains("--backdrop-color"));
        assertTrue(new WaDrawer<>().bindBackdropColor("color").toString(true).contains("[backdropColor]=\"color\""));
        var group = new WaButtonGroup<>().setLabel("Actions").setSize(Size.S);
        assertTrue(group.toString(true).contains("size=\"s\""));
        assertFalse(group.setLabel(null).toString(true).contains("label="));
        assertEquals("small", Size.Small.toString());
    }
}
