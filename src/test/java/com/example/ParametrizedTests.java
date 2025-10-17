package com.example;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ParametrizedTests {

    @Mock
    private Predator predator;

    @Mock
    private Reproducible reproducible;

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void testLionConstructorWithValidSexWorksCorrectly(String sex) throws Exception {
        Lion lion = new Lion(sex, predator, reproducible);

        if ("Самец".equals(sex)) {
            assertTrue(lion.doesHaveMane());
        } else {
            assertFalse(lion.doesHaveMane());
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "Оно", "Самса", "1", "Кабель"})
    void testLionConstructorWithInvalidSexThrowsException(String invalidSex) {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(invalidSex, predator, reproducible);
        });
        assertEquals("Используйте допустимые значения пола животного - самей или самка",
                exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4})
    void testFelineGetKittensWithParameterReturnsCorrectCount(int count) {
        Feline feline = new Feline();
        assertEquals(count, feline.getKittens(count));
    }
}