package com.jwebmp.webawesome.components.lightbox;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.webawesome.components.WaElement;
import com.jwebmp.webawesome.components.WaTemplate;

/** Presents a fullscreen gallery of image and video items. */
@NgImportReference(value = "WaLightboxDirective", reference = "angular-awesome")
@NgImportModule("WaLightboxDirective")
public class WaLightbox<J extends WaLightbox<J>> extends WaElement<J> {
    public WaLightbox() {
        super("wa-lightbox");
    }

    public J setIndex(Integer value) {
        return attribute("index", value);
    }

    public J setLabel(String value) {
        return attribute("label", value);
    }

    public J setLoop(Boolean value) {
        return booleanAttribute("loop", value);
    }

    public J setWithThumbnails(Boolean value) {
        return reflectedInput("with-thumbnails", "withThumbnails", value);
    }

    public J setWithoutNavigation(Boolean value) {
        return reflectedInput("without-navigation", "withoutNavigation", value);
    }

    public J setWithoutCounter(Boolean value) {
        return reflectedInput("without-counter", "withoutCounter", value);
    }

    public J setWithoutZoom(Boolean value) {
        return reflectedInput("without-zoom", "withoutZoom", value);
    }

    public J setOpen(Boolean value) {
        return booleanAttribute("open", value);
    }

    public J addAction(IComponentHierarchyBase<?, ?> content) {
        return addSlot("actions", content);
    }

    public J addCloseIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("close-icon", content);
    }

    public J addPreviousIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("previous-icon", content);
    }

    public J addNextIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("next-icon", content);
    }

    public J addZoomInIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("zoom-in-icon", content);
    }

    public J addZoomOutIcon(IComponentHierarchyBase<?, ?> content) {
        return addSlot("zoom-out-icon", content);
    }

    public J setBackdropColor(String value) {
        return styleInput("backdropColor", value);
    }

    public J setBackdropFilter(String value) {
        return styleInput("backdropFilter", value);
    }

    public J setMediaBorderRadius(String value) {
        return styleInput("mediaBorderRadius", value);
    }

    public J setControlsColor(String value) {
        return styleInput("controlsColor", value);
    }

    public J setControlsBackground(String value) {
        return styleInput("controlsBackground", value);
    }

    public J setShowDuration(String value) {
        return styleInput("showDuration", value);
    }

    public J setHideDuration(String value) {
        return styleInput("hideDuration", value);
    }

    public J setSpacing(String value) {
        return styleInput("spacing", value);
    }

    public J setSlideGap(String value) {
        return styleInput("slideGap", value);
    }

    public J setThumbnailSize(String value) {
        return styleInput("thumbnailSize", value);
    }

    /** Binds the cancelable waShow output. The handler can call preventDefault on the event. */
    public J onShow(String expression) {
        return event("waShow", expression);
    }

    public J onAfterShow(String expression) {
        return event("waAfterShow", expression);
    }

    /** Binds the cancelable waHide output. The event detail contains the closing source element. */
    public J onHide(String expression) {
        return event("waHide", expression);
    }

    public J onAfterHide(String expression) {
        return event("waAfterHide", expression);
    }

    /** Binds the waItemChange output with the current and previous items and indexes in its detail. */
    public J onItemChange(String expression) {
        return event("waItemChange", expression);
    }

    public J bindIndex(String expression) {
        return bindInput("index", expression);
    }

    public J bindOpen(String expression) {
        return bindInput("open", expression);
    }

    /** Returns an Angular expression invoking {@code next()} on the gallery. */
    public String next() {
        return WaTemplate.call(this, "next");
    }

    /** Returns an Angular expression invoking {@code previous()} on the gallery. */
    public String previous() {
        return WaTemplate.call(this, "previous");
    }

    /** Returns an Angular expression invoking {@code zoomIn()} on the gallery. */
    public String zoomIn() {
        return WaTemplate.call(this, "zoomIn");
    }

    /** Returns an Angular expression invoking {@code zoomOut()} on the gallery. */
    public String zoomOut() {
        return WaTemplate.call(this, "zoomOut");
    }

    /** Returns an Angular expression for the ordered items. */
    public String items() {
        return clientElement() + ".items";
    }

    /** Returns an Angular expression for the active item. */
    public String currentItem() {
        return clientElement() + ".currentItem";
    }

    public J bindTwoWayOpen(String model) { return attribute("[(open)]", model); }
    public J bindTwoWayIndex(String model) { return attribute("[(index)]", model); }
    public J onOpenChange(String handler) { return event("openChange", handler); }
    public J onIndexChange(String handler) { return event("indexChange", handler); }

    /** Use element references in the browser or project the IDs before sending to Java. */
    public record ItemChange<T>(int index, int previousIndex, T item, T previousItem) {}
    public record Hide<T>(T source) {}
}
