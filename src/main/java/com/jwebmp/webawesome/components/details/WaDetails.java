package com.jwebmp.webawesome.components.details;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.jwebmp.webawesome.components.TransitionTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;
/**
 * A Web Awesome-specific extension of {@link DivSimple}, representing a Web Awesome details container.
 * This class is used to manage collapsible/expandable details sections, including optional icons
 * for expand/collapse functionality, and supports customizable summaries.
 * <p>
 * Attributes:
 * - `summary`: Text to display in the summary. Use the summary slot for HTML content.
 * - `disabled`: Prevents the details from expanding when true.
 * - `appearance`: The visual appearance of the details element (filled, outlined, plain).
 * - `open`: Whether the details is expanded.
 * - `iconPosition`: Position of the expand/collapse icon (start, end). Default is 'end'.
 * - `name`: Groups related details elements. When one opens, others with the same name close.
 * <p>
 * Events:
 * - `waShow`: Emits when the details starts to open.
 * - `waAfterShow`: Emits after the details has opened.
 * - `waHide`: Emits when the details starts to close.
 * - `waAfterHide`: Emits after the details has closed.
 * <p>
 * Slots:
 * - default: The content to show when expanded.
 * - summary: For HTML content in the summary.
 * - expand-icon: Optional expand icon to use instead of the default.
 * - collapse-icon: Optional collapse icon to use instead of the default.
 * <p>
 * CSS Custom Properties:
 * - `iconColor`: Sets the --icon-color CSS property.
 * - `spacing`: Sets the --spacing CSS property.
 * - `showDuration`: Sets the --show-duration CSS property.
 * - `hideDuration`: Sets the --hide-duration CSS property.
 * - `display`: Sets the --display CSS property.
 */
@Getter
@NgImportReference(value = "WaDetailsDirective", reference = "angular-awesome")
@NgImportModule("WaDetailsDirective")
public class WaDetails<J extends WaDetails<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, SpaceTokenCapable<J>, FocusTokenCapable<J>, TransitionTokenCapable<J> {
    /**
     * The summary text displayed on the details container header.
     * If set, this becomes the attribute 'summary' on the container.
     */
    private String summary;

    /**
     * HTML content for the summary slot.
     */
    private IComponentHierarchyBase<?, ?> summarySlot;

    /**
     * Indicates whether the details container is disabled.
     * If true, the container will have the 'disabled' attribute applied.
     */
    private Boolean disabled;

    /**
     * Controls the open state of the details section.
     */
    private Boolean open;

    /**
     * Visual style for the component (filled, outlined, plain).
     */
    @Getter
    private DetailsAppearance appearance;

    /**
     * Raw appearance string to allow multiple or custom values (e.g., "filled outlined").
     * If set via setAppearance(String), this value takes precedence when rendering.
     */
    private String appearanceRaw;

    /**
     * An icon displayed when the container is in a collapsed state.
     * Used to visually indicate that the container can be expanded.
     */
    private WaIcon<?> expandIcon;

    /**
     * An icon displayed when the container is in an expanded state.
     * Used to visually indicate that the container can be collapsed.
     */
    private WaIcon<?> collapseIcon;

    /**
     * Color of the expand/collapse icon.
     */
    private String iconColor;

    /**
     * Spacing between summary and content.
     */
    private String spacing;

    /**
     * Expand animation duration.
     */
    private String showDuration;

    /**
     * Collapse animation duration.
     */
    private String hideDuration;

    /**
     * Sets the display behavior.
     */
    private String display;

    /**
     * Position of the expand/collapse icon.
     * Options: 'start' or 'end'. Default is 'end'.
     *
     * @deprecated Use {@link #iconPlacement} instead.
     */
    @Deprecated
    private IconPosition iconPosition;

    /**
     * Placement of the expand/collapse icon.
     * Options: 'start' or 'end'. Default is 'end'.
     */
    private IconPlacement iconPlacement;

    /**
     * Event handler for when the details starts to open.
     */
    private String showEvent;

    /**
     * Event handler for after the details has opened.
     */
    private String afterShowEvent;

    /**
     * Event handler for when the details starts to close.
     */
    private String hideEvent;

    /**
     * Event handler for after the details has closed.
     */
    private String afterHideEvent;

    /**
     * Default constructor for the WaDetails component.
     * Initializes this component with a default HTML tag name of 'wa-details'.
     */
    @SuppressWarnings("unchecked")
    public J setSummary(String summary) {
        this.summary = summary;
        return (J) this;
    }

    /**
     * Sets the summary slot property: HTML content for the summary slot.
     *
     * @param summarySlot HTML content for the summary slot
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSummarySlot(IComponentHierarchyBase<?, ?> summarySlot) {
        this.summarySlot = summarySlot;
        return (J) this;
    }

    /**
     * Sets the disabled property: indicates whether the details container is disabled. If true, the container will have the 'disabled' attribute applied.
     *
     * @param disabled indicates whether the details container is disabled. If true, the container will have the 'disabled' attribute applied
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the open property: controls the open state of the details section.
     *
     * @param open controls the open state of the details section
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOpen(Boolean open) {
        this.open = open;
        return (J) this;
    }

    /**
     * Sets the appearance property: visual style for the component (filled, outlined, plain).
     *
     * @param appearance visual style for the component (filled, outlined, plain)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAppearance(DetailsAppearance appearance) {
        this.appearance = appearance;
        return (J) this;
    }

    /**
     * Sets the appearance raw property: raw appearance string to allow multiple or custom values (e.g., "filled outlined"). If set via setAppearance(String), this value takes precedence when rendering.
     *
     * @param appearanceRaw raw appearance string to allow multiple or custom values (e.g., "filled outlined"). If set via setAppearance(String), this value takes precedence when rendering
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAppearanceRaw(String appearanceRaw) {
        this.appearanceRaw = appearanceRaw;
        return (J) this;
    }

    /**
     * Sets the expand icon property: an icon displayed when the container is in a collapsed state. Used to visually indicate that the container can be expanded.
     *
     * @param expandIcon an icon displayed when the container is in a collapsed state. Used to visually indicate that the container can be expanded
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setExpandIcon(WaIcon<?> expandIcon) {
        this.expandIcon = expandIcon;
        return (J) this;
    }

    /**
     * Sets the collapse icon property: an icon displayed when the container is in an expanded state. Used to visually indicate that the container can be collapsed.
     *
     * @param collapseIcon an icon displayed when the container is in an expanded state. Used to visually indicate that the container can be collapsed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setCollapseIcon(WaIcon<?> collapseIcon) {
        this.collapseIcon = collapseIcon;
        return (J) this;
    }

    /**
     * Sets the icon color property: color of the expand/collapse icon.
     *
     * @param iconColor color of the expand/collapse icon
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIconColor(String iconColor) {
        this.iconColor = iconColor;
        return (J) this;
    }

    /**
     * Sets the spacing property: spacing between summary and content.
     *
     * @param spacing spacing between summary and content
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSpacing(String spacing) {
        this.spacing = spacing;
        return (J) this;
    }

    /**
     * Sets the show duration property: expand animation duration.
     *
     * @param showDuration expand animation duration
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShowDuration(String showDuration) {
        this.showDuration = showDuration;
        return (J) this;
    }

    /**
     * Sets the hide duration property: collapse animation duration.
     *
     * @param hideDuration collapse animation duration
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHideDuration(String hideDuration) {
        this.hideDuration = hideDuration;
        return (J) this;
    }

    /**
     * Sets the display property: sets the display behavior.
     *
     * @param display sets the display behavior
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisplay(String display) {
        this.display = display;
        return (J) this;
    }

    /**
     * Sets the icon position property: position of the expand/collapse icon. Options: 'start' or 'end'. Default is 'end'.
     *
     * @param iconPosition position of the expand/collapse icon. Options: 'start' or 'end'. Default is 'end'
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIconPosition(IconPosition iconPosition) {
        this.iconPosition = iconPosition;
        return (J) this;
    }

    /**
     * Sets the icon placement property: placement of the expand/collapse icon. Options: 'start' or 'end'. Default is 'end'.
     *
     * @param iconPlacement placement of the expand/collapse icon. Options: 'start' or 'end'. Default is 'end'
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIconPlacement(IconPlacement iconPlacement) {
        this.iconPlacement = iconPlacement;
        return (J) this;
    }

    /**
     * Sets the show event property: event handler for when the details starts to open.
     *
     * @param showEvent event handler for when the details starts to open
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShowEvent(String showEvent) {
        this.showEvent = showEvent;
        return (J) this;
    }

    /**
     * Sets the after show event property: event handler for after the details has opened.
     *
     * @param afterShowEvent event handler for after the details has opened
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAfterShowEvent(String afterShowEvent) {
        this.afterShowEvent = afterShowEvent;
        return (J) this;
    }

    /**
     * Sets the hide event property: event handler for when the details starts to close.
     *
     * @param hideEvent event handler for when the details starts to close
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHideEvent(String hideEvent) {
        this.hideEvent = hideEvent;
        return (J) this;
    }

    /**
     * Sets the after hide event property: event handler for after the details has closed.
     *
     * @param afterHideEvent event handler for after the details has closed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAfterHideEvent(String afterHideEvent) {
        this.afterHideEvent = afterHideEvent;
        return (J) this;
    }

    public WaDetails() {
        setTag("wa-details");
    }

    /**
     * Constructor with summary text.
     *
     * @param summary The summary text to display
     */
    public WaDetails(String summary) {
        this();
        this.summary = summary;
    }

    /**
     * Shows the details programmatically.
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
     * Hides the details programmatically.
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J hide() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /**
     * Sets the summary text (renders as the <code>summary</code> attribute on the wa-details element).
     * This is useful when you want a simple text summary instead of HTML content.
     *
     * @param summary The summary text value
     * @return This component for chaining
     */
    @SuppressWarnings("unchecked")
    public J summary(String summary) {
        this.summary = summary;
        return (J) this;
    }

    /**
     * Sets the summary slot content using any component. The component will be added to this details
     * instance and a <code>slot="summary"</code> attribute will be applied to that component during initialization.
     *
     * <p>Note: You can also manually add any component to this instance yourself and set
     * <code>addAttribute("slot", "summary")</code> on that component; this method is a convenience.</p>
     *
     * @param summarySlot The component to render inside the summary slot
     * @return This component for chaining
     */
    @SuppressWarnings("unchecked")
    public J summary(IComponentHierarchyBase<?, ?> summarySlot) {
        this.summarySlot = summarySlot;
        return (J) this;
    }

    /**
     * Convenience setter accepting a string value for appearance; preserves raw input (supports multiple values).
     */
    public @org.jspecify.annotations.NonNull J setAppearance(String appearance) {
        this.appearanceRaw = appearance;
        return (J) this;
    }

    /**
     * Convenience setter accepting a string value for icon placement.
     */
    public @org.jspecify.annotations.NonNull J setIconPlacement(String iconPlacement) {
        if (iconPlacement == null) {
            this.iconPlacement = null;
        } else {
            var normalized = iconPlacement.trim().toLowerCase();
            this.iconPlacement = "start".equals(normalized) ? IconPlacement.Start : IconPlacement.End;
        }
        return (J) this;
    }

    /**
     * @deprecated Use {@link #setIconPlacement(String)} instead.
     */
    @Deprecated
    public @org.jspecify.annotations.NonNull J setIconPosition(String iconPosition) {
        return setIconPlacement(iconPosition);
    }

    /**
     * Initializes the WaDetails component by applying configured
     * attributes, icons, and other properties.
     * Ensures all attributes and child components are properly set before rendering.
     */
    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(summary)) {
                addAttribute("summary", summary);
            }
            if (summarySlot != null) {
                summarySlot.asAttributeBase().addAttribute("slot", "summary");
                add(summarySlot);
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (open != null && open) {
                addAttribute("open", "");
            }
            if (!Strings.isNullOrEmpty(appearanceRaw)) {
                addAttribute("appearance", appearanceRaw);
            } else if (appearance != null) {
                addAttribute("appearance", appearance.toString());
            }
            if (expandIcon != null) {
                expandIcon.asAttributeBase().addAttribute("slot", "expand-icon");
                add(expandIcon);
            }
            if (collapseIcon != null) {
                collapseIcon.asAttributeBase().addAttribute("slot", "collapse-icon");
                add(collapseIcon);
            }

            // Apply CSS custom properties
            if (!Strings.isNullOrEmpty(iconColor)) {
                addStyle("--icon-color", iconColor);
            }
            if (!Strings.isNullOrEmpty(spacing)) {
                addStyle("--spacing", spacing);
            }
            if (!Strings.isNullOrEmpty(showDuration)) {
                addStyle("--show-duration", showDuration);
            }
            if (!Strings.isNullOrEmpty(hideDuration)) {
                addStyle("--hide-duration", hideDuration);
            }
            if (!Strings.isNullOrEmpty(display)) {
                addStyle("--display", display);
            }

            // Apply new attributes
            if (iconPlacement != null) {
                addAttribute("icon-placement", iconPlacement.toString());
            } else if (iconPosition != null) {
                addAttribute("icon-placement", iconPosition.toString());
            }
            // Add event handlers
            if (!Strings.isNullOrEmpty(showEvent)) {
                addAttribute("(wa-show)", showEvent);
            }
            if (!Strings.isNullOrEmpty(afterShowEvent)) {
                addAttribute("(wa-after-show)", afterShowEvent);
            }
            if (!Strings.isNullOrEmpty(hideEvent)) {
                addAttribute("(wa-hide)", hideEvent);
            }
            if (!Strings.isNullOrEmpty(afterHideEvent)) {
                addAttribute("(wa-after-hide)", afterHideEvent);
            }
        }
        super.init();
    }
}
