package com.jwebmp.webawesome.components.splitpanel;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;
/**
 * The WaSplitPanel component displays two adjacent panels (start/end) separated by a resizable divider.
 * It supports features like custom initial position, vertical orientation, primary panel designation,
 * snap positions, and custom styling.
 * <p>
 * This component renders as a wa-split-panel HTML element and supports various customization options
 * through properties and CSS custom properties.
 */
@Getter
@NgImportReference(value = "WaSplitPanelDirective", reference = "angular-awesome")
@NgImportModule("WaSplitPanelDirective")
public class WaSplitPanel<J extends WaSplitPanel<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, BorderTokenCapable<J> {
    /**
     * Content of the start panel
     */
    private IComponentHierarchyBase<?, ?> start;

    /**
     * Content of the end panel
     */
    private IComponentHierarchyBase<?, ?> end;

    /**
     * Percentage (0-100) of initial divider position
     */
    private Integer position;

    /**
     * Initial divider position in pixels
     */
    private Integer positionInPixels;

    /**
     * Sets the orientation of the split panel
     */
    private String orientation;

    /**
     * Whether the split orientation is vertical
     * @deprecated Use orientation="vertical" instead
     */
    @Deprecated
    private Boolean vertical;

    /**
     * Space-separated values to which the divider can snap
     */
    private String snap;

    /**
     * Proximity threshold in pixels to trigger snapping
     */
    private Integer snapThreshold;

    /**
     * Prevents resizing the divider
     */
    private Boolean disabled;

    /**
     * Designates the primary panel that maintains size during host resize ('start' or 'end')
     */
    private SplitPanelPrimary primary;

    /**
     * Minimum size constraint for the primary panel
     */
    private String min;

    /**
     * Maximum size constraint for the primary panel
     */
    private String max;

    /**
     * Color of the divider
     */
    private String dividerColor;

    /**
     * Width of the divider
     */
    private String dividerWidth;

    /**
     * Size of the hit area for the divider
     */
    private String dividerHitArea;

    /**
     * Custom divider icon or handle
     */
    private WaIcon<?> dividerIcon;

    /**
     * Creates a new WaSplitPanel with the tag "wa-split-panel"
     */
    @SuppressWarnings("unchecked")
    public J setStart(IComponentHierarchyBase<?, ?> start) {
        this.start = start;
        return (J) this;
    }

    /**
     * Sets the end property: content of the end panel.
     *
     * @param end content of the end panel
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setEnd(IComponentHierarchyBase<?, ?> end) {
        this.end = end;
        return (J) this;
    }

    /**
     * Sets the position property: percentage (0-100) of initial divider position.
     *
     * @param position percentage (0-100) of initial divider position
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPosition(Integer position) {
        this.position = position;
        return (J) this;
    }

    /**
     * Sets the position in pixels property: initial divider position in pixels.
     *
     * @param positionInPixels initial divider position in pixels
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPositionInPixels(Integer positionInPixels) {
        this.positionInPixels = positionInPixels;
        return (J) this;
    }

    /**
     * Sets the orientation property: sets the orientation of the split panel.
     *
     * @param orientation sets the orientation of the split panel
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOrientation(String orientation) {
        this.orientation = orientation;
        return (J) this;
    }

    /**
     * Sets the vertical property: whether the split orientation is vertical.
     *
     * @param vertical whether the split orientation is vertical
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setVertical(Boolean vertical) {
        this.vertical = vertical;
        return (J) this;
    }

    /**
     * Sets the snap property: space-separated values to which the divider can snap.
     *
     * @param snap space-separated values to which the divider can snap
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSnap(String snap) {
        this.snap = snap;
        return (J) this;
    }

    /**
     * Sets the snap threshold property: proximity threshold in pixels to trigger snapping.
     *
     * @param snapThreshold proximity threshold in pixels to trigger snapping
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSnapThreshold(Integer snapThreshold) {
        this.snapThreshold = snapThreshold;
        return (J) this;
    }

    /**
     * Sets the disabled property: prevents resizing the divider.
     *
     * @param disabled prevents resizing the divider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the primary property: designates the primary panel that maintains size during host resize ('start' or 'end').
     *
     * @param primary designates the primary panel that maintains size during host resize ('start' or 'end')
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPrimary(SplitPanelPrimary primary) {
        this.primary = primary;
        return (J) this;
    }

    /**
     * Sets the min property: minimum size constraint for the primary panel.
     *
     * @param min minimum size constraint for the primary panel
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMin(String min) {
        this.min = min;
        return (J) this;
    }

    /**
     * Sets the max property: maximum size constraint for the primary panel.
     *
     * @param max maximum size constraint for the primary panel
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMax(String max) {
        this.max = max;
        return (J) this;
    }

    /**
     * Sets the divider color property: color of the divider.
     *
     * @param dividerColor color of the divider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDividerColor(String dividerColor) {
        this.dividerColor = dividerColor;
        return (J) this;
    }

    /**
     * Sets the divider width property: width of the divider.
     *
     * @param dividerWidth width of the divider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDividerWidth(String dividerWidth) {
        this.dividerWidth = dividerWidth;
        return (J) this;
    }

    /**
     * Sets the divider hit area property: size of the hit area for the divider.
     *
     * @param dividerHitArea size of the hit area for the divider
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDividerHitArea(String dividerHitArea) {
        this.dividerHitArea = dividerHitArea;
        return (J) this;
    }

    /**
     * Sets the divider icon property: custom divider icon or handle.
     *
     * @param dividerIcon custom divider icon or handle
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDividerIcon(WaIcon<?> dividerIcon) {
        this.dividerIcon = dividerIcon;
        return (J) this;
    }

    public WaSplitPanel() {
        setTag("wa-split-panel");
    }

    /**
     * Utility method to add the "wa-split" class to a component
     *
     * @param component The component to add the class to
     * @param <T>       The type of the component
     * @return The component with the class added
     */
    public static <T extends IComponentHierarchyBase<?, ?>> T split(T component) {
        component.addClass("wa-split");
        return component;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (dividerIcon != null) {
                dividerIcon.addAttribute("slot", "divider");
                add(dividerIcon);
            }
            if (start != null) {
                start.asAttributeBase().addAttribute("slot", "start");
                add(start);
            }
            if (end != null) {
                end.asAttributeBase().addAttribute("slot", "end");
                add(end);
            }

            if (positionInPixels != null) {
                addAttribute("position-in-pixels", String.valueOf(positionInPixels));
            }
            if (position != null) {
                addAttribute("position", String.valueOf(position));
            }
            if (!Strings.isNullOrEmpty(orientation)) {
                addAttribute("orientation", orientation);
            }
            // Handle deprecated vertical attribute for backward compatibility
            if (vertical != null && vertical) {
                if (Strings.isNullOrEmpty(orientation)) {
                    addAttribute("orientation", "vertical");
                }
                // For backward compatibility
                addAttribute("vertical", "");
            }
            if (!Strings.isNullOrEmpty(snap)) {
                addAttribute("snap", snap);
            }
            if (snapThreshold != null) {
                addAttribute("snap-threshold", String.valueOf(snapThreshold));
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (primary != null) {
                addAttribute("primary", primary.toString().toLowerCase());
            }
            if (!Strings.isNullOrEmpty(min)) {
                addStyle("--min", min);
            }
            if (!Strings.isNullOrEmpty(max)) {
                addStyle("--max", max);
            }
            if (!Strings.isNullOrEmpty(dividerColor)) {
                addStyle("--divider-color", dividerColor);
            }
            if (!Strings.isNullOrEmpty(dividerWidth)) {
                addStyle("--divider-width", dividerWidth);
            }
            if (!Strings.isNullOrEmpty(dividerHitArea)) {
                addStyle("--divider-hit-area", dividerHitArea);
            }
        }
        super.init();
    }

    /**
     * Binds the position attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindPosition(String variableName) {
        addAttribute("[position]", variableName);
        return (J) this;
    }

    /**
     * Binds the positionInPixels attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindPositionInPixels(String variableName) {
        addAttribute("[position-in-pixels]", variableName);
        return (J) this;
    }

    /**
     * Binds the orientation attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindOrientation(String variableName) {
        addAttribute("[orientation]", variableName);
        return (J) this;
    }

    /**
     * Binds the vertical attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     * @deprecated Use bindOrientation instead
     */
    @Deprecated
    @SuppressWarnings("unchecked")
    public J bindVertical(String variableName) {
        addAttribute("[vertical]", variableName);
        return (J) this;
    }

    /**
     * Binds the snap attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSnap(String variableName) {
        addAttribute("[snap]", variableName);
        return (J) this;
    }

    /**
     * Binds the snapThreshold attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSnapThreshold(String variableName) {
        addAttribute("[snap-threshold]", variableName);
        return (J) this;
    }

    /**
     * Binds the disabled attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindDisabled(String variableName) {
        addAttribute("[disabled]", variableName);
        return (J) this;
    }

    /**
     * Binds the primary attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindPrimary(String variableName) {
        addAttribute("[primary]", variableName);
        return (J) this;
    }

    /**
     * Binds the min style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindMin(String variableName) {
        addAttribute("[style.--min]", variableName);
        return (J) this;
    }

    /**
     * Binds the max style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindMax(String variableName) {
        addAttribute("[style.--max]", variableName);
        return (J) this;
    }

    /**
     * Binds the dividerColor style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindDividerColor(String variableName) {
        addAttribute("[style.--divider-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the dividerWidth style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindDividerWidth(String variableName) {
        addAttribute("[style.--divider-width]", variableName);
        return (J) this;
    }

    /**
     * Binds the dividerHitArea style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindDividerHitArea(String variableName) {
        addAttribute("[style.--divider-hit-area]", variableName);
        return (J) this;
    }
}
