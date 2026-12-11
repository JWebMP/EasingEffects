package com.jwebmp.plugins.easingeffects;

import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.services.IPageConfigurator;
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
    void easingLoadsWithoutTheJQueryModule() {
        assertTrue(ModuleLayer.boot().findModule("com.jwebmp.plugins.jquery").isEmpty());
        assertEquals("easeOutBounce", JQEasingEffects.easeOutBounce.name());
    }

    @Test
    void thePluginMetadataIdentifiesTheStandaloneEasingPlugin() {
        PluginInformation info = TYPE.getAnnotation(PluginInformation.class);

        assertEquals("1.4.1", info.pluginVersion());
        assertEquals("", info.pluginDependancyUniqueIDs());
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
