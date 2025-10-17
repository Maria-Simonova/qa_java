package com.example;

import java.util.List;

public class Lion {

    boolean hasMane;
    private Predator predator;
    private Reproducible reproducible;

    public Lion(String sex, Predator predator, Reproducible reproducible) throws Exception {
        if ("Самец".equals(sex)) {
            hasMane = true;
        } else if ("Самка".equals(sex)) {
            hasMane = false;
        } else {
            throw new Exception("Используйте допустимые значения пола животного - самей или самка");
        }
        this.predator = predator;
        this.reproducible = reproducible;
    }

    public int getKittens() {
        return reproducible.getKittens();
    }

    public boolean doesHaveMane() {
        return hasMane;
    }

    public List<String> getFood() throws Exception {
        return predator.eatMeat();
    }
}