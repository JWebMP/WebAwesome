package com.jwebmp.webawesome.components.ambiance;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;

/** Web Awesome 3.16 experimental {@code wa-ambiance}. */
@NgImportReference(value = "WaAmbianceDirective", reference = "angular-awesome")
@NgImportModule("WaAmbianceDirective")
public class WaAmbiance<J extends WaAmbiance<J>> extends WaElement<J> {
    public WaAmbiance() {
        super("wa-ambiance");
    }

    public enum Recolor { Brand }
    public record Color(String color, String on, double proportion) {}

    public J setRecolor(Recolor value) { return attribute("recolor", value == null ? null : "brand"); }
    public J onLoad(String handler) { return event("waLoad", handler); }
    public J onError(String handler) { return event("waError", handler); }

    /** Marks a preferred source when the content contains several images. */
    public J addSource(IComponentHierarchyBase<?, ?> image) {
        image.asAttributeBase().addAttribute("data-ambiance-source", "");
        return add(image);
    }

    public String palette() { return clientElement() + ".palette"; }
    public String accent() { return clientElement() + ".accent"; }
    public String lightest() { return clientElement() + ".lightest"; }
    public String darkest() { return clientElement() + ".darkest"; }

    public J setAmbiance1(String value) { return customProperty("--ambiance-1", value); }

    public J setAmbiance2(String value) { return customProperty("--ambiance-2", value); }

    public J setAmbiance3(String value) { return customProperty("--ambiance-3", value); }

    public J setAmbiance4(String value) { return customProperty("--ambiance-4", value); }

    public J setAmbiance5(String value) { return customProperty("--ambiance-5", value); }

    public J setAmbianceOn1(String value) { return customProperty("--ambiance-on-1", value); }

    public J setAmbianceOn2(String value) { return customProperty("--ambiance-on-2", value); }

    public J setAmbianceOn3(String value) { return customProperty("--ambiance-on-3", value); }

    public J setAmbianceOn4(String value) { return customProperty("--ambiance-on-4", value); }

    public J setAmbianceOn5(String value) { return customProperty("--ambiance-on-5", value); }

    public J setAmbianceAccent(String value) { return customProperty("--ambiance-accent", value); }

    public J setAmbianceOnAccent(String value) { return customProperty("--ambiance-on-accent", value); }

    public J setAmbianceLightest(String value) { return customProperty("--ambiance-lightest", value); }

    public J setAmbianceOnLightest(String value) { return customProperty("--ambiance-on-lightest", value); }

    public J setAmbianceDarkest(String value) { return customProperty("--ambiance-darkest", value); }

    public J setAmbianceOnDarkest(String value) { return customProperty("--ambiance-on-darkest", value); }
}
