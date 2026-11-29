package com.jwebmp.webawesome.components;

import com.google.common.base.Strings;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.angular.client.services.TypescriptIndexPageConfigurator;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.enumarations.RequirementsPriority;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import lombok.Setter;

@PluginInformation(
        pluginName = "Web Awesome",
        pluginDescription = "Make something awesome with open-source web components",
        pluginUniqueName = "WebAwesome",
        pluginVersion = WebAwesomePageConfigurator.WEB_AWESOME_VERSION,
        pluginCategories = "ui,web ui, framework,kit",
        pluginSubtitle =
                "Web Awesome is the biggest open-source library of meticulously designed, highly customizable, and framework-agnostic UI components.",
        pluginSourceUrl = "https://github.com/JWebMP/WebAwesome",
        pluginWikiUrl = "https://github.com/JWebMP/WebAwesome/wiki",
        pluginGitUrl = "https://github.com/JWebMP/WebAwesome",
        /*        pluginIconUrl = "bower_components/waypoints/waypointsicon.jpg",
        pluginIconImageUrl = "bower_components/waypoints/waypointslogo.jpg",*/
        pluginOriginalHomepage = "https://backers.webawesome.com/docs/installation",
        pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/webawesome",
        pluginGroupId = "com.jwebmp.plugins",
        pluginArtifactId = "web-awesome",
        pluginModuleName = "com.jwebmp.webawesome",
        pluginStatus = PluginStatus.DevelopmentStarted)
@TsDependency(value = "angular-awesome", version = WebAwesomePageConfigurator.WEB_AWESOME_VERSION)
public class WebAwesomePageConfigurator
        implements IPageConfigurator<WebAwesomePageConfigurator>,
                TypescriptIndexPageConfigurator<WebAwesomePageConfigurator> {
    public static final String WEB_AWESOME_VERSION = "3.15.0";
    private static final String CDN_BASE = "https://ka-f.webawesome.com/webawesome@" + WEB_AWESOME_VERSION + "/";

    /** Uses the versioned public CDN when no explicit asset path or Web Awesome kit is configured. */
    @Setter
    private static boolean useCdn;

    @Setter
    private static String basePath = "";

    @Setter
    private static String themePath = "";

    @Setter
    private static String paletesPath = "";

    @Setter
    private static String themeClassName = "";

    @Setter
    private static String themePalletName = "";

    @Setter
    private static String themeBrandName = "";

    @Setter
    private static String faKitCode = "";

    @Setter
    private static String waKitCode = "";

    @Setter
    private static String faFamily = "";

    @Setter
    private static String faVariant = "";

    @Override
    public IPage<?> configure(IPage<?> page) {
        pageDefault(page, "data-fa-kit-code", faKitCode);
        pageDefault(page, "data-fa-family", faFamily);
        pageDefault(page, "data-fa-variant", faVariant);
        if (!Strings.isNullOrEmpty(waKitCode)) {
            var kit = new Script<>("https://kit.webawesome.com/" + waKitCode + ".js")
                    .addAttribute("crossorigin", "anonymous");
            addHeadScript(page, kit);
            return page;
        }

        boolean explicitBase = !Strings.isNullOrEmpty(basePath);
        String assets = explicitBase ? basePath : useCdn ? CDN_BASE : "";
        if (!assets.isEmpty() && !assets.endsWith("/")) {
            assets += "/";
        }

        String loaderUrl = assets + "webawesome.loader.js";
        if (explicitBase && !assets.startsWith("//") && !assets.contains("://")) {
            pageDefault(page, "data-webawesome", assets);
            page.addJavaScriptReference(new JavascriptReference("WebAwesome", 0.1, loaderUrl)
                    .setPriority(RequirementsPriority.Top_Shelf)
                    .setScriptType("module"));
        } else {
            // The loader recognizes its own filename, so keep the URL free of a cache-busting query.
            addHeadScript(page, new Script<>(loaderUrl, "module"));
        }

        boolean customTheme = !Strings.isNullOrEmpty(themePath) && !Strings.isNullOrEmpty(paletesPath);
        if ((!explicitBase && useCdn) || (explicitBase && customTheme)) {
            page.addCssReference(new CSSReference("WebAwesome", 0.1, assets + "styles/webawesome.css")
                    .setPriority(RequirementsPriority.First));
        }
        if (!assets.isEmpty() && customTheme) {
            page.addCssReference(new CSSReference("WebAwesomeTheme", 0.1, assets + themePath)
                    .setPriority(RequirementsPriority.First)
                    .setSortOrder(Integer.MAX_VALUE - 100)
                    .addAttribute("id", "webawesome-theme"));
            page.addCssReference(new CSSReference("WebAwesomePalettesTheme", 0.1, assets + paletesPath)
                    .setPriority(RequirementsPriority.First)
                    .setSortOrder(Integer.MAX_VALUE - 99)
                    .addAttribute("id", "wa-pallets-theme")
                    .addAttribute("data-wa-pallets-theme", "true"));
            addThemeClass(page, themeClassName);
            addThemeClass(page, themePalletName);
            addThemeClass(page, themeBrandName);
        }

        return page;
    }

    private static void addHeadScript(IPage<?> page, Script<?, ?> script) {
        var head = page.getHead();
        String source = script.getAttribute("src");
        if (head.getChildren().stream()
                .noneMatch(child ->
                        child instanceof Script<?, ?> existing && source.equals(existing.getAttribute("src")))) {
            head.add(script);
        }
    }

    private static void pageDefault(IPage<?> page, String name, String value) {
        if (!Strings.isNullOrEmpty(value)) {
            page.getAttributes().putIfAbsent(name, value);
        }
    }

    private static void addThemeClass(IPage<?> page, String name) {
        if (!Strings.isNullOrEmpty(name)) {
            page.getBody().addClass(name);
        }
    }

    @Override
    public boolean enabled() {
        return true;
    }
}
