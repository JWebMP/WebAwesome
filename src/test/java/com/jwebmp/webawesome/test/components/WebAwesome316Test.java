package com.jwebmp.webawesome.test.components;

import com.jwebmp.webawesome.components.ambiance.WaAmbiance;
import com.jwebmp.webawesome.components.timeline.*;
import com.jwebmp.webawesome.components.include.WaInclude;
import com.jwebmp.webawesome.components.qrcode.WaQRCode;
import com.jwebmp.webawesome.components.lightbox.WaLightbox;
import com.jwebmp.core.base.html.DivSimple;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WebAwesome316Test {
    @Test void paletteAndMarkers() {
        var palette = new WaAmbiance<>().setRecolor(WaAmbiance.Recolor.Brand)
                .addSource(new DivSimple<>().setTag("img")).onLoad("ready()");
        assertTrue(palette.palette().endsWith(".palette"));
        assertTrue(palette.toString(true).contains("data-ambiance-source"));
        var timeline = new WaTimeline<>().setOrientation(WaTimeline.Orientation.Auto)
                .setMarkerPlacement(WaTimeline.MarkerPlacement.Alternate).setConnectorGap("0px")
                .addItem(new WaTimelineItem<>().addOpposite(new DivSimple<>("Today")));
        var html = timeline.toString(true);
        for (var token : new String[]{"wa-timeline-item", "[markerPlacement]", "alternate", "opposite", "--connector-gap"})
            assertTrue(html.contains(token), html);
    }

    @Test void nullableBindings() {
        var qr = new WaQRCode<>().setImage("/logo.png").setImageCoverage(0.25).setImage(null);
        var html = qr.toString(true);
        assertFalse(html.contains("logo.png"), html);
        assertTrue(html.contains("[imageCoverage]=\"0.25\""), html);
        var include = new WaInclude<>("/page#section").setWithoutFragment(true).toString(true);
        assertTrue(include.contains("[withoutFragment]"), include);
        assertFalse(include.contains("allow-scripts"));
        var gallery = new WaLightbox<>().bindTwoWayOpen("visible").bindTwoWayIndex("index").toString(true);
        assertTrue(gallery.contains("[(open)]") && gallery.contains("[(index)]"), gallery);
    }

    @Test void tokenAndPercentageRendering() {
        assertEquals("var(--wa-color-blue-05)", com.jwebmp.webawesome.tokens.WaColorToken.paletteTintVar("blue", 5));
        assertEquals("var(--wa-color-brand-05)", com.jwebmp.webawesome.tokens.WaColorToken.variantTintVar("brand", 5));
        var bar = new com.jwebmp.webawesome.components.progressbar.WaProgressBar<>().setMax(200).setValue(50);
        assertTrue(bar.toString(true).contains("value=\"25.0\""));
    }

    @Test void permissionReplacementAndCoverage() {
        var include = new WaInclude<>("/trusted").setAllowScripts(true).bindAllowScripts("permission");
        var html = include.toString(true);
        assertFalse(html.contains("allow-scripts"), html);
        assertTrue(html.contains("[allowScripts]=\"permission\""), html);
        assertThrows(IllegalArgumentException.class, () -> new WaQRCode<>().setImageCoverage(Double.NaN));
    }
}
