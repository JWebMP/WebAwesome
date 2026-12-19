package com.jwebmp.webawesome.components;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;

/** Shared rendering for Web Awesome wrappers with Angular property bindings. */
public abstract class WaElement<J extends WaElement<J>> extends DivSimple<J> implements SpaceTokenCapable<J>, BorderTokenCapable<J>, ShadowTokenCapable<J>, TransitionTokenCapable<J> {
    protected WaElement(String tag) {
        setTag(tag);
    }

    /** Binds a published Angular input such as {@code withThumbnails}. Pass null to remove the binding. */
    public J bindInput(String input, String expression) {
        return WaTemplate.binding(this, input, expression);
    }

    protected J attribute(String name, Object value) {
        return WaTemplate.attribute(this, name, value);
    }

    protected J booleanAttribute(String name, Boolean value) {
        return Boolean.TRUE.equals(value) ? addAttribute(name, "") : removeAttribute(name);
    }

    protected J event(String name, String expression) {
        return attribute("(" + name + ")", expression);
    }

    protected J styleInput(String name, String value) {
        return WaTemplate.styleInput(this, name, value);
    }

    @SuppressWarnings("unchecked")
    protected J addSlot(String name, IComponentHierarchyBase<?, ?> content) {
        content.asAttributeBase().addAttribute("slot", name);
        add(content);
        return (J) this;
    }

    /** Returns a native element expression for use in this component's Angular template. */
    public String clientElement() {
        return WaTemplate.reference(this);
    }

    /** Override a native CSS variable or remove the override to restore inheritance. */
    @SuppressWarnings("unchecked")
    public J customProperty(String property, String value) {
        if (!property.startsWith("--")) throw new IllegalArgumentException(property);
        if (value == null) {
            getStyles().remove(property);
            if (getStyles().isEmpty()) removeAttribute("style");
        } else {
            getStyles().put(property, value);
        }
        return (J) this;
    }

    public J setThemeToken(com.jwebmp.webawesome.tokens.WaThemeToken token, String value) {
        return customProperty(token.toString(), value);
    }

    /** Keep native markup and the directive input in sync when the two names differ. */
    protected J reflectedInput(String name, String input, Object value) {
        if (value instanceof Boolean flag) booleanAttribute(name, flag);
        else attribute(name, value);
        if (value == null) return bindInput(input, null);
        return bindInput(input, value instanceof Boolean || value instanceof Number
                ? value.toString() : WaTemplate.literal(value.toString()));
    }
}
