package com.jwebmp.webawesome.test;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.testing.BrowserFixture;
import com.jwebmp.webawesome.components.Variant;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;
import com.jwebmp.webawesome.components.Size;
import com.jwebmp.webawesome.components.button.Appearance;
import com.jwebmp.webawesome.components.button.WaButton;
import com.jwebmp.webawesome.components.page.WaPageContent;
import com.jwebmp.webawesome.components.checkbox.WaCheckbox;
import com.jwebmp.webawesome.components.details.WaDetails;
import com.jwebmp.webawesome.components.dialog.WaDialog;
import com.jwebmp.webawesome.components.drawer.WaDrawer;
import com.jwebmp.webawesome.components.input.WaInput;
import com.jwebmp.webawesome.components.tabgroup.WaTab;
import com.jwebmp.webawesome.components.tabgroup.WaTabGroup;
import com.jwebmp.webawesome.components.tabgroup.WaTabPanel;
import com.jwebmp.webawesome.components.waswitch.WaSwitch;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Writes the pages the headless-browser specs in {@code src/test/browser} drive in Chrome (run them with
 * {@code node ../../testlib/browser/run.mjs .} after this test). The pages are rendered by the real {@code Wa*} builders on a
 * real {@link Page}, with the assets {@link WebAwesomePageConfigurator} emits for a self-hosted install: its README says to
 * serve the {@code dist-cdn} of {@code @awesome.me/webawesome} at the configured base path, which the fixture points at the
 * package installed under {@code /node_modules}.
 */
class WebAwesomeBrowserFixtureTest {

    private static final java.util.concurrent.atomic.AtomicInteger COUNTER = new java.util.concurrent.atomic.AtomicInteger();
    private static final String BASE = "/node_modules/@awesome.me/webawesome/dist-cdn/";

    /**
     * The npm packages: the {@code angular-awesome} the configurator declares and the Web Awesome runtime at the version the
     * configurator pins ({@link WebAwesomePageConfigurator#WEB_AWESOME_VERSION}) that its README tells a self-hosted page to serve.
     */
    private static Map<String, String> dependencies() {
        Map<String, String> needed = new TreeMap<>();
        for (TsDependency d : WebAwesomePageConfigurator.class.getAnnotationsByType(TsDependency.class)) {
            needed.put(d.value(), d.version());
        }
        assertEquals("3.16.0", needed.get("angular-awesome"));
        assertEquals("3.16.0", WebAwesomePageConfigurator.WEB_AWESOME_VERSION);
        needed.put("@awesome.me/webawesome", WebAwesomePageConfigurator.WEB_AWESOME_VERSION);
        return needed;
    }

    /** Renders the page with the configurator set up for a self-hosted install of the installed package. */
    private static String served(DivSimple<?>... content) {
        WebAwesomePageConfigurator.setBasePath(BASE);
        WebAwesomePageConfigurator.setThemePath("styles/themes/default.css");
        WebAwesomePageConfigurator.setPaletesPath("styles/color/palettes/default.css");
        WebAwesomePageConfigurator.setThemeClassName("wa-theme-default");
        try {
            Page<?> page = new Page<>();
            page.getOptions().setDynamicRender(false);
            for (DivSimple<?> component : content) {
                page.getBody().add(component);
            }
            String html = page.toString(true);
            assertTrue(html.contains("webawesome.loader.js"), "the configurator must emit the Web Awesome loader: " + html);
            assertTrue(html.contains("wa-theme-default"), html);
            return html;
        } finally {
            WebAwesomePageConfigurator.setBasePath("");
            WebAwesomePageConfigurator.setThemePath("");
            WebAwesomePageConfigurator.setPaletesPath("");
            WebAwesomePageConfigurator.setThemeClassName("");
        }
    }

    @Test
    @DisplayName("A realistic page: buttons, inputs, checkbox, switch, details, tabs and dialogs")
    void componentsFixture() {
        WaButton<?> save = new WaButton<>("Save", Variant.Brand);
        save.setID("save");
        WaButton<?> plain = new WaButton<>("Plain");
        plain.setID("plain");
        WaButton<?> off = new WaButton<>("Off");
        off.setID("off");
        off.setDisabled(true);
        WaButton<?> busy = new WaButton<>("Busy");
        busy.setID("busy");
        busy.setLoading(true);
        WaButton<?> styled = new WaButton<>("Styled", Variant.Danger);
        styled.setID("styled");
        styled.setAppearance(Appearance.Outlined).setSize(Size.Large).setPill(true);

        WaInput<?> name = new WaInput<>("Name");
        name.setID("name");
        name.setValue("Ada").setPlaceholder("Your name").setClearable(true);
        WaInput<?> locked = new WaInput<>("Locked");
        locked.setID("locked");
        locked.setValue("fixed").setDisabled(true);
        WaInput<?> readonly = new WaInput<>("Read only");
        readonly.setID("readonly");
        readonly.setValue("view").setReadonly(true);
        WaInput<?> required = new WaInput<>("Required");
        required.setID("required");
        required.setRequired(true).setMinlength("3");

        WaCheckbox<?> agree = new WaCheckbox<>("I agree");
        agree.setID("agree");
        WaCheckbox<?> ticked = new WaCheckbox<>("Ticked");
        ticked.setID("ticked");
        ticked.setChecked(true);
        WaCheckbox<?> frozen = new WaCheckbox<>("Frozen");
        frozen.setID("frozen");
        frozen.setDisabled(true);
        WaSwitch<?> toggle = new WaSwitch<>();
        toggle.setID("toggle");
        toggle.setText("Notify me");

        WaDetails<?> details = new WaDetails<>("More");
        details.setID("details");
        details.setText("Hidden detail");
        WaDetails<?> lockedDetails = new WaDetails<>("Locked details");
        lockedDetails.setID("details-off");
        lockedDetails.setDisabled(true).setText("Never shown");

        WaTabGroup<?> tabs = new WaTabGroup<>();
        tabs.setID("tabs");
        WaTab<?> one = new WaTab<>();
        one.setPanel("one").setText("One");
        WaTabPanel<?> panelOne = new WaTabPanel<>();
        panelOne.setName("one");
        panelOne.setText("First panel");
        WaTab<?> two = new WaTab<>();
        two.setPanel("two").setText("Two");
        WaTabPanel<?> panelTwo = new WaTabPanel<>();
        panelTwo.setName("two");
        panelTwo.setText("Second panel");
        WaTab<?> three = new WaTab<>();
        three.setPanel("three").setText("Three").setDisabled(true);
        WaTabPanel<?> panelThree = new WaTabPanel<>();
        panelThree.setName("three");
        panelThree.setText("Third panel");
        tabs.addTab(one, panelOne, true).addTab(two, panelTwo, false).addTab(three, panelThree, false);

        WaButton<?> openDialog = new WaButton<>("Open dialog");
        openDialog.setID("open-dialog");
        WaDialog<?> dialog = new WaDialog<>("dialog");
        dialog.setLabel("Edit order").setText("Order body");
        dialog.withOpener(openDialog);
        DivSimple<?> footer = new DivSimple<>();
        dialog.withFooter(footer);
        dialog.withCloseButton(footer).setID("dialog-close");

        WaButton<?> openLight = new WaButton<>("Open light");
        openLight.setID("open-light");
        WaDialog<?> light = new WaDialog<>("light");
        light.setLabel("Light dismiss").setLightDismiss(true).setText("Click outside to close");
        light.withOpener(openLight);

        WaButton<?> openBare = new WaButton<>("Open bare");
        openBare.setID("open-bare");
        WaDialog<?> bare = new WaDialog<>("bare");
        bare.setLabel("No header").setWithoutHeader(true).setText("Bare body");
        bare.withOpener(openBare);

        WaButton<?> openDrawer = new WaButton<>("Open drawer");
        openDrawer.setID("open-drawer");
        WaDrawer<?> drawer = new WaDrawer<>();
        drawer.setID("drawer");
        drawer.setLabel("Cart").setText("Drawer body");
        // WaDrawer has no opener helper like WaDialog.withOpener: the attribute Web Awesome reads is written directly
        openDrawer.addAttribute("data-drawer", "open drawer");

        var timeline = new com.jwebmp.webawesome.components.timeline.WaTimeline<>()
                .setMarkerPlacement(com.jwebmp.webawesome.components.timeline.WaTimeline.MarkerPlacement.Alternate)
                .addItem(new com.jwebmp.webawesome.components.timeline.WaTimelineItem<>());
        String html = served(timeline, save, plain, off, busy, styled, name, locked, readonly, required, agree, ticked, frozen, toggle,
                details, lockedDetails, tabs, openDialog, dialog, openLight, light, openBare, bare, openDrawer, drawer);
        BrowserFixture.write("webawesome-components", html, dependencies());
    }

    @Test
    @DisplayName("An open dialog with a footer button, on load")
    void openDialogFixture() {
        WaDialog<?> dialog = new WaDialog<>("startup");
        dialog.setLabel("Welcome").setOpen(true).setText("Open on load");
        DivSimple<?> footer = new DivSimple<>();
        dialog.withFooter(footer);
        dialog.withCloseButton(footer).setID("startup-close");
        WaButton<?> behind = new WaButton<>("Behind");
        behind.setID("behind");
        BrowserFixture.write("webawesome-open-dialog", served(behind, dialog), dependencies());
    }

    // ---------------------------------------------------------------------------------------------------------------
    // One element per public setter of every Wa* component, so the browser can check each attribute against the element
    // ---------------------------------------------------------------------------------------------------------------

    private static String binaryName(String relativePath) {
        return relativePath.substring(0, relativePath.length() - ".class".length())
                .replace('/', '.').replace('\\', '.');
    }

    @Test
    void componentPathsUseJavaBinaryNamesOnLinuxAndWindows() {
        String path = "com/jwebmp/webawesome/components/timeline/WaTimeline.class";
        String expected = "com.jwebmp.webawesome.components.timeline.WaTimeline";
        assertEquals(expected, binaryName(path));
        assertEquals(expected, binaryName(path.replace('/', '\\')));
    }

    private static List<Class<?>> componentClasses() throws IOException {
        Path classes = Path.of("target", "classes");
        Path root = classes.resolve("com/jwebmp/webawesome/components");
        List<Class<?>> found = new ArrayList<>();
        try (Stream<Path> files = Files.walk(root)) {
            for (Path file : files.filter(p -> p.getFileName().toString().matches("Wa[A-Za-z0-9]*\\.class")).sorted().toList()) {
                String className = binaryName(classes.relativize(file).toString());
                try {
                    Class<?> type = Class.forName(className);
                    if (DivSimple.class.isAssignableFrom(type) && !Modifier.isAbstract(type.getModifiers())) {
                        found.add(type);
                    }
                } catch (ClassNotFoundException e) {
                    throw new IOException("Cannot load " + className + " from " + file, e);
                } catch (LinkageError e) {
                    // not a loadable component
                }
            }
        }
        return found;
    }

    private static DivSimple<?> instantiate(Class<?> type) {
        if (type == WaPageContent.class) {
            return new WaPageContent<>("section" + COUNTER.incrementAndGet(), new DivSimple<>("Body"));
        }
        try {
            for (Constructor<?> c : type.getConstructors()) {
                if (c.getParameterCount() == 0) {
                    return (DivSimple<?>) c.newInstance();
                }
            }
            for (Constructor<?> c : type.getConstructors()) {
                if (c.getParameterCount() == 1 && c.getParameterTypes()[0] == String.class) {
                    // components are equal by id and a page holds each once: give every instance its own
                    return (DivSimple<?>) c.newInstance("wa" + COUNTER.incrementAndGet());
                }
            }
        } catch (ReflectiveOperationException | RuntimeException e) {
            // fall through
        }
        return null;
    }

    private static Object sampleFor(Class<?> parameter) {
        if (parameter == boolean.class || parameter == Boolean.class) {
            return Boolean.TRUE;
        }
        if (parameter == String.class) {
            return "x";
        }
        if (parameter == int.class || parameter == Integer.class) {
            return 1;
        }
        if (parameter == double.class || parameter == Double.class) {
            return 1.0d;
        }
        if (parameter == long.class || parameter == Long.class) {
            return 1L;
        }
        if (parameter.isEnum() && parameter.getEnumConstants().length > 0) {
            return parameter.getEnumConstants()[0];
        }
        return null;
    }

    @Test
    @DisplayName("One element per setter of every Wa component")
    void settersFixture() throws IOException {
        List<DivSimple<?>> elements = new ArrayList<>();
        int skipped = 0;
        Set<Class<?>> covered = new TreeSet<>(Comparator.comparing(Class::getName));
        for (Class<?> type : componentClasses()) {
            DivSimple<?> baseline = instantiate(type);
            if (baseline == null) {
                System.out.println("No fixture constructor for " + type.getName());
                skipped++;
                continue;
            }
            try {
                // the component as constructed, so attributes it renders by default are not blamed on a setter
                baseline.addAttribute("data-wa-setter", type.getSimpleName() + ".<baseline>");
                baseline.toTinyString();
                elements.add(baseline);
            } catch (RuntimeException e) {
                System.out.println("Cannot render " + type.getName() + ": " + e);
                skipped++;
                continue;
            }
            for (Method method : type.getMethods()) {
                if (!method.getName().startsWith("set") || method.getParameterCount() != 1
                        || !method.getDeclaringClass().getPackageName().startsWith("com.jwebmp.webawesome")
                        || method.isSynthetic() || method.isBridge()) {
                    continue;
                }
                Object sample = sampleFor(method.getParameterTypes()[0]);
                if (sample == null) {
                    continue;
                }
                try {
                    DivSimple<?> subject = instantiate(type);
                    method.invoke(subject, sample);
                    subject.addAttribute("data-wa-setter", type.getSimpleName() + "." + method.getName());
                    subject.toTinyString();
                    elements.add(subject);
                    covered.add(type);
                } catch (ReflectiveOperationException | RuntimeException e) {
                    System.out.println("Cannot render " + method + ": " + e.getCause());
                    skipped++;
                }
            }
        }
        System.out.println("webawesome setters fixture: " + elements.size() + " setter elements over " + covered.size()
                + " components, " + skipped + " skipped");
        assertEquals(0, skipped, "Every eligible fixture must render");
        assertTrue(elements.size() >= 300, "the harvest must cover the plugin's setters, got " + elements.size());
        assertTrue(covered.size() >= 60, "expected most components covered, got " + covered.size());
        BrowserFixture.write("webawesome-setters", served(elements.toArray(new DivSimple<?>[0])), dependencies());
        assertEquals(elements.size(), elements.stream().filter(e -> e.getAttribute("data-wa-setter") != null).count());
    }
}
