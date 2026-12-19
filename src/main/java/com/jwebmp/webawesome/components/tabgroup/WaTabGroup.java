package com.jwebmp.webawesome.components.tabgroup;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;
/**
 * The WaTabGroup component organizes content into panels, showing one at a time.
 * Tabs are linked to panels via the panel and name attributes.
 * It supports features like different placements, activation modes, and custom styling.
 * <p>
 * This component renders as a wa-tab-group HTML element and supports various customization options
 * through properties and CSS custom properties.
 */
@Getter
public class WaTabGroup<J extends WaTabGroup<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>, SpaceTokenCapable<J>, ComponentGroupTokenCapable<J> {
    /**
     * Name of the currently active tab panel
     */
    private String active;

    /**
     * Position of tabs (top, bottom, start, end)
     */
    private TabPlacement placement;

    /**
     * Keyboard activation behavior (auto, manual)
     */
    private TabActivation activation;

    /**
     * Whether to disable scroll arrows
     */
    private Boolean noScrollControls;

    /**
     * Color of the active tab indicator
     */
    private String indicatorColor;

    /**
     * Color of the track
     */
    private String trackColor;

    /**
     * Width of the track
     */
    private String trackWidth;

    /**
     * Creates a new WaTabGroup with the tag "wa-tab-group"
     */
    @SuppressWarnings("unchecked")
    public J setActive(String active) {
        this.active = active;
        return (J) this;
    }

    /**
     * Sets the placement property: position of tabs (top, bottom, start, end).
     *
     * @param placement position of tabs (top, bottom, start, end)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPlacement(TabPlacement placement) {
        this.placement = placement;
        return (J) this;
    }

    /**
     * Sets the activation property: keyboard activation behavior (auto, manual).
     *
     * @param activation keyboard activation behavior (auto, manual)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setActivation(TabActivation activation) {
        this.activation = activation;
        return (J) this;
    }

    /**
     * Sets the no scroll controls property: whether to disable scroll arrows.
     *
     * @param noScrollControls whether to disable scroll arrows
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setNoScrollControls(Boolean noScrollControls) {
        this.noScrollControls = noScrollControls;
        return (J) this;
    }

    /**
     * Sets the indicator color property: color of the active tab indicator.
     *
     * @param indicatorColor color of the active tab indicator
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIndicatorColor(String indicatorColor) {
        this.indicatorColor = indicatorColor;
        return (J) this;
    }

    /**
     * Sets the track color property: color of the track.
     *
     * @param trackColor color of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackColor(String trackColor) {
        this.trackColor = trackColor;
        return (J) this;
    }

    /**
     * Sets the track width property: width of the track.
     *
     * @param trackWidth width of the track
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTrackWidth(String trackWidth) {
        this.trackWidth = trackWidth;
        return (J) this;
    }

    public WaTabGroup() {
        setTag("wa-tab-group");
    }

    /**
     * Adds a tab and panel to the tab group
     *
     * @param panelId The id of the panel
     * @param tabText The text to display in the tab
     * @param active  Whether this panel should be active
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J addTab(String panelId, String tabText, boolean active) {
        WaTab<?> tab = new WaTab<>();
        tab.setPanel(panelId);
        tab.setText(tabText);

        WaTabPanel<?> panel = new WaTabPanel<>();
        panel.setName(panelId);

        if (active) {
            this.active = panelId;
        }

        add(tab);
        add(panel);
        return (J) this;
    }

    /**
     * Adds a tab and panel to the tab group
     *
     * @param tab    The tab to add
     * @param panel  The panel to add
     * @param active Whether this panel should be active
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J addTab(WaTab<?> tab, WaTabPanel<?> panel, boolean active) {
        if (active) {
            this.active = panel.getName();
        }

        add(tab);
        add(panel);
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {

            addConfiguration(AnnotationUtils.getNgImportModule("WaTabGroupComponent"));
            addConfiguration(AnnotationUtils.getNgImportModule("WaTabPanelComponent"));
            addConfiguration(AnnotationUtils.getNgImportModule("WaTabComponent"));
            addConfiguration(AnnotationUtils.getNgImportReference("WaTabGroupComponent", "angular-awesome"));
            addConfiguration(AnnotationUtils.getNgImportReference("WaTabPanelComponent", "angular-awesome"));
            addConfiguration(AnnotationUtils.getNgImportReference("WaTabComponent", "angular-awesome"));

            if (!Strings.isNullOrEmpty(active)) {
                addAttribute("active", active);
            }
            if (placement != null) {
                addAttribute("placement", placement.toString());
            }
            if (activation != null) {
                addAttribute("activation", activation.toString());
            }
            if (noScrollControls != null && noScrollControls) {
                addAttribute("without-scroll-controls", "");
            }
            if (!Strings.isNullOrEmpty(indicatorColor)) {
                addStyle("--indicator-color", indicatorColor);
            }
            if (!Strings.isNullOrEmpty(trackColor)) {
                addStyle("--track-color", trackColor);
            }
            if (!Strings.isNullOrEmpty(trackWidth)) {
                addStyle("--track-width", trackWidth);
            }
        }
        super.init();
    }

    /**
     * Binds the active attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindActive(String variableName) {
        com.jwebmp.webawesome.components.WaTemplate.forms(this);
        addAttribute("[(ngModel)]", variableName);
        return (J) this;
    }

    /**
     * Binds the placement attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindPlacement(String variableName) {
        addAttribute("[placement]", variableName);
        return (J) this;
    }

    /**
     * Binds the activation attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindActivation(String variableName) {
        addAttribute("[activation]", variableName);
        return (J) this;
    }

    /**
     * Binds the noScrollControls attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindNoScrollControls(String variableName) {
        addAttribute("[withoutScrollControls]", variableName);
        return (J) this;
    }

    /**
     * Binds the indicatorColor style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindIndicatorColor(String variableName) {
        addAttribute("[style.--indicator-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the trackColor style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindTrackColor(String variableName) {
        addAttribute("[style.--track-color]", variableName);
        return (J) this;
    }

    /**
     * Binds the trackWidth style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindTrackWidth(String variableName) {
        addAttribute("[style.--track-width]", variableName);
        return (J) this;
    }
}
