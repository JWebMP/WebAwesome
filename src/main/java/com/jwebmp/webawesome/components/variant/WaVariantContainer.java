package com.jwebmp.webawesome.components.variant;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.Variant;
import lombok.Getter;
/**
 * Web Awesome variant container. Renders a plain {@code <div>} carrying the angular-awesome
 * {@code waVariant} directive attribute (there is no {@code wa-variant} custom element), which applies the
 * matching {@code wa-brand}/{@code wa-success}/{@code wa-neutral}/{@code wa-warning}/{@code wa-danger} class so
 * that all child components inherit the semantic colour variant.
 * <p>
 * Usage:
 * <pre>
 * WaVariantContainer danger = new WaVariantContainer(Variant.Danger);
 * danger.add(new WaButton("Delete"));
 * danger.add(new WaCallout().setText("This action is destructive"));
 * // All children inherit the "danger" variant styling
 * </pre>
 */
@Getter
@NgImportReference(value = "WaVariantDirective", reference = "angular-awesome")
@NgImportModule("WaVariantDirective")
public class WaVariantContainer<J extends WaVariantContainer<J>> extends DivSimple<J> {
    private Variant variant;

    @SuppressWarnings("unchecked")
    public J setVariant(Variant variant) {
        this.variant = variant;
        return (J) this;
    }

    public WaVariantContainer() {
        setTag("div");
    }

    public WaVariantContainer(Variant variant) {
        this();
        this.variant = variant;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (variant != null) {
                if (variant != Variant.Inherit) {
                    addAttribute("waVariant", variant.toString());
                }
            }
        }
        super.init();
    }
}
