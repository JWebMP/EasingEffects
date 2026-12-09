/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jwebmp.plugins.easingeffects;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;

/**
 * @author GedMarc
 * @since 26 Feb 2017
 */
@PluginInformation(
        pluginName = "Easing Animations",
        pluginUniqueName = "easing",
        pluginDescription =
                "Animations are a huge part of making compelling web applications and sites. Users have come to expect highly responsive and interactive user interfaces. Animating your interface, however, is not necessarily straightforward. What should be animated, when, and what kind of feel should the animation have?"
                        + "<br/>In classic animation, the term for motion that starts slowly and accelerates is \"slow in,\" and for motion that starts quickly and decelerates is \"slow out.\" The terminology most commonly used on the web for these are “ease in? and “ease out,? respectively. Sometimes the two are combined, which is called \"ease in out.\" Easing, then, is really the process of making the animation less severe or pronounced.",
        pluginVersion = "1.4.1",
        pluginDependancyUniqueIDs = "jquery",
        pluginCategories = "animation, jquery,easing",
        pluginSubtitle = "A jQuery plugin from GSGD to give advanced easing options.",
        pluginGitUrl = "https://github.com/GedMarc/JWebMP-JQEasingEffects",
        pluginSourceUrl = "https://github.com/ai/easings.net",
        pluginWikiUrl = "https://github.com/GedMarc/JWebMP-JQEasingEffects/wiki",
        pluginOriginalHomepage = "http://easings.net/",
        pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins.javascript/jwebmp-easing-effects",
        pluginLastUpdatedDate = "2017/03/04",
        pluginGroupId = "com.jwebmp.plugins.javascript",
        pluginArtifactId = "jwebmp-easing-effects",
        pluginModuleName = "com.jwebmp.plugins.easingeffects",
        pluginStatus = PluginStatus.Released)
@TsDependency(value = "jquery.easing", version = "1.4.1")
@NgScript(value = "node_modules/jquery.easing/jquery.easing.min.js", sortOrder = 4)
public class JQEasingPageConfigurator implements IPageConfigurator<JQEasingPageConfigurator> {
    /**
     * If this configurator is enabled
     */
    private static boolean enabled = true;

    /**
     * A new instance of the page configurator
     */
    public JQEasingPageConfigurator() {
        // No config needed
    }

    @Override
    public IPage<?> configure(IPage<?> page) {
        return page;
    }

    /**
     * Method isEnabled returns the enabled of this JQEasingPageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @return the enabled (type boolean) of this JQEasingPageConfigurator object.
     */
    public static boolean isEnabled() {
        return JQEasingPageConfigurator.enabled;
    }

    /**
     * Method setEnabled sets the enabled of this JQEasingPageConfigurator object.
     * <p>
     * If this configurator is enabled
     *
     * @param mustEnable the enabled of this JQEasingPageConfigurator object.
     */
    public static void setEnabled(boolean mustEnable) {
        JQEasingPageConfigurator.enabled = mustEnable;
    }

    @Override
    public boolean enabled() {
        return JQEasingPageConfigurator.enabled;
    }
}
