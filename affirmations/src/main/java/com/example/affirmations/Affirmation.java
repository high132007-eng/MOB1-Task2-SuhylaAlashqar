package com.example.affirmations;

public class Affirmation {
    private final int image;
    private final int text;

    public Affirmation(int image, int text) {
        this.image = image;
        this.text = text;
    }

    public int getImage() {
        return image;
    }

    public int getText() {
        return text;
    }
}
