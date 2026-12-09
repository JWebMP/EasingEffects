package com.jwebmp.plugins.easingeffects;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The enum constant names are emitted verbatim as the jQuery easing name, so they have to match the functions that
 * {@code jQuery.easing} really registers.
 */
class JQEasingEffectsTest {

    /**
     * The easing functions registered by jquery.easing 1.4.1 (jquery.easing.js, {@code $.extend($.easing, {...})}) plus
     * {@code jswing}, which that package assigns before extending, and {@code linear}, which jQuery core registers.
     * {@code def} is the default-easing pointer and is not an easing name.
     */
    private static final Set<String> JQUERY_EASING_FUNCTIONS = Set.of(
            "linear", "swing", "jswing",
            "easeInQuad", "easeOutQuad", "easeInOutQuad",
            "easeInCubic", "easeOutCubic", "easeInOutCubic",
            "easeInQuart", "easeOutQuart", "easeInOutQuart",
            "easeInQuint", "easeOutQuint", "easeInOutQuint",
            "easeInSine", "easeOutSine", "easeInOutSine",
            "easeInExpo", "easeOutExpo", "easeInOutExpo",
            "easeInCirc", "easeOutCirc", "easeInOutCirc",
            "easeInElastic", "easeOutElastic", "easeInOutElastic",
            "easeInBack", "easeOutBack", "easeInOutBack",
            "easeInBounce", "easeOutBounce", "easeInOutBounce");

    /** Names accepted in the same option slot by dependent plugins that are not jquery.easing functions. */
    private static final Set<String> NON_EASING_NAMES = Set.of("slide", "fadeIn", "fadeOut", "Unset");

    private static Set<String> constantNames() {
        return Arrays.stream(JQEasingEffects.values()).map(Enum::name).collect(Collectors.toCollection(LinkedHashSet::new));
    }

    @Test
    void everyEasingConstantIsAFunctionThatJQueryEasingDefines() {
        Set<String> unknown = constantNames();
        unknown.removeAll(JQUERY_EASING_FUNCTIONS);
        unknown.removeAll(NON_EASING_NAMES);
        assertTrue(unknown.isEmpty(), "constants with no matching jQuery.easing function: " + unknown);
    }

    @Test
    void everyFunctionThatJQueryEasingDefinesIsAvailableAsAConstant() {
        Set<String> missing = new LinkedHashSet<>(JQUERY_EASING_FUNCTIONS);
        missing.removeAll(constantNames());
        assertTrue(missing.isEmpty(), "jQuery.easing functions without a constant: " + missing);
    }

    @Test
    void theNonEasingNamesDependentsRelyOnAreStillPresent() {
        // toastr show/hide methods and the jq-layout effect name use these in the same option slot
        assertEquals(NON_EASING_NAMES, constantNames().stream().filter(NON_EASING_NAMES::contains).collect(Collectors.toSet()));
    }

    @Test
    void theNameIsTheEmittedEasingNameIncludingTheMixedCaseOnes() {
        assertEquals("easeInOutBack", JQEasingEffects.easeInOutBack.toString());
        assertEquals("easeOutBounce", JQEasingEffects.easeOutBounce.name());
        assertSame(JQEasingEffects.easeInOutElastic, JQEasingEffects.valueOf("easeInOutElastic"));
    }

    @Test
    void anUnknownEasingNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> JQEasingEffects.valueOf("easeInOutBackwards"));
        // names are case sensitive exactly like the jQuery.easing registry
        assertThrows(IllegalArgumentException.class, () -> JQEasingEffects.valueOf("easeinoutback"));
    }

    @Test
    void everyFamilyHasEaseInEaseOutAndEaseInOutVariants() {
        for (String family : new String[]{"Quad", "Cubic", "Quart", "Quint", "Sine", "Expo", "Circ", "Elastic", "Back", "Bounce"}) {
            for (String prefix : new String[]{"easeIn", "easeOut", "easeInOut"}) {
                assertDoesNotThrow(() -> JQEasingEffects.valueOf(prefix + family), prefix + family);
            }
        }
    }
}
