package com.jwebmp.webawesome.components.avatar;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.ShadowTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.TypographyTokenCapable;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.Shapes;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;

/**
 * Fluent JWebMP wrapper for the Web Awesome {@code <wa-avatar>} custom element, rendered through the
 * angular-awesome directives.
 *
 * @param <J> the self type, for fluent chaining
 */
@Getter
@NgImportReference(value = "WaAvatarDirective", reference = "angular-awesome")
@NgImportModule("WaAvatarDirective")
public class WaAvatar<J extends WaAvatar<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, ShadowTokenCapable<J>, SpaceTokenCapable<J>, TypographyTokenCapable<J> {
    /**
     * The label to show
     */
    private String label;
    /**
     * The URL of the image
     */
    private String image;
    /**
     * If the avatar is lazy loaded
     */
    private Boolean lazy;
    /**
     * If initials must be shown
     */
    private String initials;
    /**
     * An icon to show instead
     */
    private WaIcon icon;
    /**
     * Change the shape of the avatar
     */
    private Shapes shape;

    /**
     * Sets the label property: the label to show.
     *
     * @param label the label to show
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the image property: the URL of the image.
     *
     * @param image the URL of the image
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setImage(String image) {
        this.image = image;
        return (J) this;
    }

    /**
     * Sets the lazy property: if the avatar is lazy loaded.
     *
     * @param lazy if the avatar is lazy loaded
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLazy(Boolean lazy) {
        this.lazy = lazy;
        return (J) this;
    }

    /**
     * Sets the initials property: if initials must be shown.
     *
     * @param initials if initials must be shown
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInitials(String initials) {
        this.initials = initials;
        return (J) this;
    }

    /**
     * Sets the icon property: an icon to show instead.
     *
     * @param icon an icon to show instead
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIcon(WaIcon icon) {
        this.icon = icon;
        return (J) this;
    }

    /**
     * Sets the shape property: change the shape of the avatar.
     *
     * @param shape change the shape of the avatar
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShape(Shapes shape) {
        this.shape = shape;
        return (J) this;
    }

    public WaAvatar() {
        setTag("wa-avatar");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (label != null) {
                addAttribute("label", label);
            }
            if (image != null) {
                addAttribute("image", image);
            }
            if (lazy != null && lazy) {
                addAttribute("loading", "lazy");
            }
            if (initials != null) {
                addAttribute("initials", initials);
            }
            if (icon != null) {
                add(icon);
            }
            if (shape != null) {
                addAttribute("shape", shape.toString());
            }
        }
        super.init();
    }
}
