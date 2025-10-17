package com.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FelineTest {
    @Test
    public void testEatMeatReturnsFoodForPredator() throws Exception {
        Feline feline = new Feline();

        List<String> food = feline.eatMeat();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void testGetFamilyReturnsFeline() {
        Feline feline = new Feline();

        String family = feline.getFamily();

        assertEquals("Кошачьи", family);
    }

    @Test
    public void testGetKittensReturnsOne() {

        Feline feline = new Feline();

        int kittensCount = feline.getKittens();

        assertEquals(1, kittensCount);
    }

    @Test
    public void testGetKittensWithParameterReturnsFive() {

        Feline feline = new Feline();

        int kittensCount = feline.getKittens(5);

        assertEquals(5, kittensCount);
    }


}
