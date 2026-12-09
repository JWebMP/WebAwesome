package com.jwebmp.webawesome.components.skeleton;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;
/**
 * The WaSkeleton component is used to create loading placeholders or "skeletons" for content that is still loading.
 * It supports different animation effects and custom styling options.
 * <p>
 * This component renders as a wa-skeleton HTML element and supports various customization options
 * through properties and CSS custom properties.
 */
@Getter
@NgImportReference(value = "WaSkeletonDirective", reference = "angular-awesome")
@NgImportModule("WaSkeletonDirective")
public class WaSkeleton<J extends WaSkeleton<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, SpaceTokenCapable<J> {
    /**
     * Animation effect (none, sheen, pulse)
     */
    private SkeletonEffect effect;

    /**
     * Base color of the skeleton
     */
    private String colour;

    /**
     * Color of the sheen animation effect
     */
    private String sheenColour;

    /**
     * Border radius of the skeleton
     */
    private String borderRadius;

    /**
     * Creates a new WaSkeleton with the tag "wa-skeleton"
     */
    @SuppressWarnings("unchecked")
    public J setEffect(SkeletonEffect effect) {
        this.effect = effect;
        return (J) this;
    }

    /**
     * Sets the colour property: base color of the skeleton.
     *
     * @param colour base color of the skeleton
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setColour(String colour) {
        this.colour = colour;
        return (J) this;
    }

    /**
     * Sets the sheen colour property: color of the sheen animation effect.
     *
     * @param sheenColour color of the sheen animation effect
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSheenColour(String sheenColour) {
        this.sheenColour = sheenColour;
        return (J) this;
    }

    /**
     * Sets the border radius property: border radius of the skeleton.
     *
     * @param borderRadius border radius of the skeleton
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderRadius(String borderRadius) {
        this.borderRadius = borderRadius;
        return (J) this;
    }

    public WaSkeleton() {
        setTag("wa-skeleton");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (effect != null) {
                addAttribute("effect", effect.toString());
            }
            if (!Strings.isNullOrEmpty(colour)) {
                addStyle("--color", colour);
            }
            if (!Strings.isNullOrEmpty(sheenColour)) {
                addStyle("--sheen-color", sheenColour);
            }
            if (!Strings.isNullOrEmpty(borderRadius)) {
                addStyle("--border-radius", borderRadius);
            }
        }
        super.init();
    }

    /**
     * Binds the effect attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindEffect(String variableName) {
        addAttribute("[attrs.effect]", variableName);
        return (J) this;
    }

    /**
     * Binds the color style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindColour(String variableName) {
        addAttribute("[style.--color]", variableName);
        return (J) this;
    }

    /**
     * Binds the sheen color style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSheenColour(String variableName) {
        addAttribute("[style.--sheen-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the border radius style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindBorderRadius(String variableName) {
        addAttribute("[style.--border-radius]", variableName);
        return (J) this;
    }
}
