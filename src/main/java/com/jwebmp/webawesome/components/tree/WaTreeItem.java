package com.jwebmp.webawesome.components.tree;

import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.icon.WaIcon;
import lombok.Getter;

/**
 * The WaTreeItem component represents an item in a tree structure.
 * It can contain other tree items to create a hierarchical structure.
 * <p>
 * This component renders as a wa-tree-item HTML element and supports various customization options
 * through properties like expanded, selected, disabled, and lazy.
 */
@Getter
@NgImportReference(value = "WaTreeItemDirective", reference = "angular-awesome")
@NgImportModule("WaTreeItemDirective")
public class WaTreeItem<J extends WaTreeItem<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, FocusTokenCapable<J> {
    /**
     * Whether the item is initially selected
     */
    private Boolean selected;

    /**
     * Whether the item is initially expanded
     */
    private Boolean expanded;

    /**
     * Disables interaction with the item
     */
    private Boolean disabled;

    /**
     * Enables lazy loading
     */
    private Boolean lazyLoading;

    /**
     * Custom icon when item is expanded
     */
    private WaIcon<?> expandIcon;

    /**
     * Custom icon when item is collapsed
     */
    private WaIcon<?> collapseIcon;

    /**
     * Background color when item is selected
     */
    private String selectionBackgroundColor;

    /**
     * Color of the selection indicator
     */
    private String selectionIndicatorColor;

    /**
     * Color of the expand button
     */
    private String expandButtonColor;

    /**
     * Duration of the show animation
     */
    private String showDuration;

    /**
     * Duration of the hide animation
     */
    private String hideDuration;

    /**
     * Creates a new WaTreeItem with the tag "wa-tree-item"
     */
    public WaTreeItem() {
        setTag("wa-tree-item");
        setRenderTextBeforeChildren(true);
    }

    /**
     * Sets the selected property: whether the item is initially selected.
     *
     * @param selected whether the item is initially selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSelected(Boolean selected) {
        this.selected = selected;
        return (J) this;
    }

    /**
     * Sets the expanded property: whether the item is initially expanded.
     *
     * @param expanded whether the item is initially expanded
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setExpanded(Boolean expanded) {
        this.expanded = expanded;
        return (J) this;
    }

    /**
     * Sets the disabled property: disables interaction with the item.
     *
     * @param disabled disables interaction with the item
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the lazy loading property: enables lazy loading.
     *
     * @param lazyLoading enables lazy loading
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLazyLoading(Boolean lazyLoading) {
        this.lazyLoading = lazyLoading;
        return (J) this;
    }

    /**
     * Sets the expand icon property: custom icon when item is expanded.
     *
     * @param expandIcon custom icon when item is expanded
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setExpandIcon(WaIcon<?> expandIcon) {
        this.expandIcon = expandIcon;
        return (J) this;
    }

    /**
     * Sets the collapse icon property: custom icon when item is collapsed.
     *
     * @param collapseIcon custom icon when item is collapsed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setCollapseIcon(WaIcon<?> collapseIcon) {
        this.collapseIcon = collapseIcon;
        return (J) this;
    }

    /**
     * Sets the selection background color property: background color when item is selected.
     *
     * @param selectionBackgroundColor background color when item is selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSelectionBackgroundColor(String selectionBackgroundColor) {
        this.selectionBackgroundColor = selectionBackgroundColor;
        return (J) this;
    }

    /**
     * Sets the selection indicator color property: color of the selection indicator.
     *
     * @param selectionIndicatorColor color of the selection indicator
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSelectionIndicatorColor(String selectionIndicatorColor) {
        this.selectionIndicatorColor = selectionIndicatorColor;
        return (J) this;
    }

    /**
     * Sets the expand button color property: color of the expand button.
     *
     * @param expandButtonColor color of the expand button
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setExpandButtonColor(String expandButtonColor) {
        this.expandButtonColor = expandButtonColor;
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

    /**
     * Adds a child WaTreeItem to this WaTreeItem
     *
     * @param child The child WaTreeItem to add
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J add(WaTreeItem<?> child) {
        super.add(child);
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (selected != null && selected) {
                addAttribute("selected", "");
            }
            if (expanded != null && expanded) {
                addAttribute("expanded", "");
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (lazyLoading != null && lazyLoading) {
                addAttribute("lazy", "");
            }
            if (expandIcon != null) {
                expandIcon.addAttribute("slot", "expand-icon");
                add(expandIcon);
            }
            if (collapseIcon != null) {
                collapseIcon.addAttribute("slot", "collapse-icon");
                add(collapseIcon);
            }
            if (!Strings.isNullOrEmpty(selectionBackgroundColor)) {
                addStyle("--selection-background-color", selectionBackgroundColor);
            }
            if (!Strings.isNullOrEmpty(selectionIndicatorColor)) {
                addStyle("--selection-indicator-color", selectionIndicatorColor);
            }
            if (!Strings.isNullOrEmpty(expandButtonColor)) {
                addStyle("--expand-button-color", expandButtonColor);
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

    /**
     * Binds the selected attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSelected(String variableName) {
        addAttribute("[selected]", variableName);
        return (J) this;
    }

    /**
     * Binds the expanded attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindExpanded(String variableName) {
        addAttribute("[expanded]", variableName);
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
     * Binds the lazy attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindLazyLoading(String variableName) {
        addAttribute("[lazy]", variableName);
        return (J) this;
    }

    /**
     * Binds the selection-background-color style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSelectionBackgroundColor(String variableName) {
        addAttribute("[style.--selection-background-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the selection-indicator-color style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSelectionIndicatorColor(String variableName) {
        addAttribute("[style.--selection-indicator-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the expand-button-color style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindExpandButtonColor(String variableName) {
        addAttribute("[style.--expand-button-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the show-duration style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindShowDuration(String variableName) {
        addAttribute("[style.--show-duration]", variableName);
        return (J) this;
    }

    /**
     * Binds the hide-duration style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindHideDuration(String variableName) {
        addAttribute("[style.--hide-duration]", variableName);
        return (J) this;
    }

    /**
     * Adds a handler for the expand event
     *
     * @param handlerScript The JavaScript to execute when the item starts expanding
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onExpand(String handlerScript) {
        addAttribute("(expand)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the afterExpand event
     *
     * @param handlerScript The JavaScript to execute after item has finished expanding
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onAfterExpand(String handlerScript) {
        addAttribute("(afterExpand)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the collapse event
     *
     * @param handlerScript The JavaScript to execute when the item starts collapsing
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onCollapse(String handlerScript) {
        addAttribute("(collapse)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the afterCollapse event
     *
     * @param handlerScript The JavaScript to execute after item has finished collapsing
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onAfterCollapse(String handlerScript) {
        addAttribute("(afterCollapse)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the lazyChange event
     *
     * @param handlerScript The JavaScript to execute when the lazy state changes
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onLazyChange(String handlerScript) {
        addAttribute("(lazyChange)", handlerScript);
        return (J) this;
    }

    /**
     * Adds a handler for the lazyLoad event
     *
     * @param handlerScript The JavaScript to execute when a lazy item is triggered to expand and needs loading
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J onLazyLoad(String handlerScript) {
        addAttribute("(lazyLoad)", handlerScript);
        return (J) this;
    }
}
