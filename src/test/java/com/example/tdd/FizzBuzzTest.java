package com.example.tdd;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    @Test
    void givenOne_whenFizzBuzz_thenReturnsOne() {
        // Arrange
        int input = 1;
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals("1", result);
    }

    @Test
    void givenMultipleOf3_whenFizzBuzz_thenReturnsFizz() {
        // Arrange
        int input = 3;
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals("Fizz", result);
    }

    @Test
    void givenMultipleOf5_whenFizzBuzz_thenReturnsBuzz() {
        // Arrange
        int input = 5;
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals("Buzz", result);
    }

    @Test
    void givenMultipleOf3And5_whenFizzBuzz_thenReturnsFizzBuzz() {
        // Arrange
        int input = 15;
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals("FizzBuzz", result);
    }

    @Test
    void givenZero_whenFizzBuzz_thenReturnsFizzBuzz() {
        // Arrange
        int input = 0;
        // Act
        String result = FizzBuzz.fizzbuzz(input);
        // Assert
        assertEquals("FizzBuzz", result);
    }

    @Test
    void givenNegativeNumbers_whenFizzBuzz_thenHandleProperly() {
        // Arrange & Act & Assert
        assertEquals("Fizz", FizzBuzz.fizzbuzz(-3), "-3 should be Fizz");
        assertEquals("Buzz", FizzBuzz.fizzbuzz(-5), "-5 should be Buzz");
        assertEquals("FizzBuzz", FizzBuzz.fizzbuzz(-15), "-15 should be FizzBuzz");
        assertEquals("-1", FizzBuzz.fizzbuzz(-1), "negative non-multiple returns itself");
    }
}
