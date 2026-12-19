package com.jwebmp.webawesome.components.timeline;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Web Awesome 3.16 experimental {@code wa-timeline}. */
@NgImportReference(value = "WaTimelineDirective", reference = "angular-awesome")
@NgImportModule("WaTimelineDirective")
public class WaTimeline<J extends WaTimeline<J>> extends WaElement<J> {
    public WaTimeline() {
        super("wa-timeline");
    }

    public enum Orientation { Horizontal, Vertical, Auto }
    public enum MarkerPlacement { Start, End, Alternate }
    public enum MarkerAlignment { Start, Center }

    public J setLabel(String value) { return attribute("label", value); }
    public J setOrientation(Orientation value) {
        return attribute("orientation", value == null ? null : value.name().toLowerCase(java.util.Locale.ROOT));
    }

    public J setMarkerPlacement(MarkerPlacement value) {
        return marker("marker-placement", "markerPlacement", value);
    }

    public J setMarkerAlignment(MarkerAlignment value) {
        return marker("marker-alignment", "markerAlignment", value);
    }

    private J marker(String attr, String input, Enum<?> value) {
        String token = value == null ? null : value.name().toLowerCase(java.util.Locale.ROOT);
        attribute(attr, token);
        return bindInput(input, token == null ? null : WaTemplate.literal(token));
    }

    public J addItem(WaTimelineItem<?> item) { return add(item); }

    public J setGap(String value) { return customProperty("--gap", value); }

    public J setMarkerSize(String value) { return customProperty("--marker-size", value); }

    public J setIconMarkerSize(String value) { return customProperty("--icon-marker-size", value); }

    public J setConnectorColor(String value) { return customProperty("--connector-color", value); }

    public J setConnectorWidth(String value) { return customProperty("--connector-width", value); }

    public J setConnectorGap(String value) { return customProperty("--connector-gap", value); }
}
