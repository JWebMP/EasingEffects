/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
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
