package com.jwebmp.webawesome.components.select;

import com.jwebmp.webawesome.components.BorderTokenCapable;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.jwebmp.webawesome.components.TypographyTokenCapable;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.Size;
import lombok.Getter;
/**
 * The WaSelect component is a dropdown select control that allows users to choose from a list of options.
 * It supports features like labeling, hints, placeholder, multiple selection, and custom styling.
 * <p>
 * Attributes:
 * - `value`: Bound via ngModel, corresponds to the value attribute
 * - `label`: Sets the label of the select
 * - `hint`: Provides additional guidance to the user
 * - `placeholder`: Placeholder when no option is selected
 * - `appearance`: Changes visual style (outlined, filled)
 * - `pill`: Applies pill-style rounded borders
 * - `clearable`: Shows a clear button when an option is selected
 * - `disabled`: Disables the select control
 * - `multiple`: Enables multiple selection
 * - `size`: Sets size variant (small, medium, large)
 * - `placement`: Preferred dropdown position (top, bottom)
 * - `required`: Enables HTML form validation
 * - `maxOptionsVisible`: Controls how many selected tags are visible when multiple is true
 * - `form`: Form association when outside a form
 * <p>
 * Events:
 * - `inputEvent`: Fires when the user selects an option
 * - `changeEvent`: Fires when the value changes
 * - `focusEvent`: Fires on focus
 * - `blurEvent`: Fires on blur
 * - `clearEvent`: Emitted when the clear button is clicked
 * - `showEvent`: Emitted when the dropdown opens
 * - `afterShowEvent`: After the dropdown is fully opened
 * - `hideEvent`: Emitted when the dropdown closes
 * - `afterHideEvent`: After the dropdown is fully closed
 * - `invalidEvent`: When constraint validation fails
 * <p>
 * Styling Properties:
 * - `backgroundColor`: Sets the --background-color CSS property
 * - `borderColor`: Sets the --border-color CSS property
 * - `borderWidth`: Sets the --border-width CSS property
 * - `boxShadow`: Sets the --box-shadow CSS property
 * - `backgroundColorCurrent`: Sets the --background-color-current CSS property
 * - `backgroundColorHover`: Sets the --background-color-hover CSS property
 * - `textColorCurrent`: Sets the --text-color-current CSS property
 * - `textColorHover`: Sets the --text-color-hover CSS property
 * <p>
 * Usage examples:
 * <pre>
 * // Basic select
 * WaSelect select = new WaSelect();
 * select.setLabel("Choose an option");
 * select.add(new WaSelectOption().setValue("option1").setText("Option 1"));
 * select.add(new WaSelectOption().setValue("option2").setText("Option 2"));
 *
 * // Select with multiple selection
 * WaSelect multiSelect = new WaSelect();
 * multiSelect.setLabel("Choose multiple options");
 * multiSelect.setMultiple(true);
 * multiSelect.setMaxOptionsVisible(3);
 * multiSelect.add(new WaSelectOption().setValue("option1").setText("Option 1"));
 * multiSelect.add(new WaSelectOption().setValue("option2").setText("Option 2"));
 *
 * // Select with custom styling
 * WaSelect styledSelect = new WaSelect();
 * styledSelect.setLabel("Custom styled select");
 * styledSelect.setAppearance(SelectAppearance.Filled);
 * styledSelect.setPill(true);
 * styledSelect.setBackgroundColor("#f8f9fa");
 * styledSelect.setBorderColor("#6c757d");
 * </pre>
 */
@Getter
@NgImportReference(value = "WaSelectWrapperComponent", reference = "angular-awesome")
@NgImportModule("WaSelectWrapperComponent")
public class WaSelect<J extends WaSelect<J>> extends DivSimple<J>
        implements BorderTokenCapable<J>,
                SpaceTokenCapable<J>,
                FocusTokenCapable<J>,
                TypographyTokenCapable<J>,
                ComponentGroupTokenCapable<J> {
    /**
     * Hint text to display below the select
     */
    private String hint;

    /**
     * Label text to display above the select
     */
    private String label;

    /**
     * Placeholder text to display when no option is selected
     */
    private String placeholder;

    /**
     * Whether to show a clear button when an option is selected
     */
    private Boolean clearable;

    /**
     * Visual appearance style (outlined or filled)
     */
    private SelectAppearance appearance;

    /**
     * Whether to apply pill-style rounded borders
     */
    private Boolean pill;

    /**
     * Whether the select is disabled
     */
    private Boolean disabled;

    /**
     * Whether multiple options can be selected
     */
    private Boolean multiple;

    /**
     * Whether the select is required for form validation
     */
    private Boolean required;

    /**
     * ID of the associated form when the select is outside a {@code <form>} element.
     */
    private String form;

    /**
     * Maximum number of visible selected options when multiple is true
     */
    private Integer maxOptionsVisible;

    /**
     * Size variant (small, medium, large)
     */
    private Size size;

    /**
     * Preferred dropdown position (top or bottom)
     */
    private SelectPlacement placement;

    /**
     * Component to display before the select text
     */
    private IComponentHierarchyBase<?, ?> start;

    /**
     * Component to display after the select text
     */
    private IComponentHierarchyBase<?, ?> end;

    /**
     * Event handler for when the user selects an option
     */
    private String inputEvent;

    /**
     * Event handler for when the value changes
     */
    private String changeEvent;

    /**
     * Event handler for when the select gains focus
     */
    private String focusEvent;

    /**
     * Event handler for when the select loses focus
     */
    private String blurEvent;

    /**
     * Event handler for when the clear button is clicked
     */
    private String clearEvent;

    /**
     * Event handler for when the dropdown opens
     */
    private String showEvent;

    /**
     * Event handler for after the dropdown is fully opened
     */
    private String afterShowEvent;

    /**
     * Event handler for when the dropdown closes
     */
    private String hideEvent;

    /**
     * Event handler for after the dropdown is fully closed
     */
    private String afterHideEvent;

    /**
     * Event handler for when constraint validation fails
     */
    private String invalidEvent;

    /**
     * Background color of the select
     */
    private String backgroundColor;

    /**
     * Border color of the select
     */
    private String borderColor;

    /**
     * Border width of the select
     */
    private String borderWidth;

    /**
     * Box shadow of the select
     */
    private String boxShadow;

    /**
     * Background color when an option is selected
     */
    private String backgroundColorCurrent;

    /**
     * Background color when hovering over an option
     */
    private String backgroundColorHover;

    /**
     * Text color when an option is selected
     */
    private String textColorCurrent;

    /**
     * Text color when hovering over an option
     */
    private String textColorHover;

    /**
     * A space delimited list of values to set as the selected options.
     */
    private String value;

    /**
     * Whether the dropdown is open.
     */
    private Boolean open;

    /**
     * Whether to render the label slot.
     */
    private Boolean withLabel;

    /**
     * Whether to render the hint slot.
     */
    private Boolean withHint;

    /**
     * Creates a new WaSelect with the tag "wa-select-wrapper"
     */
    @SuppressWarnings("unchecked")
    public J setHint(String hint) {
        this.hint = hint;
        return (J) this;
    }

    /**
     * Sets the label property: label text to display above the select.
     *
     * @param label label text to display above the select
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the placeholder property: placeholder text to display when no option is selected.
     *
     * @param placeholder placeholder text to display when no option is selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        return (J) this;
    }

    /**
     * Sets the clearable property: whether to show a clear button when an option is selected.
     *
     * @param clearable whether to show a clear button when an option is selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setClearable(Boolean clearable) {
        this.clearable = clearable;
        return (J) this;
    }

    /**
     * Sets the appearance property: visual appearance style (outlined or filled).
     *
     * @param appearance visual appearance style (outlined or filled)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAppearance(SelectAppearance appearance) {
        this.appearance = appearance;
        return (J) this;
    }

    /**
     * Sets the pill property: whether to apply pill-style rounded borders.
     *
     * @param pill whether to apply pill-style rounded borders
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPill(Boolean pill) {
        this.pill = pill;
        return (J) this;
    }

    /**
     * Sets the disabled property: whether the select is disabled.
     *
     * @param disabled whether the select is disabled
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the multiple property: whether multiple options can be selected.
     *
     * @param multiple whether multiple options can be selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMultiple(Boolean multiple) {
        this.multiple = multiple;
        return (J) this;
    }

    /**
     * Sets the required property: whether the select is required for form validation.
     *
     * @param required whether the select is required for form validation
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRequired(Boolean required) {
        this.required = required;
        return (J) this;
    }

    @SuppressWarnings("unchecked")
    public J setForm(String form) {
        this.form = form;
        return (J) this;
    }

    /**
     * Sets the max options visible property: maximum number of visible selected options when multiple is true.
     *
     * @param maxOptionsVisible maximum number of visible selected options when multiple is true
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setMaxOptionsVisible(Integer maxOptionsVisible) {
        this.maxOptionsVisible = maxOptionsVisible;
        return (J) this;
    }

    /**
     * Sets the size property: size variant (small, medium, large).
     *
     * @param size size variant (small, medium, large)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the placement property: preferred dropdown position (top or bottom).
     *
     * @param placement preferred dropdown position (top or bottom)
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setPlacement(SelectPlacement placement) {
        this.placement = placement;
        return (J) this;
    }

    /**
     * Sets the start property: component to display before the select text.
     *
     * @param start component to display before the select text
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStart(IComponentHierarchyBase<?, ?> start) {
        this.start = start;
        return (J) this;
    }

    /**
     * Sets the end property: component to display after the select text.
     *
     * @param end component to display after the select text
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setEnd(IComponentHierarchyBase<?, ?> end) {
        this.end = end;
        return (J) this;
    }

    /**
     * Sets the input event property: event handler for when the user selects an option.
     *
     * @param inputEvent event handler for when the user selects an option
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInputEvent(String inputEvent) {
        this.inputEvent = inputEvent;
        return (J) this;
    }

    /**
     * Sets the change event property: event handler for when the value changes.
     *
     * @param changeEvent event handler for when the value changes
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setChangeEvent(String changeEvent) {
        this.changeEvent = changeEvent;
        return (J) this;
    }

    /**
     * Sets the focus event property: event handler for when the select gains focus.
     *
     * @param focusEvent event handler for when the select gains focus
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFocusEvent(String focusEvent) {
        this.focusEvent = focusEvent;
        return (J) this;
    }

    /**
     * Sets the blur event property: event handler for when the select loses focus.
     *
     * @param blurEvent event handler for when the select loses focus
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBlurEvent(String blurEvent) {
        this.blurEvent = blurEvent;
        return (J) this;
    }

    /**
     * Sets the clear event property: event handler for when the clear button is clicked.
     *
     * @param clearEvent event handler for when the clear button is clicked
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setClearEvent(String clearEvent) {
        this.clearEvent = clearEvent;
        return (J) this;
    }

    /**
     * Sets the show event property: event handler for when the dropdown opens.
     *
     * @param showEvent event handler for when the dropdown opens
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setShowEvent(String showEvent) {
        this.showEvent = showEvent;
        return (J) this;
    }

    /**
     * Sets the after show event property: event handler for after the dropdown is fully opened.
     *
     * @param afterShowEvent event handler for after the dropdown is fully opened
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAfterShowEvent(String afterShowEvent) {
        this.afterShowEvent = afterShowEvent;
        return (J) this;
    }

    /**
     * Sets the hide event property: event handler for when the dropdown closes.
     *
     * @param hideEvent event handler for when the dropdown closes
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHideEvent(String hideEvent) {
        this.hideEvent = hideEvent;
        return (J) this;
    }

    /**
     * Sets the after hide event property: event handler for after the dropdown is fully closed.
     *
     * @param afterHideEvent event handler for after the dropdown is fully closed
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setAfterHideEvent(String afterHideEvent) {
        this.afterHideEvent = afterHideEvent;
        return (J) this;
    }

    /**
     * Sets the invalid event property: event handler for when constraint validation fails.
     *
     * @param invalidEvent event handler for when constraint validation fails
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInvalidEvent(String invalidEvent) {
        this.invalidEvent = invalidEvent;
        return (J) this;
    }

    /**
     * Sets the background color property: background color of the select.
     *
     * @param backgroundColor background color of the select
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return (J) this;
    }

    /**
     * Sets the border color property: border color of the select.
     *
     * @param borderColor border color of the select
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderColor(String borderColor) {
        this.borderColor = borderColor;
        return (J) this;
    }

    /**
     * Sets the border width property: border width of the select.
     *
     * @param borderWidth border width of the select
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderWidth(String borderWidth) {
        this.borderWidth = borderWidth;
        return (J) this;
    }

    /**
     * Sets the box shadow property: box shadow of the select.
     *
     * @param boxShadow box shadow of the select
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBoxShadow(String boxShadow) {
        this.boxShadow = boxShadow;
        return (J) this;
    }

    /**
     * Sets the background color current property: background color when an option is selected.
     *
     * @param backgroundColorCurrent background color when an option is selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColorCurrent(String backgroundColorCurrent) {
        this.backgroundColorCurrent = backgroundColorCurrent;
        return (J) this;
    }

    /**
     * Sets the background color hover property: background color when hovering over an option.
     *
     * @param backgroundColorHover background color when hovering over an option
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColorHover(String backgroundColorHover) {
        this.backgroundColorHover = backgroundColorHover;
        return (J) this;
    }

    /**
     * Sets the text color current property: text color when an option is selected.
     *
     * @param textColorCurrent text color when an option is selected
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTextColorCurrent(String textColorCurrent) {
        this.textColorCurrent = textColorCurrent;
        return (J) this;
    }

    /**
     * Sets the text color hover property: text color when hovering over an option.
     *
     * @param textColorHover text color when hovering over an option
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setTextColorHover(String textColorHover) {
        this.textColorHover = textColorHover;
        return (J) this;
    }

    /**
     * Sets the value property: A space delimited list of values to set as the selected options.
     *
     * @param value A space delimited list of values to set as the selected options
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setValue(String value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the open property: whether the dropdown is open.
     *
     * @param open whether the dropdown is open
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOpen(Boolean open) {
        this.open = open;
        return (J) this;
    }

    /**
     * Sets the with label property: whether to render the label slot.
     *
     * @param withLabel whether to render the label slot
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithLabel(Boolean withLabel) {
        this.withLabel = withLabel;
        return (J) this;
    }

    /**
     * Sets the with hint property: whether to render the hint slot.
     *
     * @param withHint whether to render the hint slot
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithHint(Boolean withHint) {
        this.withHint = withHint;
        return (J) this;
    }

    public WaSelect() {
        setTag("wa-select");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(hint)) {
                addAttribute("hint", hint);
            }
            if (!Strings.isNullOrEmpty(label)) {
                addAttribute("label", label);
            }
            if (!Strings.isNullOrEmpty(placeholder)) {
                addAttribute("placeholder", placeholder);
            }
            if (clearable != null && clearable) {
                addAttribute("with-clear", "");
            }
            if (appearance != null) {
                addAttribute("appearance", appearance.toString());
            }
            if (pill != null && pill) {
                addAttribute("pill", "");
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (multiple != null && multiple) {
                addAttribute("multiple", "");
            }
            if (required != null && required) {
                addAttribute("required", "");
            }
            if (!Strings.isNullOrEmpty(form)) {
                addAttribute("form", form);
            }
            if (maxOptionsVisible != null) {
                addAttribute("max-options-visible", maxOptionsVisible.toString());
            }
            if (size != null) {
                addAttribute("size", size.toString().toLowerCase());
            }
            if (placement != null) {
                addAttribute("placement", placement.toString());
            }
            if (!Strings.isNullOrEmpty(value)) {
                addAttribute("value", value);
            }
            if (!Strings.isNullOrEmpty(getName())) {
                addAttribute("name", getName());
            }
            if (open != null && open) {
                addAttribute("open", "");
            }
            if (withLabel != null && withLabel) {
                addAttribute("with-label", "");
            }
            if (withHint != null && withHint) {
                addAttribute("with-hint", "");
            }

            if (start != null) {
                start.asAttributeBase().addAttribute("slot", "start");
                add(0, start);
            }
            if (end != null) {
                end.asAttributeBase().addAttribute("slot", "end");
                add(end);
            }

            // Add event handlers
            if (!Strings.isNullOrEmpty(inputEvent)) {
                addAttribute("(input)", inputEvent);
            }
            if (!Strings.isNullOrEmpty(changeEvent)) {
                addAttribute("(change)", changeEvent);
            }
            if (!Strings.isNullOrEmpty(focusEvent)) {
                addAttribute("(focus)", focusEvent);
            }
            if (!Strings.isNullOrEmpty(blurEvent)) {
                addAttribute("(blur)", blurEvent);
            }
            if (!Strings.isNullOrEmpty(clearEvent)) {
                addAttribute("(wa-clear)", clearEvent);
            }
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
            if (!Strings.isNullOrEmpty(invalidEvent)) {
                addAttribute("(wa-invalid)", invalidEvent);
            }

            // Add CSS custom properties
            if (!Strings.isNullOrEmpty(backgroundColor)) {
                addStyle("--background-color", backgroundColor);
            }
            if (!Strings.isNullOrEmpty(borderColor)) {
                addStyle("--border-color", borderColor);
            }
            if (!Strings.isNullOrEmpty(borderWidth)) {
                addStyle("--border-width", borderWidth);
            }
            if (!Strings.isNullOrEmpty(boxShadow)) {
                addStyle("--box-shadow", boxShadow);
            }
            if (!Strings.isNullOrEmpty(backgroundColorCurrent)) {
                addStyle("--background-color-current", backgroundColorCurrent);
            }
            if (!Strings.isNullOrEmpty(backgroundColorHover)) {
                addStyle("--background-color-hover", backgroundColorHover);
            }
            if (!Strings.isNullOrEmpty(textColorCurrent)) {
                addStyle("--text-color-current", textColorCurrent);
            }
            if (!Strings.isNullOrEmpty(textColorHover)) {
                addStyle("--text-color-hover", textColorHover);
            }
        }
        super.init();
    }

    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName) {
        addAttribute("[(ngModel)]", variableName);
        addConfiguration(AnnotationUtils.getNgImportReference("FormsModule", "@angular/forms"));
        addConfiguration(AnnotationUtils.getNgImportModule("FormsModule"));
        return (J) this;
    }
}
