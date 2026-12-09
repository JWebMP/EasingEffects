package com.jwebmp.plugins.easingeffects;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDevDependency;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JQEasingPageConfiguratorTest {
    private static final Class<JQEasingPageConfigurator> TYPE = JQEasingPageConfigurator.class;

    @AfterEach
    void restoreEnabled() {
        JQEasingPageConfigurator.setEnabled(true);
    }

    @Test
    void contributesOnlyTheBsdLicensedJQueryEasingPackageToThePackageJson() {
        TsDependency[] dependencies = TYPE.getAnnotationsByType(TsDependency.class);

        assertEquals(1, dependencies.length);
        // the npm package name is jquery.easing (BSD-3-Clause); the unlicensed "easing" package must not come back
        assertEquals("jquery.easing", dependencies[0].value());
        assertEquals("1.4.1", dependencies[0].version());
        assertEquals(0, TYPE.getAnnotationsByType(TsDevDependency.class).length);
    }

    @Test
    void loadsTheMinifiedScriptFromTheInstalledNpmPackageAfterJQuery() {
        NgScript[] scripts = TYPE.getAnnotationsByType(NgScript.class);

        assertEquals(1, scripts.length);
        // the explicit node_modules path is the convention of the other plugins; @angular/build also accepts a bare
        // module specifier, but the path must in any case name a file that the jquery.easing 1.4.1 package ships
        assertEquals("node_modules/jquery.easing/jquery.easing.min.js", scripts[0].value());
        assertTrue(scripts[0].sortOrder() > 1, "must load after jQuery (sort order 1) because it extends $.easing");
        assertFalse(scripts[0].value().contains("bower_components"));
        assertEquals(0, TYPE.getAnnotationsByType(NgStyleSheet.class).length);
    }

    @Test
    void thePluginMetadataAdvertisesTheSameVersionAsTheDependencyAndNeedsJQuery() {
        PluginInformation info = TYPE.getAnnotation(PluginInformation.class);

        assertEquals("1.4.1", info.pluginVersion());
        assertEquals(TYPE.getAnnotationsByType(TsDependency.class)[0].version(), info.pluginVersion());
        assertEquals("jquery", info.pluginDependancyUniqueIDs());
        assertEquals("easing", info.pluginUniqueName());
    }

    @Test
    void configureLeavesThePageUntouched() {
        com.jwebmp.core.Page<?> page = new com.jwebmp.core.Page<>();

        assertSame(page, new JQEasingPageConfigurator().configure(page));
        assertTrue(page.getChildren().isEmpty());
    }

    @Test
    void theEnabledSwitchIsSharedByAllInstances() {
        JQEasingPageConfigurator first = new JQEasingPageConfigurator();
        JQEasingPageConfigurator second = new JQEasingPageConfigurator();
        assertTrue(first.enabled());
        assertTrue(JQEasingPageConfigurator.isEnabled());

        JQEasingPageConfigurator.setEnabled(false);

        assertFalse(first.enabled());
        assertFalse(second.enabled());
        assertFalse(JQEasingPageConfigurator.isEnabled());
    }

    @Test
    void isRegisteredAsAPageConfiguratorService() {
        // the module descriptor and the classpath services file must both publish the configurator
        java.lang.module.ModuleDescriptor descriptor = TYPE.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named module");
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(TYPE.getName()));
        assertTrue(provided, "module-info provides IPageConfigurator with the configurator");
        assertNotNull(TYPE.getResource("/META-INF/services/" + IPageConfigurator.class.getName()));
    }
}
