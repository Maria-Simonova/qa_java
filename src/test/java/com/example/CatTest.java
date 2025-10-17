package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import org.mockito.Mockito;

public class CatTest {

    @Test
    public void testGetFoodReturnsFoodFromPredator() throws Exception {
        Feline realFeline = new Feline();
        Feline felineSpy = Mockito.spy(realFeline);

        when(felineSpy.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(felineSpy);

        List<String> food = cat.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void testGetSoundReturnsMeow() {

        Cat cat = new Cat(new Feline());

        String sound = cat.getSound();

        assertEquals("Мяу", sound);
    }

}
