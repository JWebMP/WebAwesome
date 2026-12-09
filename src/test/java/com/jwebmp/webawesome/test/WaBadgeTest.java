package com.jwebmp.webawesome.test;

import com.jwebmp.core.Page;
import com.jwebmp.webawesome.components.badge.WaBadge;
import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.components.button.Appearance;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class WaBadgeTest {

    private static final Pattern BADGE_OPENING_TAG = Pattern.compile(
            "<wa-badge(?=[\\s>])(?:[^>\"']|\"[^\"]*\"|'[^']*')*>");
    private static final Pattern ATTRIBUTE = Pattern.compile(
            "\\s+([^\\s=/>]+)(?:\\s*=\\s*(?:\"[^\"]*\"|'[^']*'|[^\\s>]+))?");

    @Test
    void rendersWaBadgeWithVariantAppearanceAndBooleans() {
        WaBadge<?> badge = new WaBadge<>()
                .setVariant(Variant.Brand)
                .setAppearance(Appearance.Outlined)
                .setPill(true)
                .setPulse(true)
                .setTextColor("#333");

        String openingTag = renderBadgeOpeningTag(badge);

        Assertions.assertTrue(openingTag.contains("variant=\"brand\""), "Variant should be brand");
        Assertions.assertTrue(openingTag.contains("appearance=\"outlined\""), "Appearance outlined expected");
        Assertions.assertTrue(hasAttribute(openingTag, "pill"), "Pill boolean attribute should be present");
        Assertions.assertTrue(openingTag.contains("attention=\"pulse\""), "Pulse is the attention animation in Web Awesome 3");
        Assertions.assertTrue(
                openingTag.contains("--text-color: #333") || openingTag.contains("--text-color:#333"),
                "Custom style should be applied");
    }

    @Test
    void omitsFalseBooleans() {
        String openingTag = renderBadgeOpeningTag(new WaBadge<>().setPill(false).setPulse(false));

        Assertions.assertFalse(hasAttribute(openingTag, "pill"), "Pill should not render when false");
        Assertions.assertFalse(hasAttribute(openingTag, "pulse"), "Pulse should not render when false");
    }

    @Test
    void omitsUnsetBooleans() {
        String openingTag = renderBadgeOpeningTag(new WaBadge<>());

        Assertions.assertFalse(hasAttribute(openingTag, "pill"), "Pill should not render when unset");
        Assertions.assertFalse(hasAttribute(openingTag, "pulse"), "Pulse should not render when unset");
    }

    private static String renderBadgeOpeningTag(WaBadge<?> badge) {
        Page<?> page = new Page<>();
        page.getBody().add(badge);
        Matcher openingTag = BADGE_OPENING_TAG.matcher(page.toString(true));
        Assertions.assertTrue(openingTag.find(), "Should render wa-badge opening tag");
        return openingTag.group();
    }

    private static boolean hasAttribute(String openingTag, String name) {
        return ATTRIBUTE.matcher(openingTag).results().anyMatch(attribute -> name.equals(attribute.group(1)));
    }
}
