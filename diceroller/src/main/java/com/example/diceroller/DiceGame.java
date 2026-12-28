package com.example.diceroller;

import java.util.Random;

public class DiceGame {
    private final Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1;
    }
}
