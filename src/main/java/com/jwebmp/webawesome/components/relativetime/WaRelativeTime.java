package com.jwebmp.webawesome.components.relativetime;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.html.DivSimple;
import lombok.Getter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * The WaRelativeTime component displays a localized phrase indicating the relative time from a given date to now.
 * It supports automatic updates, multiple formatting styles, and localization.
 * <p>
 * This component renders as a wa-relative-time HTML element and supports various customization options
 * through properties and attributes.
 */
@Getter
@NgImportReference(value = "WaRelativeTimeDirective", reference = "angular-awesome")
@NgImportModule("WaRelativeTimeDirective")
@NgImportReference(value = "FormsModule", reference = "@angular/forms")
@NgImportModule("FormsModule")
public class WaRelativeTime<J extends WaRelativeTime<J>> extends DivSimple<J> {
    /**
     * When true, updates the output automatically as time passes
     */
    private Boolean sync;

    /**
     * The date to display relative to now (ISO 8601 string or Date object)
     */
    private String date;

    /**
     * Format of the relative time display ('long', 'short', 'narrow')
     */
    private String format;

    /**
     * Controls how precise the phrase is ('auto' for words like "yesterday", 'always' for "1 day ago")
     */
    private String numeric;

    /**
     * Locale used for formatting (e.g., 'en-US', 'de', 'zh-CN')
     */
    private String lang;

    /**
     * Display style for layout control
     */
    private String display;

    /**
     * Sets the sync property: when true, updates the output automatically as time passes.
     *
     * @param sync when true, updates the output automatically as time passes
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setSync(Boolean sync) {
        this.sync = sync;
        return (J) this;
    }

    /**
     * Sets the format property: format of the relative time display ('long', 'short', 'narrow').
     *
     * @param format format of the relative time display ('long', 'short', 'narrow')
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setFormat(String format) {
        this.format = format;
        return (J) this;
    }

    /**
     * Sets the numeric property: controls how precise the phrase is ('auto' for words like "yesterday", 'always' for "1 day ago").
     *
     * @param numeric controls how precise the phrase is ('auto' for words like "yesterday", 'always' for "1 day ago")
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setNumeric(String numeric) {
        this.numeric = numeric;
        return (J) this;
    }

    /**
     * Sets the lang property: locale used for formatting (e.g., 'en-US', 'de', 'zh-CN').
     *
     * @param lang locale used for formatting (e.g., 'en-US', 'de', 'zh-CN')
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setLang(String lang) {
        this.lang = lang;
        return (J) this;
    }

    /**
     * Sets the display property: display style for layout control.
     *
     * @param display display style for layout control
     * @return this component for fluent chaining
     */
    @SuppressWarnings("unchecked")
    public J setDisplay(String display) {
        this.display = display;
        return (J) this;
    }

    public WaRelativeTime() {
        setTag("wa-relative-time");
        // The published selector is wa-relative-time[ngModel].
        addAttribute("[ngModel]", "undefined");
        addAttribute("[ngModelOptions]", "{standalone: true}");
    }

    /**
     * Sets the date from an ISO 8601 string.
     *
     * @param date The date string (e.g., "2023-01-01T12:00:00Z")
     * @return This component for chaining
     */
    @SuppressWarnings("unchecked")
    public J setDate(String date) {
        this.date = date;
        return (J) this;
    }

    /**
     * Sets the date from a LocalDateTime, formatting it as ISO 8601.
     *
     * @param date The date to display relative to now
     * @return This component for chaining
     */
    @SuppressWarnings("unchecked")
    public J setDate(LocalDateTime date) {
        this.date = date.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        return (J) this;
    }

    @Override
    protected void init() {
        if (!isInitialized()) {
            if (sync != null && sync) {
                addAttribute("sync", "");
            }
            if (!Strings.isNullOrEmpty(date)) {
                addAttribute("date", date);
                com.jwebmp.webawesome.components.WaTemplate.binding(this, "ngModel", com.jwebmp.webawesome.components.WaTemplate.literal(date));
            }
            if (!Strings.isNullOrEmpty(format)) {
                addAttribute("format", format);
            }
            if (!Strings.isNullOrEmpty(numeric)) {
                addAttribute("numeric", numeric);
            }
            if (!Strings.isNullOrEmpty(lang)) {
                addAttribute("lang", lang);
            }
            if (!Strings.isNullOrEmpty(display)) {
                addStyle("--display", display);
            }
        }
        super.init();
    }

    @Override
    @SuppressWarnings("unchecked")
    public J bind(String variableName) {
        this.date = null;
        addAttribute("[ngModel]", variableName);
        addAttribute("[date]", variableName);
        return (J) this;
    }

    /**
     * Binds the format attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindFormat(String variableName) {
        addAttribute("[format]", variableName);
        return (J) this;
    }

    /**
     * Binds the numeric attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindNumeric(String variableName) {
        addAttribute("[numeric]", variableName);
        return (J) this;
    }

    /**
     * Binds the lang attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindLang(String variableName) {
        addAttribute("[lang]", variableName);
        return (J) this;
    }

    /**
     * Binds the sync attribute to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindSync(String variableName) {
        addAttribute("[sync]", variableName);
        return (J) this;
    }

    /**
     * Binds the display style to an Angular variable
     *
     * @param variableName The name of the variable to bind to
     * @return This component
     */
    @SuppressWarnings("unchecked")
    public J bindDisplay(String variableName) {
        addAttribute("[display]", variableName);
        return (J) this;
    }
}
