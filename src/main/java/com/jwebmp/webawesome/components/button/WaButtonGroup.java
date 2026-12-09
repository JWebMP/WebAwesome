package com.jwebmp.webawesome.components.button;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.servlets.enumarations.Orientation;
import com.jwebmp.webawesome.components.VariantCapable;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.Variant;
import lombok.Getter;
/**
 * The WaButtonGroup component provides a way to group related buttons with shared attributes.
 * It supports size, variant, orientation, and accessibility features.
 */
@Getter
@NgImportReference(value = "WaButtonGroupDirective", reference = "angular-awesome")
@NgImportModule("WaButtonGroupDirective")
public class WaButtonGroup<J extends WaButtonGroup<J>> extends DivSimple<J>
        implements VariantCapable<J>, BorderTokenCapable<J>, SpaceTokenCapable<J>, ComponentGroupTokenCapable<J> {
    /**
     * The size of the button group (small, medium, large)
     */
    private Size size;

    /**
     * A label for the button group for accessibility
     */
    private String label;

    /**
     * The orientation of the button group (horizontal or vertical)
     */
    private Orientation orientation;

    /**
     * The visual style variant of the button group
     */
    private Variant variant;

    /**
     * Sets the size property: the size of the button group (small, medium, large).
     *
     * @param size the size of the button group (small, medium, large)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the label property: A label for the button group for accessibility.
     *
     * @param label A label for the button group for accessibility
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        if (Strings.isNullOrEmpty(label)) {
            return removeAttribute("label");
        }
        return addAttribute("label", label);
    }

    /**
     * Sets the orientation property: the orientation of the button group (horizontal or vertical).
     *
     * @param orientation the orientation of the button group (horizontal or vertical)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOrientation(Orientation orientation) {
        this.orientation = orientation;
        return (J) this;
    }

    /**
     * Sets the variant property: the visual style variant of the button group.
     *
     * @param variant the visual style variant of the button group
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setVariant(Variant variant) {
        this.variant = variant;
        return (J) this;
    }

    public WaButtonGroup() {
        setTag("wa-button-group");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (size != null) {
                addAttribute("size", size.toString().toLowerCase());
            }
            if (!Strings.isNullOrEmpty(label)) {
                addAttribute("label", label);
            }
            if (orientation != null) {
                addAttribute("orientation", orientation.toString().toLowerCase());
            }
            if (variant != null) {
                addAttribute("variant", variant.toString().toLowerCase());
            }
        }
        super.init();
    }
}
