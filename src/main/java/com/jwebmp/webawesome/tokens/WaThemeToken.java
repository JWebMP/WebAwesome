package com.jwebmp.webawesome.tokens;

/** Theme-level overrides shared by standard and Pro components. */
public enum WaThemeToken {
    ButtonTransformActive("--wa-button-transform-active"),
    ButtonTransformHover("--wa-button-transform-hover"),
    ContentSpacing("--wa-content-spacing"),
    LinkDecorationDefault("--wa-link-decoration-default"),
    LinkDecorationHover("--wa-link-decoration-hover"),
    ProseLineLength("--wa-prose-line-length"),
    RhythmScale("--wa-prose-rhythm-scale"),
    Rhythm2XS("--wa-prose-rhythm-2xs"),
    RhythmXS("--wa-prose-rhythm-xs"),
    RhythmS("--wa-prose-rhythm-s"),
    RhythmM("--wa-prose-rhythm-m"),
    RhythmL("--wa-prose-rhythm-l"),
    RhythmXL("--wa-prose-rhythm-xl"),
    Rhythm2XL("--wa-prose-rhythm-2xl"),
    Rhythm3XL("--wa-prose-rhythm-3xl");

    private final String property;
    WaThemeToken(String property) { this.property = property; }
    public String var() { return "var(" + property + ")"; }
    @Override public String toString() { return property; }
}
