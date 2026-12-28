package com.example.lemonade;

import java.util.Random;

public class LemonadeGame {
    private final Random random = new Random();
    private int stage;
    private int squeezesLeft;

    public int getStage() {
        return stage;
    }

    public int getSqueezesLeft() {
        return squeezesLeft;
    }

    public void restore(int stage, int squeezesLeft) {
        this.stage = stage;
        this.squeezesLeft = squeezesLeft;
    }

    public void tap() {
        switch (stage) {
            case 0:
                stage = 1;
                squeezesLeft = random.nextInt(3) + 2;
                break;
            case 1:
                squeezesLeft--;
                if (squeezesLeft <= 0) {
                    stage = 2;
                }
                break;
            case 2:
                stage = 3;
                break;
            default:
                stage = 0;
                squeezesLeft = 0;
                break;
        }
    }
}
