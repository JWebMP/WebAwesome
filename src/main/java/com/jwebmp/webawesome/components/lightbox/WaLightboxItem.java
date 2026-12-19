package com.jwebmp.webawesome.components.lightbox;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Represents a lightbox image or video. Add a thumbnail or custom media template to the default slot. */
@NgImportReference(value = "WaLightboxItemDirective", reference = "angular-awesome")
@NgImportModule("WaLightboxItemDirective")
public class WaLightboxItem<J extends WaLightboxItem<J>> extends WaElement<J> {
    public WaLightboxItem() {
        super("wa-lightbox-item");
    }

    public J setType(LightboxItemType value) {
        return attribute("type", value);
    }

    public J setSrc(String value) {
        return attribute("src", value);
    }

    public J setSrcset(String value) {
        return attribute("srcset", value);
    }

    public J setSizes(String value) {
        return attribute("sizes", value);
    }

    public J setAlt(String value) {
        return attribute("alt", value);
    }

    public J setCaption(String value) {
        return attribute("caption", value);
    }

    public J setThumbnail(String value) {
        return attribute("thumbnail", value);
    }

    public J setWidth(Integer value) {
        return attribute("width", value);
    }

    public J setHeight(Integer value) {
        return attribute("height", value);
    }

    public J addPlayIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("play-icon", content);
    }

    /** Returns an Angular expression that focuses the item trigger. */
    public String focus() {
        return WaTemplate.call(this, "focus");
    }

    /** The Angular expression for the options should evaluate to a FocusOptions object. */
    public String focus(String optionsExpression) {
        return WaTemplate.call(this, "focus", optionsExpression);
    }

    public String thumbnailElement() { return clientElement() + ".thumbnailElement"; }
    public String thumbnailSrc() { return clientElement() + ".thumbnailSrc"; }
    public String contentTemplate() { return clientElement() + ".contentTemplate"; }
    public String resolvedAlt() { return clientElement() + ".resolvedAlt"; }
}
