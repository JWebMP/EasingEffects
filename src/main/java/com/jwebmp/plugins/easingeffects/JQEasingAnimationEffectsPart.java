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

import com.jwebmp.core.generics.Direction;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

import jakarta.validation.constraints.NotNull;

/**
 * This is the universal easing animation object JavaScript part
 * <p>
 *
 * @author MMagon
 * 		<p>
 * 		<p>
 * @version 1.0
 * @since 2014 07 29
 */
public class JQEasingAnimationEffectsPart<J extends JQEasingAnimationEffectsPart<J>> extends JavaScriptPart<J> {

    /**
     * The easing object
     */
    private JQEasingEffects easing;
    /**
     * The duration object
     */
    private Integer duration;
    /**
     * The direction object
     */
    private Direction direction;

    /**
     * Creates a new instance of the easing javascript options
     */
    public JQEasingAnimationEffectsPart() {}

    /**
     * Construct a new animation effects part using the supplies parameters
     * <p>
     *
     * @param easing
     * 		The actual animation to apply
     * @param duration
     * 		The duration in ms to apply
     * @param direction
     * 		The direction in which to apply it
     */
    public JQEasingAnimationEffectsPart(JQEasingEffects easing, Integer duration, Direction direction) {
        this.easing = markerless(easing);
        this.duration = duration;
        this.direction = direction;
    }

    /**
     * Construct a new animation effects part using the supplies parameters
     * <p>
     *
     * @param easing
     * 		The actual animation to apply
     */
    public JQEasingAnimationEffectsPart(JQEasingEffects easing) {
        this.easing = markerless(easing);
    }

    /**
     * Construct a new animation effects part using the supplies parameters
     * <p>
     *
     * @param easing
     * 		The actual animation to apply
     * @param duration
     * 		The duration in ms to apply
     */
    public JQEasingAnimationEffectsPart(JQEasingEffects easing, Integer duration) {
        this.easing = markerless(easing);
        this.duration = duration;
    }

    /**
     * Returns the animation effect applied
     * <p>
     *
     * @return the easing, or null when none is set or when {@link JQEasingEffects#Unset} was chosen: that constant only
     * marks "no easing", is not a function on {@code jQuery.easing}, and would make jQuery throw a TypeError if it were
     * emitted as the easing name, so it is left out of the rendered options and jQuery uses its default
     */
    public JQEasingEffects getEasing() {
        return easing;
    }

    /**
     * Sets the animation effect to apply
     * <p>
     *
     * @param easing the easing, emitted by name as the {@code easing} option
     * @return this part
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setEasing(JQEasingEffects easing) {
        this.easing = markerless(easing);
        return (J) this;
    }

    /**
     * Gets the duration in ms applied
     * <p>
     *
     * @return the duration in milliseconds, or null when none is set
     */
    public Integer getDuration() {
        return duration;
    }

    /**
     * Sets the duration in ms to apply
     * <p>
     *
     * @param duration the duration in milliseconds, emitted as the {@code duration} option
     * @return this part
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setDuration(Integer duration) {
        this.duration = duration;
        return (J) this;
    }

    /**
     * Gets the direction for the animation to perform
     * <p>
     *
     * @return the direction, or null when none is set
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the direction of the animation to perform
     * <p>
     *
     * @param direction the direction, emitted as the {@code direction} option
     * @return this part
     */
    @SuppressWarnings("unchecked")
    @NotNull
    public @org.jspecify.annotations.NonNull J setDirection(Direction direction) {
        this.direction = direction;
        return (J) this;
    }

    /**
     * {@link JQEasingEffects#Unset} only marks "no easing chosen"; it is not a function on {@code jQuery.easing}, so
     * it is stored as no easing and never rendered (jQuery would throw a TypeError for the unknown name).
     */
    private static JQEasingEffects markerless(JQEasingEffects easing) {
        return easing == JQEasingEffects.Unset ? null : easing;
    }
}
