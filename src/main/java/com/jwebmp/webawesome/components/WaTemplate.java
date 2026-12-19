package com.jwebmp.webawesome.components;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.angular.client.services.interfaces.AnnotationUtils;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;
import java.util.Locale;

/** Builds Angular template bindings and references to native Web Awesome elements. */
public final class WaTemplate {
    private WaTemplate() {}

    public static <J extends DivSimple<J>> J attribute(DivSimple<J> component, String name, Object value) {
        return value == null ? component.removeAttribute(name) : component.addAttribute(name, escape(value.toString()));
    }

    public static <J extends DivSimple<J>> J binding(DivSimple<J> component, String input, String expression) {
        return attribute(component, "[" + input + "]", expression);
    }

    /** Renders a custom property and gives Angular's host style binding the same value. */
    public static <J extends DivSimple<J>> J styleInput(DivSimple<J> component, String input, String value) {
        var property = "--" + input.replaceAll("([A-Z])", "-$1").toLowerCase(Locale.ROOT);
        if (value == null || value.isEmpty()) {
            if (component.getStyles().remove(property) != null
                    && component.getStyles().isEmpty()) {
                component.removeAttribute("style");
            }
        } else {
            component.getStyles().put(property, value);
        }
        return binding(component, input, value == null || value.isEmpty() ? null : literal(value));
    }

    /** Quotes a literal for an Angular expression, including text that contains Angular interpolation syntax. */
    public static String literal(String value) {
        return "'"
                + value.replace("\\", "\\\\")
                        .replace("'", "\\u0027")
                        .replace("{", "\\u007b")
                        .replace("\n", "\\n")
                        .replace("\r", "\\r")
                + "'";
    }

    /** Returns a native element expression scoped to the current Angular template. */
    public static String reference(DivSimple<?> component) {
        var name = "wa_" + HexFormat.of().formatHex(component.getID().getBytes(StandardCharsets.UTF_8));
        component.addAttribute("#" + name, "");
        return "$any(" + name + ")";
    }

    public static String call(DivSimple<?> component, String method, String... arguments) {
        return reference(component) + "." + method + "(" + String.join(", ", arguments) + ")";
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }

    /** Contribute forms imports only when an application actually uses ngModel. */
    public static void forms(DivSimple<?> component) {
        component.addConfiguration(AnnotationUtils.getNgImportReference("FormsModule", "@angular/forms"));
        component.addConfiguration(AnnotationUtils.getNgImportModule("FormsModule"));
    }
}
