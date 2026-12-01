package com.team14.report;

import com.team14.input.UserInput;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for the shared parameter checks used by the report constructors.
 */
class ValidationTest {

    // ------------------------------------------------------------ requireText

    @Test
    @DisplayName("requireText returns a valid text")
    void requireTextReturnsValidText() {
        assertEquals(
                "Europe",
                Validation.requireText("Europe", "Continent"),
                "Valid text should be returned unchanged"
        );
    }

    @Test
    @DisplayName("requireText removes spaces around the text")
    void requireTextTrimsText() {
        assertEquals(
                "Europe",
                Validation.requireText("  Europe  ", "Continent"),
                "Surrounding whitespace should be trimmed from valid text"
        );
    }

    @Test
    @DisplayName("requireText throws IllegalArgumentException for null")
    void requireTextThrowsOnNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Validation.requireText(null, "Continent"),
                "Null text should throw IllegalArgumentException"
        );
    }

    @Test
    @DisplayName("requireText includes field name in null error message")
    void requireTextNullMessageNamesField() {

        String message = null;
        try {
            Validation.requireText(null, "Continent");
        } catch (IllegalArgumentException error) {
            message = error.getMessage();
        }

        assertEquals(
                "Continent cannot be empty.",
                message,
                "Error message should name the empty field"
        );
    }

    @Test
    @DisplayName("requireText rejects empty text")
    void requireTextRejectsEmpty() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Validation.requireText("", "Region"),
                "Empty text should throw IllegalArgumentException"
        );
    }

    @Test
    @DisplayName("requireText rejects blank text")
    void requireTextRejectsWhitespace() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Validation.requireText("   ", "Region"),
                "Blank text should throw IllegalArgumentException"
        );
    }

    // ----------------------------------------------------------- requirePositive

    @Test
    @DisplayName("requirePositive accepts 1")
    void requirePositiveAcceptsOne() {
        assertEquals(
                1,
                Validation.requirePositive(1, "N"),
                "Smallest positive integer (1) should be accepted"
        );
    }

    @Test
    @DisplayName("requirePositive returns a larger positive number unchanged")
    void requirePositiveReturnsLargerNumber() {
        assertEquals(
                50,
                Validation.requirePositive(50, "N"),
                "Positive integer should be returned unchanged"
        );
    }

    @Test
    @DisplayName("requirePositive throws IllegalArgumentException for 0")
    void requirePositiveThrowsOnZero() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Validation.requirePositive(0, "Number of cities"),
                "Zero should throw IllegalArgumentException"
        );
    }

    @Test
    @DisplayName("requirePositive includes field name in zero error message")
    void requirePositiveZeroMessageNamesField() {

        String message = null;
        try {
            Validation.requirePositive(0, "Number of cities");
        } catch (IllegalArgumentException error) {
            message = error.getMessage();
        }

        assertEquals(
                "Number of cities must be greater than 0.",
                message,
                "Error message should explain that the field must be greater than 0"
        );
    }

    @Test
    @DisplayName("requirePositive rejects negative numbers")
    void requirePositiveRejectsNegative() {
        assertThrows(
                IllegalArgumentException.class,
                () -> Validation.requirePositive(-3, "N"),
                "Negative number should throw IllegalArgumentException"
        );
    }

    // ------------------------------------------------------------- requireInput

    @Test
    @DisplayName("requireInput returns the same user input source")
    void requireInputReturnsSameObject() {

        UserInput userInput = new UserInput(new Scanner(""));

        assertSame(
                userInput,
                Validation.requireInput(userInput),
                "requireInput should return the same UserInput instance"
        );
    }

    @Test
    @DisplayName("requireInput throws NullPointerException for null")
    void requireInputThrowsOnNull() {
        assertThrows(
                NullPointerException.class,
                () -> Validation.requireInput(null),
                "Null user input should throw NullPointerException"
        );
    }

    @Test
    @DisplayName("requireInput explains null input in error message")
    void requireInputNullMessageExplainsFailure() {

        String message = null;
        try {
            Validation.requireInput(null);
        } catch (NullPointerException error) {
            message = error.getMessage();
        }

        assertEquals(
                "User input cannot be null.",
                message,
                "Error message should state that user input cannot be null"
        );
    }

    // ------------------------------------------------------------ utility class

    @Test
    @DisplayName("Validation cannot be instantiated")
    void utilityClassCannotBeInstantiated() throws Exception {

        Constructor<Validation> constructor =
                Validation.class.getDeclaredConstructor();
        constructor.setAccessible(true);

        Throwable cause = null;
        try {
            constructor.newInstance();
        } catch (InvocationTargetException error) {
            cause = error.getCause();
        }

        assertInstanceOf(
                UnsupportedOperationException.class,
                cause,
                "Validation constructor should fail with UnsupportedOperationException"
        );
    }
}