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

import com.jwebmp.core.base.html.interfaces.EasingAnimation;

/**
 * Defines the easing names available to jQuery based animations.
 * <p>
 * The constant names are emitted verbatim as the easing name, so every easing constant matches a function registered on
 * {@code jQuery.easing}: {@code linear} and {@code swing} come from jQuery itself, the {@code easeIn*}, {@code easeOut*}
 * and {@code easeInOut*} families, and {@code jswing}, come from the
 * <a href="https://github.com/gdsmith/jquery.easing">jquery.easing</a> 1.4.1 npm package (BSD-3-Clause). See
 * <a href="https://easings.net/">easings.net</a> for a visual reference of each curve.
 * <p>
 * {@link #slide}, {@link #fadeIn} and {@link #fadeOut} are not easing functions; they are the effect / method names that
 * dependent plugins accept in the same option slot (for example the toastr show and hide methods, or the layout
 * effect name) and are kept for compatibility. {@link #Unset} is a marker only and is not a jQuery easing.
 *
 * @author mmagon
 */
public enum JQEasingEffects implements EasingAnimation {
    /**
     * The jQuery built in constant speed easing
     */
    linear,
    /**
     * The jQuery effect name for sliding; not a jquery.easing function
     */
    slide,
    /**
     * The jQuery built in easing; jquery.easing redirects it to the default easing (easeOutQuad)
     */
    swing,
    /**
     * The original jQuery swing easing, preserved by jquery.easing as {@code jswing}
     */
    jswing,
    /**
     * The jQuery method name for fading in; not a jquery.easing function
     */
    fadeIn,
    /**
     * The jQuery method name for fading out; not a jquery.easing function
     */
    fadeOut,
    easeInQuad,
    easeOutQuad,
    easeInOutQuad,
    easeInCubic,
    easeOutCubic,
    easeInOutCubic,
    easeInQuart,
    easeOutQuart,
    easeInOutQuart,
    easeInQuint,
    easeOutQuint,
    easeInOutQuint,
    easeInExpo,
    easeOutExpo,
    easeInOutExpo,
    easeInSine,
    easeOutSine,
    easeInOutSine,
    easeInCirc,
    easeOutCirc,
    easeInOutCirc,
    easeInElastic,
    easeOutElastic,
    easeInOutElastic,
    easeInBack,
    easeOutBack,
    easeInOutBack,
    easeInBounce,
    easeOutBounce,
    easeInOutBounce,
    /**
     * Sets this field as not set
     */
    Unset
}
