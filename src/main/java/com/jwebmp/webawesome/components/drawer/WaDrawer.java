package com.jwebmp.webawesome.components.drawer;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.ShadowTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.TransitionTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.WaTemplate;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.Placement;
import com.jwebmp.webawesome.components.button.WaButton;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;
import java.util.List;

/**
 * Fluent JWebMP wrapper for the Web Awesome {@code <wa-drawer>} custom element, rendered through the
 * angular-awesome directives.
 *
 * @param <J> the self type, for fluent chaining
 */
@Getter
@NgImportReference(value = "WaDrawerDirective", reference = "angular-awesome")
@NgImportModule("WaDrawerDirective")
public class WaDrawer<J extends WaDrawer<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, ShadowTokenCapable<J>, SpaceTokenCapable<J>, TransitionTokenCapable<J> {
    /**
     * Accessible label shown in the header.
     */
    private String label;

    /**
     * Whether the drawer is open.
     */
    private Boolean open;

    /**
     * Hides the header and close button.
     */
    private Boolean withoutHeader;

    /**
     * Allows clicking the overlay to close.
     */
    private Boolean lightDismiss;

    /**
     * Enables scrolling for the drawer content.
     */
    private Boolean scrolling;

    /**
     * SSR boolean — renders with-footer attribute when truthy.
     */
    private Boolean withFooterAttr;

    private Boolean withLabelAttr;

    /**
     * Slide direction. Default is 'end'.
     */
    private Placement placement;

    /**
     * Prevents the drawer from being closed by the header close button.
     */
    private Boolean dialogHeaderDenyClose;

    /**
     * Drawer background color.
     */
    private String backgroundColor;

    /**
     * Shadow styling around drawer.
     */
    private String boxShadow;

    /**
     * Space around/within drawer content.
     */
    private String spacing;

    /**
     * Width/height depending on placement.
     */
    private String size;

    /**
     * Opening animation duration.
     */
    private String showDuration;

    /**
     * Closing animation duration.
     */
    private String hideDuration;

    /**
     * Sets the label property: accessible label shown in the header.
     *
     * @param label accessible label shown in the header
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the open property: whether the drawer is open.
     *
     * @param open whether the drawer is open
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOpen(Boolean open) {
        this.open = open;
        return (J) this;
    }

    /**
     * Sets the without header property: hides the header and close button.
     *
     * @param withoutHeader hides the header and close button
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithoutHeader(Boolean withoutHeader) {
        this.withoutHeader = withoutHeader;
        return (J) this;
    }

    /**
     * Sets the light dismiss property: allows clicking the overlay to close.
     *
     * @param lightDismiss allows clicking the overlay to close
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLightDismiss(Boolean lightDismiss) {
        this.lightDismiss = lightDismiss;
        return (J) this;
    }

    /**
     * Sets the scrolling property: enables scrolling for the drawer content.
     *
     * @param scrolling enables scrolling for the drawer content
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setScrolling(Boolean scrolling) {
        this.scrolling = scrolling;
        return (J) this;
    }

    /**
     * Sets the with footer attr property: SSR boolean — renders with-footer attribute when truthy.
     *
     * @param withFooterAttr SSR boolean — renders with-footer attribute when truthy
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithFooterAttr(Boolean withFooterAttr) {
        this.withFooterAttr = withFooterAttr;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setWithLabel(Boolean withLabel) {
        this.withLabelAttr = withLabel;
        return (J) this;
    }

    /**
     * Sets the placement property: slide direction. Default is 'end'.
     *
     * @param placement slide direction. Default is 'end'
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPlacement(Placement placement) {
        this.placement = placement;
        return (J) this;
    }

    /**
     * Sets the dialog header deny close property: prevents the drawer from being closed by the header close button.
     *
     * @param dialogHeaderDenyClose prevents the drawer from being closed by the header close button
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDialogHeaderDenyClose(Boolean dialogHeaderDenyClose) {
        this.dialogHeaderDenyClose = dialogHeaderDenyClose;
        return (J) this;
    }

    /**
     * Sets the background color property: drawer background color.
     *
     * @param backgroundColor drawer background color
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return (J) this;
    }

    /**
     * Sets the box shadow property: shadow styling around drawer.
     *
     * @param boxShadow shadow styling around drawer
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBoxShadow(String boxShadow) {
        this.boxShadow = boxShadow;
        return (J) this;
    }

    /**
     * Sets the spacing property: space around/within drawer content.
     *
     * @param spacing space around/within drawer content
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSpacing(String spacing) {
        this.spacing = spacing;
        return (J) this;
    }

    /**
     * Sets the size property: width/height depending on placement.
     *
     * @param size width/height depending on placement
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(String size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the show duration property: opening animation duration.
     *
     * @param showDuration opening animation duration
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShowDuration(String showDuration) {
        this.showDuration = showDuration;
        return (J) this;
    }

    /**
     * Sets the hide duration property: closing animation duration.
     *
     * @param hideDuration closing animation duration
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHideDuration(String hideDuration) {
        this.hideDuration = hideDuration;
        return (J) this;
    }

    public WaDrawer() {
        setTag("wa-drawer");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(label)) {
                addAttribute("label", label);
            }
            if (open != null && open) {
                addAttribute("open", "");
            }
            if (withoutHeader != null && withoutHeader) {
                addAttribute("without-header", "");
                WaTemplate.binding(this, "withoutHeader", "true");
            }
            if (scrolling != null && scrolling) {
                addAttribute("scrolling", "");
                addClass("drawer-scrolling");
            }
            if (lightDismiss != null && lightDismiss) {
                addAttribute("light-dismiss", "");
                WaTemplate.binding(this, "lightDismiss", "true");
            }
            if (dialogHeaderDenyClose != null && dialogHeaderDenyClose) {
                addAttribute("drawer-deny-close", "");
            }
            if (withFooterAttr != null && withFooterAttr) {
                addAttribute("with-footer", "");
                WaTemplate.binding(this, "withFooter", "true");
            }
            if (Boolean.TRUE.equals(withLabelAttr)) {
                addAttribute("with-label", "");
                WaTemplate.binding(this, "withLabel", "true");
            }
            if (placement != null) {
                addAttribute("placement", placement.toString().toLowerCase());
            }

            // Apply CSS custom properties
            if (!Strings.isNullOrEmpty(backgroundColor)) {
                addStyle("--background-color", backgroundColor);
            }
            if (!Strings.isNullOrEmpty(boxShadow)) {
                addStyle("--box-shadow", boxShadow);
            }
            if (!Strings.isNullOrEmpty(spacing)) {
                addStyle("--spacing", spacing);
            }
            if (!Strings.isNullOrEmpty(size)) {
                addStyle("--size", size);
            }
            if (!Strings.isNullOrEmpty(showDuration)) {
                addStyle("--show-duration", showDuration);
            }
            if (!Strings.isNullOrEmpty(hideDuration)) {
                addStyle("--hide-duration", hideDuration);
            }
        }
        super.init();
    }

    @SuppressWarnings("unchecked")
    public J withHeader(DivSimple<?> header) {
        header.addAttribute("slot", "header");
        addAttribute("with-header", "");
        addClass("drawer-header");
        add(header);
        return (J) this;
    }

    /**
     * Adds header action buttons to the drawer.
     * These buttons appear beside the close button in the header.
     *
     * @param buttons The list of buttons to add
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J withHeaderActions(List<WaButton<?>> buttons) {
        for (WaButton<?> button : buttons) {
            button.addAttribute("slot", "header-actions");
            addAttribute("with-header", "");
            addClass("drawer-header-actions");
            add(button);
        }

        return (J) this;
    }

    /**
     * Creates a button with an icon and adds it to the header actions.
     * This is a replacement for the deprecated WaIconButton.
     *
     * @param iconName The name of the icon
     * @return The created button
     */
    public WaButton<?> withHeaderActionIcon(String iconName) {
        WaButton<?> button = new WaButton();
        WaIcon<?> icon = new WaIcon<>(iconName);
        button.setPrefix(icon);
        button.addAttribute("slot", "header-actions");
        addAttribute("with-header", "");
        addClass("drawer-header-actions");
        add(button);
        return button;
    }

    @SuppressWarnings("unchecked")
    public J withFooter(DivSimple<?> footer) {
        footer.addAttribute("slot", "footer");
        addAttribute("with-footer", "");
        WaTemplate.binding(this, "withFooter", "true");
        addClass("drawer-footer");
        add(footer);
        return (J) this;
    }

    /**
     * Creates a close button and adds it to the specified container.
     * The button will have the data-drawer="close" attribute to close the drawer when clicked.
     *
     * @param addTo The container to add the button to
     * @return The created button
     */
    public WaButton withCloseButton(DivSimple<?> addTo) {
        WaButton closeButton = new WaButton("Close");
        closeButton.addAttribute("data-drawer", "close");
        addTo.add(closeButton);
        return closeButton;
    }

    /**
     * Sets the specified component to receive focus when the drawer opens.
     * Adds the autofocus attribute to the component.
     *
     * @param component The component to receive focus
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J withInitialFocusOn(IComponentHierarchyBase<?, ?> component) {
        component.asAttributeBase().addAttribute("autofocus", "");
        return (J) this;
    }

    /**
     * Opens the drawer programmatically.
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J show() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /**
     * Closes the drawer programmatically.
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J hide() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /** Sets the backdrop color, or clears the custom property with null. */
    public J setBackdropColor(String color) {
        return WaTemplate.styleInput(this, "backdropColor", color);
    }

    /** Binds the directive's backdropColor input to an Angular expression. */
    public J bindBackdropColor(String expression) {
        return WaTemplate.binding(this, "backdropColor", expression);
    }

    /**
     * The drawer directive forwards bubbling child transitions. Read this host's
     * actual state so closing a nested overlay cannot clear the parent's model.
     */
    public J bindTwoWayOpen(String model) {
        WaTemplate.binding(this, "open", model);
        return WaTemplate.attribute(this, "(openChange)",
                model == null ? null : model + " = " + WaTemplate.reference(this) + ".open");
    }
    public J onShow(String handler) { return lifecycle("waShow", handler); }
    public J onAfterShow(String handler) { return lifecycle("waAfterShow", handler); }
    public J onHide(String handler) { return lifecycle("waHide", handler); }
    public J onAfterHide(String handler) { return lifecycle("waAfterHide", handler); }

    public J setBackdropFilter(String value) {
        return WaTemplate.binding(this, "style.--backdrop-filter", value == null ? null : WaTemplate.literal(value));
    }

    private J lifecycle(String name, String handler) {
        return WaTemplate.attribute(this, "(" + name + ")",
                handler == null ? null : "$event.target === $event.currentTarget && (" + handler + ")");
    }
}
