package com.jwebmp.plugins.easingeffects;

import com.jwebmp.core.generics.Direction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JQEasingAnimationEffectsPartTest {

    @Test
    void allThreeOptionsAreEmittedAsAlphabeticallyOrderedJson() {
        JQEasingAnimationEffectsPart<?> part = new JQEasingAnimationEffectsPart<>(JQEasingEffects.easeInOutBack, 300, Direction.Vertical);

        assertEquals("{\n  \"direction\" : \"vertical\",\n  \"duration\" : 300,\n  \"easing\" : \"easeInOutBack\"\n}", part.toString());
    }

    @Test
    void theEasingOnlyConstructorEmitsJustTheEasing() {
        assertEquals("{\n  \"easing\" : \"swing\"\n}", new JQEasingAnimationEffectsPart<>(JQEasingEffects.swing).toString());
    }

    @Test
    void theEasingAndDurationConstructorOmitsTheDirection() {
        assertEquals("{\n  \"duration\" : 150,\n  \"easing\" : \"linear\"\n}",
                new JQEasingAnimationEffectsPart<>(JQEasingEffects.linear, 150).toString());
    }

    @Test
    void settersAreFluentAndReplaceTheValuesThatWereConstructed() {
        JQEasingAnimationEffectsPart<?> part = new JQEasingAnimationEffectsPart<>(JQEasingEffects.swing, 100, Direction.Horizontal);

        JQEasingAnimationEffectsPart<?> returned = part.setEasing(JQEasingEffects.easeOutBounce).setDuration(900).setDirection(Direction.Vertical);

        assertSame(part, returned);
        assertEquals(JQEasingEffects.easeOutBounce, part.getEasing());
        assertEquals(900, part.getDuration());
        assertEquals(Direction.Vertical, part.getDirection());
        assertEquals("{\n  \"direction\" : \"vertical\",\n  \"duration\" : 900,\n  \"easing\" : \"easeOutBounce\"\n}", part.toString());
    }

    @Test
    void anUnconfiguredPartHasNoValuesAndEmitsNothing() {
        JQEasingAnimationEffectsPart<?> part = new JQEasingAnimationEffectsPart<>();

        assertNull(part.getEasing());
        assertNull(part.getDuration());
        assertNull(part.getDirection());
        assertEquals("", part.toString());
    }

    @Test
    void nullingAValueRemovesItFromTheOutput() {
        JQEasingAnimationEffectsPart<?> part = new JQEasingAnimationEffectsPart<>(JQEasingEffects.swing, 100, Direction.Vertical);

        part.setDuration(null).setDirection(null);

        assertEquals("{\n  \"easing\" : \"swing\"\n}", part.toString());
    }

    @Test
    void theUnsetMarkerIsNotEmittedBecauseItIsNoJQueryEasing() {
        JQEasingAnimationEffectsPart<?> part = new JQEasingAnimationEffectsPart<>(JQEasingEffects.Unset, 100);
        assertNull(part.getEasing());
        assertEquals("{\n  \"duration\" : 100\n}", part.toString());
        assertEquals("", new JQEasingAnimationEffectsPart<>(JQEasingEffects.Unset).toString());
    }
}
