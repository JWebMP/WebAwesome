package com.jwebmp.webawesome.components.dialog;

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
import com.jwebmp.webawesome.components.button.WaButton;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;
import java.util.List;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;

/**
 * The WaDialog component provides a modal dialog box.
 * It supports features like light dismissal, accessibility labels, autofocus management, and lifecycle events.
 */
@Getter
@NgImportReference(value = "WaDialogDirective", reference = "angular-awesome")
@NgImportModule("WaDialogDirective")
public class WaDialog<J extends WaDialog<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, ShadowTokenCapable<J>, SpaceTokenCapable<J>, TransitionTokenCapable<J> {
    /**
     * ARIA-accessible label. Required for accessibility.
     */
    private String label;

    /**
     * Controls the visibility of the dialog.
     */
    private Boolean open;

    /**
     * If true, clicking the overlay closes the dialog.
     */
    private Boolean lightDismiss;

    /**
     * If true, hides the header section.
     */
    private Boolean withoutHeader;

    /**
     * If true, enables scrolling for the dialog content.
     */
    private Boolean scrolling;

    /**
     * SSR boolean — renders with-footer attribute when truthy.
     */
    private Boolean withFooterAttr;

    private Boolean withLabelAttr;

    /**
     * If true, prevents the dialog from being closed by the header close button.
     */
    private Boolean dialogHeaderDenyClose;

    /**
     * Background color of the dialog.
     */
    private String backgroundColor;

    /**
     * Border radius of the dialog.
     */
    private String borderRadius;

    /**
     * Box shadow of the dialog.
     */
    private String boxShadow;

    /**
     * Spacing inside the dialog.
     */
    private String spacing;

    /**
     * Width of the dialog.
     */
    private String width;

    /**
     * Duration of the show animation.
     */
    private String showDuration;

    /**
     * Duration of the hide animation.
     */
    private String hideDuration;

    WaDialog() {
        setTag("wa-dialog");
    }

    /**
     * Sets the label property: ARIA-accessible label. Required for accessibility.
     *
     * @param label ARIA-accessible label. Required for accessibility
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the open property: controls the visibility of the dialog.
     *
     * @param open controls the visibility of the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOpen(Boolean open) {
        this.open = open;
        return (J) this;
    }

    /**
     * Sets the light dismiss property: if true, clicking the overlay closes the dialog.
     *
     * @param lightDismiss if true, clicking the overlay closes the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLightDismiss(Boolean lightDismiss) {
        this.lightDismiss = lightDismiss;
        return (J) this;
    }

    /**
     * Sets the without header property: if true, hides the header section.
     *
     * @param withoutHeader if true, hides the header section
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithoutHeader(Boolean withoutHeader) {
        this.withoutHeader = withoutHeader;
        return (J) this;
    }

    /**
     * Sets the scrolling property: if true, enables scrolling for the dialog content.
     *
     * @param scrolling if true, enables scrolling for the dialog content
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
     * Sets the dialog header deny close property: if true, prevents the dialog from being closed by the header close button.
     *
     * @param dialogHeaderDenyClose if true, prevents the dialog from being closed by the header close button
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDialogHeaderDenyClose(Boolean dialogHeaderDenyClose) {
        this.dialogHeaderDenyClose = dialogHeaderDenyClose;
        return (J) this;
    }

    /**
     * Sets the background color property: background color of the dialog.
     *
     * @param backgroundColor background color of the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return (J) this;
    }

    /**
     * Sets the border radius property: border radius of the dialog.
     *
     * @param borderRadius border radius of the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderRadius(String borderRadius) {
        this.borderRadius = borderRadius;
        return (J) this;
    }

    /**
     * Sets the box shadow property: box shadow of the dialog.
     *
     * @param boxShadow box shadow of the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBoxShadow(String boxShadow) {
        this.boxShadow = boxShadow;
        return (J) this;
    }

    /**
     * Sets the spacing property: spacing inside the dialog.
     *
     * @param spacing spacing inside the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSpacing(String spacing) {
        this.spacing = spacing;
        return (J) this;
    }

    /**
     * Sets the width property: width of the dialog.
     *
     * @param width width of the dialog
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWidth(String width) {
        this.width = width;
        return (J) this;
    }

    /**
     * Sets the show duration property: duration of the show animation.
     *
     * @param showDuration duration of the show animation
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShowDuration(String showDuration) {
        this.showDuration = showDuration;
        return (J) this;
    }

    /**
     * Sets the hide duration property: duration of the hide animation.
     *
     * @param hideDuration duration of the hide animation
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHideDuration(String hideDuration) {
        this.hideDuration = hideDuration;
        return (J) this;
    }

    public WaDialog(String id) {
        this();
        setID(id);
    }

    /**
     * Opens the dialog programmatically.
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
     * Closes the dialog programmatically.
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J hide() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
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
            if (lightDismiss != null && lightDismiss) {
                addAttribute("light-dismiss", "");
                WaTemplate.binding(this, "lightDismiss", "true");
            }
            if (withoutHeader != null && withoutHeader) {
                addAttribute("without-header", "");
                WaTemplate.binding(this, "withoutHeader", "true");
            }
            if (scrolling != null && scrolling) {
                addAttribute("scrolling", "");
                addClass("dialog-scrolling");
            }
            if (dialogHeaderDenyClose != null && dialogHeaderDenyClose) {
                addAttribute("dialog-deny-close", "");
            }
            if (withFooterAttr != null && withFooterAttr) {
                addAttribute("with-footer", "");
                WaTemplate.binding(this, "withFooter", "true");
            }
            if (Boolean.TRUE.equals(withLabelAttr)) {
                addAttribute("with-label", "");
                WaTemplate.binding(this, "withLabel", "true");
            }

            // Apply CSS custom properties
            // Maintain style property order to match docs/tests expectations
            if (!Strings.isNullOrEmpty(backgroundColor)) {
                addStyle("--background-color", backgroundColor);
            }
            if (!Strings.isNullOrEmpty(borderRadius)) {
                addStyle("--border-radius", borderRadius);
            }
            if (!Strings.isNullOrEmpty(boxShadow)) {
                addStyle("--box-shadow", boxShadow);
            }
            if (!Strings.isNullOrEmpty(hideDuration)) {
                addStyle("--hide-duration", hideDuration);
            }
            if (!Strings.isNullOrEmpty(showDuration)) {
                addStyle("--show-duration", showDuration);
            }
            if (!Strings.isNullOrEmpty(spacing)) {
                addStyle("--spacing", spacing);
            }
            if (!Strings.isNullOrEmpty(width)) {
                addStyle("--width", width);
            }
        }
        super.init();
    }

    /**
     * Adds a header to the dialog.
     *
     * @param header The header content
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J withHeader(DivSimple<?> header) {
        header.addAttribute("slot", "label");
        addClass("dialog-header");
        add(header);
        return (J) this;
    }

    /**
     * Adds header action buttons to the dialog.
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
            addClass("dialog-header-actions");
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
        addClass("dialog-header-actions");
        add(button);
        return button;
    }

    /**
     * Adds a footer to the dialog.
     * The footer typically contains action buttons.
     *
     * @param footer The footer content
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J withFooter(DivSimple<?> footer) {
        footer.addAttribute("slot", "footer");
        addAttribute("with-footer", "");
        WaTemplate.binding(this, "withFooter", "true");
        addClass("dialog-footer");
        add(footer);
        return (J) this;
    }

    /**
     * Creates a close button and adds it to the specified container.
     * The button will have the data-dialog="close" attribute to close the dialog when clicked.
     *
     * @param addTo The container to add the button to
     * @return The created button
     */
    public WaButton withCloseButton(DivSimple<?> addTo) {
        WaButton closeButton = new WaButton("Close");
        closeButton.addAttribute("data-dialog", "close");
        addTo.add(closeButton);
        return closeButton;
    }

    /**
     * Sets the specified component to receive focus when the dialog opens.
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

    @SuppressWarnings("unchecked")
    public J withOpener(IComponentHierarchyBase<?, ?> component) {
        component.asAttributeBase().addAttribute("data-dialog", "open " + getID() + "");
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

    public J bindTwoWayOpen(String model) { return WaTemplate.attribute(this, "[(open)]", model); }
    public J onShow(String handler) { return WaTemplate.attribute(this, "(waShow)", handler); }
    public J onAfterShow(String handler) { return WaTemplate.attribute(this, "(waAfterShow)", handler); }
    public J onHide(String handler) { return WaTemplate.attribute(this, "(waHide)", handler); }
    public J onAfterHide(String handler) { return WaTemplate.attribute(this, "(waAfterHide)", handler); }

    /** Instantiate this template only while the dialog is visible. */
    public J addLazyContent(DivSimple<?> content) {
        addConfiguration(AnnotationUtils.getNgImportReference("WaDialogContent", "angular-awesome"));
        addConfiguration(AnnotationUtils.getNgImportModule("WaDialogContent"));
        var template = new DivSimple<>().setTag("ng-template").addAttribute("waDialogContent", "");
        template.add(content);
        return add(template);
    }

    public J setBackdropFilter(String value) {
        return WaTemplate.binding(this, "style.--backdrop-filter", value == null ? null : WaTemplate.literal(value));
    }
}
