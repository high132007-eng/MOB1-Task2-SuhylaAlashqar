package com.example.lemonade;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private final LemonadeGame game = new LemonadeGame();
    private final int[] images = {
            R.drawable.lemon_tree, R.drawable.lemon_squeeze,
            R.drawable.lemon_drink, R.drawable.lemon_restart
    };
    private final int[] instructions = {
            R.string.select_lemon, R.string.squeeze_lemon,
            R.string.drink_lemonade, R.string.restart_lemonade
    };
    private final int[] descriptions = {
            R.string.tree_desc, R.string.lemon_desc,
            R.string.drink_desc, R.string.empty_desc
    };
    private ImageView lemonImage;
    private TextView instruction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        lemonImage = findViewById(R.id.lemonImage);
        instruction = findViewById(R.id.instruction);

        if (savedInstanceState != null) {
            game.restore(savedInstanceState.getInt("stage"),
                    savedInstanceState.getInt("squeezesLeft"));
        }

        updateScreen();
        lemonImage.setOnClickListener(view -> {
            game.tap();
            updateScreen();
        });
    }

    private void updateScreen() {
        int stage = game.getStage();
        lemonImage.setImageResource(images[stage]);
        lemonImage.setContentDescription(getString(descriptions[stage]));
        instruction.setText(instructions[stage]);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("stage", game.getStage());
        outState.putInt("squeezesLeft", game.getSqueezesLeft());
        super.onSaveInstanceState(outState);
    }
}
