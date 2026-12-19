package com.jwebmp.webawesome.components.checkbox;

import com.jwebmp.webawesome.components.SpaceTokenCapable;
import com.jwebmp.webawesome.components.FocusTokenCapable;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.webawesome.components.Size;
import lombok.Getter;
/**
 * The WaCheckbox component represents a checkbox input element.
 * It supports various states like checked, disabled, required, and indeterminate.
 * It also supports form integration, custom styling, and programmatic control.
 */
@Getter
@NgImportReference(value = "WaCheckboxDirective", reference = "angular-awesome")
@NgImportModule("WaCheckboxDirective")
public class WaCheckbox<J extends WaCheckbox<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, FocusTokenCapable<J>, ComponentGroupTokenCapable<J> {
    /**
     * Determines if the checkbox is checked
     */
    private Boolean checked;

    /**
     * Disables the checkbox
     */
    private Boolean disabled;

    /**
     * Sets checkbox to indeterminate state
     */
    private Boolean indeterminate;

    /**
     * Marks checkbox as required
     */
    private Boolean required;

    /**
     * Controls the size of the checkbox
     */
    private Size size;

    /**
     * Descriptive hint text
     */
    private String hint;

    /**
     * Value attribute for the checkbox
     */
    private String value;

    /**
     * Link to external form by ID
     */
    private String form;

    /**
     * The checkbox's background color
     */
    private String backgroundColor;

    /**
     * The checkbox's background color when checked
     */
    private String backgroundColorChecked;

    /**
     * The color of the checkbox's borders
     */
    private String borderColor;

    /**
     * The color of the checkbox's borders when checked
     */
    private String borderColorChecked;

    /**
     * The radius of the checkbox's corners
     */
    private String borderRadius;

    /**
     * The style of the checkbox's borders
     */
    private String borderStyle;

    /**
     * The width of the checkbox's borders
     */
    private String borderWidth;

    /**
     * The shadow effects around the edges of the checkbox
     */
    private String boxShadow;

    /**
     * The color of the checkbox's icon
     */
    private String checkedIconColor;

    /**
     * The size of the checkbox
     */
    private String toggleSize;

    /**
     * Creates a new WaCheckbox component
     */
    @SuppressWarnings("unchecked")
    public J setChecked(Boolean checked) {
        this.checked = checked;
        return (J) this;
    }

    /**
     * Sets the disabled property: disables the checkbox.
     *
     * @param disabled disables the checkbox
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the indeterminate property: sets checkbox to indeterminate state.
     *
     * @param indeterminate sets checkbox to indeterminate state
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIndeterminate(Boolean indeterminate) {
        this.indeterminate = indeterminate;
        return (J) this;
    }

    /**
     * Sets the required property: marks checkbox as required.
     *
     * @param required marks checkbox as required
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRequired(Boolean required) {
        this.required = required;
        return (J) this;
    }

    /**
     * Sets the size property: controls the size of the checkbox.
     *
     * @param size controls the size of the checkbox
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the hint property: descriptive hint text.
     *
     * @param hint descriptive hint text
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHint(String hint) {
        this.hint = hint;
        return (J) this;
    }

    /**
     * Sets the value property: value attribute for the checkbox.
     *
     * @param value value attribute for the checkbox
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setValue(String value) {
        this.value = value;
        return (J) this;
    }

    /**
     * Sets the form property: link to external form by ID.
     *
     * @param form link to external form by ID
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setForm(String form) {
        this.form = form;
        return (J) this;
    }

    /**
     * Sets the background color property: the checkbox's background color.
     *
     * @param backgroundColor the checkbox's background color
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
        return (J) this;
    }

    /**
     * Sets the background color checked property: the checkbox's background color when checked.
     *
     * @param backgroundColorChecked the checkbox's background color when checked
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBackgroundColorChecked(String backgroundColorChecked) {
        this.backgroundColorChecked = backgroundColorChecked;
        return (J) this;
    }

    /**
     * Sets the border color property: the color of the checkbox's borders.
     *
     * @param borderColor the color of the checkbox's borders
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderColor(String borderColor) {
        this.borderColor = borderColor;
        return (J) this;
    }

    /**
     * Sets the border color checked property: the color of the checkbox's borders when checked.
     *
     * @param borderColorChecked the color of the checkbox's borders when checked
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderColorChecked(String borderColorChecked) {
        this.borderColorChecked = borderColorChecked;
        return (J) this;
    }

    /**
     * Sets the border radius property: the radius of the checkbox's corners.
     *
     * @param borderRadius the radius of the checkbox's corners
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderRadius(String borderRadius) {
        this.borderRadius = borderRadius;
        return (J) this;
    }

    /**
     * Sets the border style property: the style of the checkbox's borders.
     *
     * @param borderStyle the style of the checkbox's borders
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderStyle(String borderStyle) {
        this.borderStyle = borderStyle;
        return (J) this;
    }

    /**
     * Sets the border width property: the width of the checkbox's borders.
     *
     * @param borderWidth the width of the checkbox's borders
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBorderWidth(String borderWidth) {
        this.borderWidth = borderWidth;
        return (J) this;
    }

    /**
     * Sets the box shadow property: the shadow effects around the edges of the checkbox.
     *
     * @param boxShadow the shadow effects around the edges of the checkbox
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBoxShadow(String boxShadow) {
        this.boxShadow = boxShadow;
        return (J) this;
    }

    /**
     * Sets the checked icon color property: the color of the checkbox's icon.
     *
     * @param checkedIconColor the color of the checkbox's icon
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setCheckedIconColor(String checkedIconColor) {
        this.checkedIconColor = checkedIconColor;
        return (J) this;
    }

    /**
     * Sets the toggle size property: the size of the checkbox.
     *
     * @param toggleSize the size of the checkbox
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setToggleSize(String toggleSize) {
        this.toggleSize = toggleSize;
        return (J) this;
    }

    public WaCheckbox() {
        setTag("wa-checkbox");
    }

    /**
     * Creates a new WaCheckbox component with the specified text
     *
     * @param text The text to display next to the checkbox
     */
    public WaCheckbox(String text) {
        this();
        add(new Paragraph<>(text).setTextOnly(true));
    }

    /**
     * Programmatically focuses checkbox
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J focus() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /**
     * Removes focus from checkbox
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J blur() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /**
     * Programmatically clicks the checkbox
     *
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J click() {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    /**
     * Sets custom validity message
     *
     * @param message The custom validity message
     * @return This object for method chaining
     */
    @SuppressWarnings("unchecked")
    public J setCustomValidity(String message) {
        // This would be implemented in JavaScript in the actual component
        // Here we just provide the method signature for documentation
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (checked != null && checked) {
                addAttribute("checked", "");
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (indeterminate != null && indeterminate) {
                addAttribute("indeterminate", "");
            }
            if (required != null && required) {
                addAttribute("required", "");
            }
            if (size != null) {
                addAttribute("size", size.toString().toLowerCase());
            }
            if (!Strings.isNullOrEmpty(hint)) {
                addAttribute("hint", hint);
            }
            if (!Strings.isNullOrEmpty(value)) {
                addAttribute("value", value);
            }
            if (!Strings.isNullOrEmpty(getName())) {
                String defaultName = getClass().getName().replace('.', '_');
                if (!getName().equals(defaultName)) {
                    addAttribute("name", getName());
                }
            }
            if (!Strings.isNullOrEmpty(form)) {
                addAttribute("form", form);
            }

            // Apply CSS custom properties
            if (!Strings.isNullOrEmpty(backgroundColor)) {
                addStyle("--background-color", backgroundColor);
            }
            if (!Strings.isNullOrEmpty(backgroundColorChecked)) {
                addStyle("--background-color-checked", backgroundColorChecked);
            }
            if (!Strings.isNullOrEmpty(borderColor)) {
                addStyle("--border-color", borderColor);
            }
            if (!Strings.isNullOrEmpty(borderColorChecked)) {
                addStyle("--border-color-checked", borderColorChecked);
            }
            if (!Strings.isNullOrEmpty(borderRadius)) {
                addStyle("--border-radius", borderRadius);
            }
            if (!Strings.isNullOrEmpty(borderStyle)) {
                addStyle("--border-style", borderStyle);
            }
            if (!Strings.isNullOrEmpty(borderWidth)) {
                addStyle("--border-width", borderWidth);
            }
            if (!Strings.isNullOrEmpty(boxShadow)) {
                addStyle("--box-shadow", boxShadow);
            }
            if (!Strings.isNullOrEmpty(checkedIconColor)) {
                addStyle("--checked-icon-color", checkedIconColor);
            }
            if (!Strings.isNullOrEmpty(toggleSize)) {
                addStyle("--toggle-size", toggleSize);
            }
        }
        super.init();
    }

    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName) {
        com.jwebmp.webawesome.components.WaTemplate.forms(this);
        addAttribute("[(ngModel)]", variableName);
        return (J) this;
    }
}
