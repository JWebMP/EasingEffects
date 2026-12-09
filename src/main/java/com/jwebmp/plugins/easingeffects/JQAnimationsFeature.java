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

import com.jwebmp.core.Feature;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.plugins.ComponentInformation;

/**
 * @author GedMarc
 */
@ComponentInformation(
        name = "Easing Animations ",
        description = "Specifies an easing animation for a component",
        url = "http://easings.net/")
public class JQAnimationsFeature<J extends JQAnimationsFeature<J>> extends Feature<J, JavaScriptPart<?>, J> {

    /**
     * The opening effect
     */
    private JQEasingEffects openingEffect;
    /**
     * The closing effect
     */
    private JQEasingEffects closingEffect;
    /**
     * The movement speed in milliseconds (default 2500)
     */
    private int movementSpeed = 2500;

    /**
     * Creates an animation with a closing and opening effect at 2500 milliseconds
     *
     * @param openingEffect The effect to use on opening
     * @param closingEffect The effect to use on closing
     */
    public JQAnimationsFeature(JQEasingEffects openingEffect, JQEasingEffects closingEffect) {
        this(openingEffect, closingEffect, 2500);
    }

    /**
     * Creates an animation with a closing and opening effect at the movement speed in milliseconds
     *
     * @param openingEffect The effect to use on opening
     * @param closingEffect The effect to use on closing
     * @param movementSpeed The speed in ms
     */
    public JQAnimationsFeature(JQEasingEffects openingEffect, JQEasingEffects closingEffect, int movementSpeed) {
        super("animations");
        this.openingEffect = openingEffect;
        this.closingEffect = closingEffect;
        this.movementSpeed = movementSpeed;
    }

    /**
     * Creates an animation with a closing and opening effect at 2500 milliseconds
     *
     * @param effect Adds an effect to closing and opening with 2500 milliseconds
     */
    public JQAnimationsFeature(JQEasingEffects effect) {
        this(effect, effect, 2500);
    }

    @Override
    protected void assignFunctionsToComponent() {
        // No config required
    }

    /**
     * Returns the easing applied when the component opens
     *
     * @return the opening effect
     */
    public JQEasingEffects getOpeningEffect() {
        return openingEffect;
    }

    /**
     * Sets the easing applied when the component opens
     *
     * @param openingEffect the opening effect
     * @return this feature
     */
    @SuppressWarnings("unchecked")
    public J setOpeningEffect(JQEasingEffects openingEffect) {
        this.openingEffect = openingEffect;
        return (J) this;
    }

    /**
     * Returns the easing applied when the component closes
     *
     * @return the closing effect
     */
    public JQEasingEffects getClosingEffect() {
        return closingEffect;
    }

    /**
     * Sets the easing applied when the component closes
     *
     * @param closingEffect the closing effect
     * @return this feature
     */
    @SuppressWarnings("unchecked")
    public J setClosingEffect(JQEasingEffects closingEffect) {
        this.closingEffect = closingEffect;
        return (J) this;
    }

    /**
     * Returns the animation duration
     *
     * @return the movement speed in milliseconds (default 2500)
     */
    public int getMovementSpeed() {
        return movementSpeed;
    }

    /**
     * Sets the animation duration
     *
     * @param movementSpeed the movement speed in milliseconds
     * @return this feature
     */
    @SuppressWarnings("unchecked")
    public J setMovementSpeed(int movementSpeed) {
        this.movementSpeed = movementSpeed;
        return (J) this;
    }
}
