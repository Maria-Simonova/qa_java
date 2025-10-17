package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import java.util.List;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class LionTest {
    @Mock
    Predator predator;

    @Mock
    Reproducible reproducible;

    @Test
    public void testLionConstructorWithMaleSexSetsMane() throws Exception {
        Lion lion = new Lion("Самец", predator, reproducible);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testLionConstructorWithFemaleSexNoMane() throws Exception {
        Lion lion = new Lion("Самка", predator, reproducible);
        assertFalse(lion.doesHaveMane());
    }

    @Test
    public void testLionConstructorWithInvalidSexThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("Оно", predator, reproducible);
        });
        assertEquals("Используйте допустимые значения пола животного - самей или самка",
                exception.getMessage());
    }
    @Test
    public void testGetFoodShouldReturnFoodForPredator() throws Exception {
        when(predator.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самец", predator, reproducible);
        List<String> food = lion.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }
    @Test
    public void testGetFoodShouldThrowExceptionWhenAnimalTypeIsNotCorrect() throws Exception{
        when(predator.eatMeat()).thenThrow(new Exception("Неизвестный вид животного, используйте значение Травоядное или Хищник"));

        Lion lion = new Lion("Самец", predator, reproducible);

        Exception exception = assertThrows(Exception.class, () -> {
            lion.getFood();
        });

        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());

    }
    @Test
    public void testGetFoodCallsEatMeatOnce() throws Exception {
        when(predator.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Lion lion = new Lion("Самец", predator, reproducible);

        lion.getFood();

        verify(predator, times(1)).eatMeat();
    }

    @Test
    public void testGetKittensReturnsCountFromReproducible() throws Exception {
        when(reproducible.getKittens()).thenReturn(1);
        Lion lion = new Lion("Самка", predator, reproducible);

        int kittensCount = lion.getKittens();

        assertEquals(1, kittensCount);
    }

}
