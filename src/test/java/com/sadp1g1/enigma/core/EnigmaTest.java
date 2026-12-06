package com.sadp1g1.enigma.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnigmaTest {

    // Rotors I-II-III, reflector B, with the given start letters
    private Enigma machine(char left, char middle, char right) {
        return new Enigma(Rotor.I, Rotor.II, Rotor.III, Reflector.B, left, middle, right);
    }

    @Test
    void knownHistoricalVector() {
        // Reference result for I-II-III, reflector B, start AAA
        assertEquals("BDZGO", machine('A', 'A', 'A').process("AAAAA"));
    }

    @Test
    void startPositionsAreShown() {
        assertEquals("ADU", machine('A', 'D', 'U').positions());
    }

    @Test
    void doubleStepping() {
        Enigma e = machine('A', 'D', 'U');
        e.press('A');
        assertEquals("ADV", e.positions());
        e.press('A');
        assertEquals("AEW", e.positions());
        e.press('A');
        assertEquals("BFX", e.positions());   // the middle rotor steps twice in a row
    }

    @Test
    void sameSettingsDecrypt() {
        String plain = "HELLO, WORLD!";
        String cipher = machine('Q', 'W', 'E').process(plain);
        // A fresh machine with the same settings turns the cipher back into the original
        assertEquals(plain, machine('Q', 'W', 'E').process(cipher));
    }

    @Test
    void letterNeverEncryptsToItself() {
        Enigma e = machine('A', 'A', 'A');
        for (int i = 0; i < 1000; i++) {
            char letter = (char) ('A' + i % 26);
            assertNotEquals(letter, e.press(letter));
        }
    }

    @Test
    void nonLettersStayAndLowercaseIsAccepted() {
        // Space is kept and does not turn the rotors
        assertEquals("BD Z", machine('A', 'A', 'A').process("aa a"));
    }
}