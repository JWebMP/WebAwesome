package com.jwebmp.webawesome.components.breadcrumb;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.TypographyTokenCapable;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import lombok.Getter;
/**
 * Wrapper for the {@code <wa-breadcrumb>} component (the element is named {@code wa-breadcrumb}, singular, in
 * Web Awesome 3.x; there is no {@code wa-breadcrumbs} element). Supports an accessible label and an optional
 * separator slot; items are added as {@link WaBreadcrumbItem}.
 *
 * @see <a href="https://webawesome.com/docs/components/breadcrumb">Web Awesome Breadcrumb</a>
 */
@Getter
@NgImportReference(value = "WaBreadcrumbDirective", reference = "angular-awesome")
@NgImportModule("WaBreadcrumbDirective")
public class WaBreadcrumbs<J extends WaBreadcrumbs<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, TypographyTokenCapable<J> {
    /**
     * Optional global separator projected before items
     */
    private IComponentHierarchyBase<?, ?> separator;

    /**
     * Screen-reader label for accessibility
     */
    private String label;

    /**
     * Sets the separator property: optional global separator projected before items.
     *
     * @param separator optional global separator projected before items
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSeparator(IComponentHierarchyBase<?, ?> separator) {
        this.separator = separator;
        return (J) this;
    }

    /**
     * Sets the label property: screen-reader label for accessibility.
     *
     * @param label screen-reader label for accessibility
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    public WaBreadcrumbs() {
        setTag("wa-breadcrumb");
    }

    public WaBreadcrumbs(String label) {
        this();
        this.label = label;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (separator != null) {
                separator.asAttributeBase().addAttribute("slot", "separator");
                // Ensure the separator appears before any items
                add(0, separator);
            }
            if (label != null) {
                addAttribute("label", label);
            }
        }
        super.init();
    }
}
