package com.jwebmp.webawesome.components.radio;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.webawesome.components.ComponentGroupTokenCapable;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.SpaceTokenCapable;
import lombok.Getter;

/**
 * Represents a Web Awesome radio group component.
 * This class provides methods to configure the radio group component's attributes.
 */
@Getter
@NgImportReference(value = "WaRadioGroupDirective", reference = "angular-awesome")
@NgImportModule("WaRadioGroupDirective")
public class WaRadioGroup<J extends WaRadioGroup<J>> extends DivSimple<J>
        implements SpaceTokenCapable<J>, ComponentGroupTokenCapable<J> {
    /**
     * The initial value of the radio group.
     * This can be null if not set.
     */
    private String initialValue;

    /**
     * The hint text for the radio group.
     * This can be null if not set.
     */
    private String hint;

    /**
     * The label for the radio group.
     * This can be null if not set.
     */
    private String label;

    /**
     * The orientation of the radio buttons.
     * Valid values: 'horizontal', 'vertical'
     * This can be null if not set.
     */
    private RadioOrientation orientation;

    /**
     * The size of the radio buttons.
     * This can be null if not set.
     */
    private Size size;

    /**
     * Whether the radio group is required.
     * This can be null if not set.
     */
    private Boolean required;

    /**
     * Whether the radio group is disabled.
     * This can be null if not set.
     */
    private Boolean disabled;

    /**
     * SSR-friendly flag for the label.
     * This can be null if not set.
     */
    private Boolean withLabel;

    /**
     * SSR-friendly flag for the hint.
     * This can be null if not set.
     */
    private Boolean withHint;

    /**
     * Custom gap between radio buttons.
     * This can be null if not set.
     */
    private String styleRadiosGap;

    /**
     * Event handler for when the radio group loses focus.
     */
    private String blurEvent;

    /**
     * Event handler for when the radio group gains focus.
     */
    private String focusEvent;

    /**
     * Event handler for when the user inputs a value.
     */
    private String inputEvent;

    /**
     * Event handler for when the selected value changes.
     */
    private String changeEvent;

    /**
     * Event handler for when validation fails.
     */
    private String invalidEvent;

    /**
     * Default constructor for the WaRadioGroup class.
     * Initializes the component with a default tag of `wa-radio-group`.
     */
    @SuppressWarnings("unchecked")
    public J setInitialValue(String initialValue) {
        this.initialValue = initialValue;
        return (J) this;
    }

    /**
     * Sets the hint property: the hint text for the radio group. This can be null if not set.
     *
     * @param hint the hint text for the radio group. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setHint(String hint) {
        this.hint = hint;
        return (J) this;
    }

    /**
     * Sets the label property: the label for the radio group. This can be null if not set.
     *
     * @param label the label for the radio group. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLabel(String label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the orientation property: the orientation of the radio buttons. Valid values: 'horizontal', 'vertical' This can be null if not set.
     *
     * @param orientation the orientation of the radio buttons. Valid values: 'horizontal', 'vertical' This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOrientation(RadioOrientation orientation) {
        this.orientation = orientation;
        return (J) this;
    }

    /**
     * Sets the size property: the size of the radio buttons. This can be null if not set.
     *
     * @param size the size of the radio buttons. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSize(Size size) {
        this.size = size;
        return (J) this;
    }

    /**
     * Sets the required property: whether the radio group is required. This can be null if not set.
     *
     * @param required whether the radio group is required. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRequired(Boolean required) {
        this.required = required;
        return (J) this;
    }

    /**
     * Sets the disabled property: whether the radio group is disabled. This can be null if not set.
     *
     * @param disabled whether the radio group is disabled. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return (J) this;
    }

    /**
     * Sets the with label property: SSR-friendly flag for the label. This can be null if not set.
     *
     * @param withLabel SSR-friendly flag for the label. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithLabel(Boolean withLabel) {
        this.withLabel = withLabel;
        return (J) this;
    }

    /**
     * Sets the with hint property: SSR-friendly flag for the hint. This can be null if not set.
     *
     * @param withHint SSR-friendly flag for the hint. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setWithHint(Boolean withHint) {
        this.withHint = withHint;
        return (J) this;
    }

    /**
     * Sets the style radios gap property: custom gap between radio buttons. This can be null if not set.
     *
     * @param styleRadiosGap custom gap between radio buttons. This can be null if not set
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setStyleRadiosGap(String styleRadiosGap) {
        this.styleRadiosGap = styleRadiosGap;
        return (J) this;
    }

    /**
     * Sets the blur event property: event handler for when the radio group loses focus.
     *
     * @param blurEvent event handler for when the radio group loses focus
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setBlurEvent(String blurEvent) {
        this.blurEvent = blurEvent;
        return (J) this;
    }

    /**
     * Sets the focus event property: event handler for when the radio group gains focus.
     *
     * @param focusEvent event handler for when the radio group gains focus
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFocusEvent(String focusEvent) {
        this.focusEvent = focusEvent;
        return (J) this;
    }

    /**
     * Sets the input event property: event handler for when the user inputs a value.
     *
     * @param inputEvent event handler for when the user inputs a value
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInputEvent(String inputEvent) {
        this.inputEvent = inputEvent;
        return (J) this;
    }

    /**
     * Sets the change event property: event handler for when the selected value changes.
     *
     * @param changeEvent event handler for when the selected value changes
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setChangeEvent(String changeEvent) {
        this.changeEvent = changeEvent;
        return (J) this;
    }

    /**
     * Sets the invalid event property: event handler for when validation fails.
     *
     * @param invalidEvent event handler for when validation fails
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setInvalidEvent(String invalidEvent) {
        this.invalidEvent = invalidEvent;
        return (J) this;
    }

    public WaRadioGroup() {
        setTag("wa-radio-group");
    }

    /**
     * Initializes the component.
     * Adds the attributes and styles to the component.
     */
    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(initialValue)) {
                addAttribute("value", initialValue);
            }
            if (!Strings.isNullOrEmpty(getName())) {
                addAttribute("name", getName());
            }
            if (!Strings.isNullOrEmpty(hint)) {
                addAttribute("hint", hint);
            }
            if (!Strings.isNullOrEmpty(label)) {
                addAttribute("label", label);
            }
            if (orientation != null) {
                addAttribute("orientation", orientation.toString());
            }
            if (size != null) {
                addAttribute("size", size.name().toLowerCase());
            }
            if (required != null && required) {
                addAttribute("required", "");
            }
            if (disabled != null && disabled) {
                addAttribute("disabled", "");
            }
            if (withLabel != null && withLabel) {
                addAttribute("with-label", "");
            }
            if (withHint != null && withHint) {
                addAttribute("with-hint", "");
            }

            // Add CSS custom properties if specified
            if (!Strings.isNullOrEmpty(styleRadiosGap)) {
                addStyle("--gap", styleRadiosGap);
            }

            // Add event handlers if specified
            if (!Strings.isNullOrEmpty(blurEvent)) {
                addAttribute("(blur)", blurEvent);
            }
            if (!Strings.isNullOrEmpty(focusEvent)) {
                addAttribute("(focus)", focusEvent);
            }
            if (!Strings.isNullOrEmpty(inputEvent)) {
                addAttribute("(input)", inputEvent);
            }
            if (!Strings.isNullOrEmpty(changeEvent)) {
                addAttribute("(change)", changeEvent);
            }
            if (!Strings.isNullOrEmpty(invalidEvent)) {
                addAttribute("(wa-invalid)", invalidEvent);
            }
        }
        super.init();
    }

    /**
     * Overrides the bind method to support two-way binding with ngModel.
     * This allows the radio group to be used with [(ngModel)] in Angular templates.
     *
     * @param variableName The name of the variable to bind to.
     * @return The current instance of WaRadioGroup for method chaining.
     */
    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName) {
        com.jwebmp.webawesome.components.WaTemplate.forms(this);
        addAttribute("[(ngModel)]", variableName);
        return (J) this;
    }

    /**
     * Binds the value attribute to an Angular variable (one-way binding)
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindValue(String variableName) {
        addAttribute("[value]", variableName);
        return (J) this;
    }

    /**
     * Backwards-compatible setter that accepts a String orientation and maps it to the enum.
     * Accepts "horizontal" and "vertical" (case-insensitive). Any other non-empty value clears the orientation.
     *
     * @param orientation the orientation string
     * @return this
     */
    @SuppressWarnings("unchecked")
    public @org.jspecify.annotations.NonNull J setOrientation(String orientation) {
        if (Strings.isNullOrEmpty(orientation)) {
            this.orientation = null;
        } else if ("horizontal".equalsIgnoreCase(orientation)) {
            this.orientation = RadioOrientation.Horizontal;
        } else if ("vertical".equalsIgnoreCase(orientation)) {
            this.orientation = RadioOrientation.Vertical;
        } else {
            this.orientation = null;
        }
        return (J) this;
    }
}
