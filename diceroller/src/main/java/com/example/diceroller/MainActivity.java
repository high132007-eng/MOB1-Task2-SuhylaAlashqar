package com.example.diceroller;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private final DiceGame game = new DiceGame();
    private final int[] images = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };
    private ImageView diceImage;
    private int result = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        diceImage = findViewById(R.id.diceImage);

        if (savedInstanceState != null) {
            result = savedInstanceState.getInt("result", 1);
        }

        showDice();
        findViewById(R.id.rollButton).setOnClickListener(view -> {
            result = game.roll();
            showDice();
        });
    }

    private void showDice() {
        diceImage.setImageResource(images[result - 1]);
        diceImage.setContentDescription(getString(R.string.dice_result, result));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("result", result);
        super.onSaveInstanceState(outState);
    }
}
