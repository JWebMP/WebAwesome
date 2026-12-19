import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import com.jwebmp.core.base.angular.client.services.TypescriptIndexPageConfigurator;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.webawesome.WebAwesomeInclusionModule;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

module com.jwebmp.webawesome {
    exports com.jwebmp.webawesome.components.codehighlighter;
    exports com.jwebmp.webawesome.components.counter;
    exports com.jwebmp.webawesome.components.lightbox;
    exports com.jwebmp.webawesome.components.timeline;
    exports com.jwebmp.webawesome.components.ambiance;
    exports com.jwebmp.webawesome.components.numberticker;
    exports com.jwebmp.webawesome.components;
    exports com.jwebmp.webawesome.components.accordion;
    exports com.jwebmp.webawesome.components.knowndate;
    exports com.jwebmp.webawesome.components.timeinput;
    exports com.jwebmp.webawesome.components.animatedimage;
    exports com.jwebmp.webawesome.components.animation;
    exports com.jwebmp.webawesome.components.avatar;
    exports com.jwebmp.webawesome.components.badge;
    exports com.jwebmp.webawesome.components.breadcrumb;
    exports com.jwebmp.webawesome.components.button;
    exports com.jwebmp.webawesome.components.callout;
    exports com.jwebmp.webawesome.components.card;
    exports com.jwebmp.webawesome.components.carousel;
    exports com.jwebmp.webawesome.components.checkbox;
    exports com.jwebmp.webawesome.components.colorpicker;
    exports com.jwebmp.webawesome.components.comparison;
    exports com.jwebmp.webawesome.components.copybutton;
    exports com.jwebmp.webawesome.components.details;
    exports com.jwebmp.webawesome.components.dialog;
    exports com.jwebmp.webawesome.components.divider;
    exports com.jwebmp.webawesome.components.drawer;
    exports com.jwebmp.webawesome.components.formatbytes;
    exports com.jwebmp.webawesome.components.formatdate;
    exports com.jwebmp.webawesome.components.formatnumber;
    exports com.jwebmp.webawesome.components.icon;
    exports com.jwebmp.webawesome.components.image;
    exports com.jwebmp.webawesome.components.imagecompare;
    exports com.jwebmp.webawesome.components.include;
    exports com.jwebmp.webawesome.components.input;
    exports com.jwebmp.webawesome.components.numberinput;
    exports com.jwebmp.webawesome.components.observer;
    exports com.jwebmp.webawesome.components.otpinput;
    exports com.jwebmp.webawesome.components.pagination;
    // exports com.jwebmp.webawesome.components.menu;
    exports com.jwebmp.webawesome.components.progressbar;
    exports com.jwebmp.webawesome.components.progressring;
    exports com.jwebmp.webawesome.components.popup;
    exports com.jwebmp.webawesome.components.popover;
    exports com.jwebmp.webawesome.components.qrcode;
    exports com.jwebmp.webawesome.components.radio;
    exports com.jwebmp.webawesome.components.range;
    exports com.jwebmp.webawesome.components.rating;
    exports com.jwebmp.webawesome.components.randomcontent;
    exports com.jwebmp.webawesome.components.relativetime;
    exports com.jwebmp.webawesome.components.select;
    exports com.jwebmp.webawesome.components.skeleton;
    exports com.jwebmp.webawesome.components.spinner;
    exports com.jwebmp.webawesome.components.splitpanel;
    exports com.jwebmp.webawesome.components.waswitch;
    exports com.jwebmp.webawesome.components.tabgroup;
    exports com.jwebmp.webawesome.components.tag;
    exports com.jwebmp.webawesome.components.taginput;
    exports com.jwebmp.webawesome.components.step;
    exports com.jwebmp.webawesome.components.stepper;
    exports com.jwebmp.webawesome.components.textarea;
    exports com.jwebmp.webawesome.components.tooltip;
    exports com.jwebmp.webawesome.components.tree;
    exports com.jwebmp.webawesome.components.scroller;
    exports com.jwebmp.webawesome.components.variant;
    exports com.jwebmp.webawesome.components.zoom;
    exports com.jwebmp.webawesome.components.page;
    exports com.jwebmp.webawesome.components.markdown;
    exports com.jwebmp.webawesome.components.text;
    exports com.jwebmp.webawesome.tokens;

    requires com.jwebmp.plugins.easingeffects;
    requires transitive com.jwebmp.plugins.fontawesome5;
    requires static lombok;
    requires com.jwebmp.core.angular;

    provides IGuiceScanModuleInclusions with
            WebAwesomeInclusionModule;
    provides IPageConfigurator with
            WebAwesomePageConfigurator;
    provides TypescriptIndexPageConfigurator with
            WebAwesomePageConfigurator;

    opens com.jwebmp.webawesome.components.codehighlighter to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.counter to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.lightbox to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.timeline to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.ambiance to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.numberticker to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome to
            web.awesome.test;
    opens com.jwebmp.webawesome.components.accordion to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.knowndate to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.timeinput to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.animatedimage to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.animation to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.avatar to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.badge to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.breadcrumb to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.button to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.callout to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.card to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.carousel to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.checkbox to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.colorpicker to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.comparison to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.copybutton to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.details to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.dialog to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.divider to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.drawer to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.formatbytes to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.formatdate to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.formatnumber to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.icon to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.image to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.imagecompare to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.include to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.input to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.numberinput to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.observer to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.otpinput to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.pagination to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    // opens com.jwebmp.webawesome.components.menu to com.google.guice, com.jwebmp.core, tools.jackson.databind,
    // com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.popup to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.popover to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.progressbar to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.progressring to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.qrcode to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.radio to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.range to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.rating to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.randomcontent to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.relativetime to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.select to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.skeleton to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.spinner to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.splitpanel to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.waswitch to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.tabgroup to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.tag to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.taginput to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.step to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.stepper to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.textarea to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.tooltip to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.tree to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.scroller to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.variant to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.zoom to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.text to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.page to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components.markdown to
            com.google.guice,
            com.jwebmp.core,
            tools.jackson.databind,
            com.jwebmp.core.angular;
    opens com.jwebmp.webawesome.components to
            tools.jackson.databind,
            com.google.guice,
            com.jwebmp.core,
            com.jwebmp.core.angular,
            web.awesome.test;
}
