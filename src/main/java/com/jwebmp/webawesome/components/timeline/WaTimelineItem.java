package com.jwebmp.webawesome.components.timeline;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;

/** Web Awesome 3.16 experimental {@code wa-timeline-item}. */
@NgImportReference(value = "WaTimelineItemDirective", reference = "angular-awesome")
@NgImportModule("WaTimelineItemDirective")
public class WaTimelineItem<J extends WaTimelineItem<J>> extends WaElement<J> {
    public WaTimelineItem() {
        super("wa-timeline-item");
    }

    public J setVariant(com.jwebmp.webawesome.components.Variant variant) {
        if (variant == com.jwebmp.webawesome.components.Variant.Inherit) {
            throw new IllegalArgumentException("Timeline markers require a concrete variant");
        }
        return attribute("variant", variant);
    }

    public J setWithIcon(Boolean value) {
        booleanAttribute("with-icon", value);
        return bindInput("withIcon", value == null ? null : value.toString());
    }

    public J setWithOpposite(Boolean value) {
        booleanAttribute("with-opposite", value);
        return bindInput("withOpposite", value == null ? null : value.toString());
    }

    public J addIcon(IComponentHierarchyBase<?, ?> icon) {
        setWithIcon(true);
        return addSlot("icon", icon);
    }

    public J addOpposite(IComponentHierarchyBase<?, ?> content) {
        setWithOpposite(true);
        return addSlot("opposite", content);
    }

    public J setMarkerSize(String value) { return customProperty("--marker-size", value); }

    public J setIconMarkerSize(String value) { return customProperty("--icon-marker-size", value); }

    public J setConnectorGap(String value) { return customProperty("--connector-gap", value); }
}
