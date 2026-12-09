package com.jwebmp.webawesome.components.observer;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;
/**
 * Web Awesome intersection observer component ({@code <wa-intersection-observer>}).
 * Wraps the IntersectionObserver API to detect when child elements enter or leave the viewport.
 * <p>
 * Events:
 * - {@code wa-intersection}: Fires when observed elements cross the visibility threshold
 */
@Getter
@NgImportReference(value = "WaIntersectionObserverDirective", reference = "angular-awesome")
@NgImportModule("WaIntersectionObserverDirective")
public class WaIntersectionObserver<J extends WaIntersectionObserver<J>> extends DivSimple<J> {
    /**
     * CSS selector for the root element to observe intersections against.
     */
    private String root;

    /**
     * CSS class to apply when the element intersects.
     */
    private String intersectClass;

    /**
     * Whether to observe only once and then stop.
     */
    private Boolean once;

    /**
     * Sets the root property: CSS selector for the root element to observe intersections against.
     *
     * @param root CSS selector for the root element to observe intersections against
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setRoot(String root) {
        this.root = root;
        return (J) this;
    }

    /**
     * Sets the intersect class property: CSS class to apply when the element intersects.
     *
     * @param intersectClass CSS class to apply when the element intersects
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setIntersectClass(String intersectClass) {
        this.intersectClass = intersectClass;
        return (J) this;
    }

    /**
     * Sets the once property: whether to observe only once and then stop.
     *
     * @param once whether to observe only once and then stop
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setOnce(Boolean once) {
        this.once = once;
        return (J) this;
    }

    public WaIntersectionObserver() {
        setTag("wa-intersection-observer");
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (!Strings.isNullOrEmpty(root)) {
                addAttribute("root", root);
            }
            if (!Strings.isNullOrEmpty(intersectClass)) {
                addAttribute("intersect-class", intersectClass);
            }
            if (once != null && once) {
                addAttribute("once", "");
            }
        }
        super.init();
    }
}
