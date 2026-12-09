package com.jwebmp.plugins.easingeffects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings({"rawtypes", "unchecked"})
class JQAnimationsFeatureTest {

    @Test
    void theSingleEffectConstructorUsesItForOpeningAndClosingAt2500Milliseconds() {
        JQAnimationsFeature<?> feature = new JQAnimationsFeature(JQEasingEffects.easeInBack);

        assertEquals(JQEasingEffects.easeInBack, feature.getOpeningEffect());
        assertEquals(JQEasingEffects.easeInBack, feature.getClosingEffect());
        assertEquals(2500, feature.getMovementSpeed());
    }

    @Test
    void theTwoEffectConstructorKeepsTheDefaultSpeed() {
        JQAnimationsFeature<?> feature = new JQAnimationsFeature(JQEasingEffects.easeInBounce, JQEasingEffects.easeOutBounce);

        assertEquals(JQEasingEffects.easeInBounce, feature.getOpeningEffect());
        assertEquals(JQEasingEffects.easeOutBounce, feature.getClosingEffect());
        assertEquals(2500, feature.getMovementSpeed());
    }

    @Test
    void theFullConstructorTakesTheSpeedInMilliseconds() {
        JQAnimationsFeature<?> feature = new JQAnimationsFeature(JQEasingEffects.swing, JQEasingEffects.linear, 400);

        assertEquals(400, feature.getMovementSpeed());
    }

    @Test
    void settersReturnTheSameFeatureAndChangeTheValues() {
        JQAnimationsFeature feature = new JQAnimationsFeature(JQEasingEffects.swing);

        Object returned = feature.setOpeningEffect(JQEasingEffects.easeInQuad)
                .setClosingEffect(JQEasingEffects.easeOutQuad)
                .setMovementSpeed(75);

        assertSame(feature, returned);
        assertEquals(JQEasingEffects.easeInQuad, feature.getOpeningEffect());
        assertEquals(JQEasingEffects.easeOutQuad, feature.getClosingEffect());
        assertEquals(75, feature.getMovementSpeed());
    }

    @Test
    void theFeatureNeedsNoScriptOfItsOwnBecauseTheEasingIsAppliedByTheOwningComponent() {
        // the effects are only data carried for dependants; the feature itself renders no script
        assertEquals("", new JQAnimationsFeature(JQEasingEffects.easeInOutSine).renderJavascript().toString());
    }
}
