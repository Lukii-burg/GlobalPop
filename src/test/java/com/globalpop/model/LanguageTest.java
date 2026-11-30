
package com.globalpop.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LanguageTest {

    @Test
    void testDefaultConstructor() {
        Language language = new Language();

        assertNull(language.getLanguageName());
        assertEquals(0L, language.getSpeakers());
        assertEquals(0.0, language.getWorldPercentage());
    }

    @Test
    void testParameterizedConstructor() {
        Language language =
                new Language("English", 1500000000L, 18.5);

        assertEquals("English", language.getLanguageName());
        assertEquals(1500000000L, language.getSpeakers());
        assertEquals(18.5, language.getWorldPercentage(), 0.001);
    }

    @Test
    void testSetLanguage() {
        Language language = new Language();

        language.setLanguageName("Chinese");

        assertEquals("Chinese", language.getLanguageName());
    }

    @Test
    void testSetSpeakers() {
        Language language = new Language();

        language.setSpeakers(1200000000L);

        assertEquals(1200000000L, language.getSpeakers());
    }

    @Test
    void testSetWorldPercentage() {
        Language language = new Language();

        language.setWorldPercentage(15.75);

        assertEquals(15.75, language.getWorldPercentage(), 0.001);
    }

    @Test
    void testToString() {
        Language language =
                new Language("English", 900000000L, 11.23);

        String expected =
                "Language{language='English', speakers=900000000, worldPercentage=11.23%}";

        assertEquals(expected, language.toString());
    }
}
