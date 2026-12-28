package com.example.affirmations;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> affirmations = Arrays.asList(
                new Affirmation(R.drawable.affirmation_1, R.string.affirmation_1),
                new Affirmation(R.drawable.affirmation_2, R.string.affirmation_2),
                new Affirmation(R.drawable.affirmation_3, R.string.affirmation_3),
                new Affirmation(R.drawable.affirmation_4, R.string.affirmation_4),
                new Affirmation(R.drawable.affirmation_5, R.string.affirmation_5),
                new Affirmation(R.drawable.affirmation_6, R.string.affirmation_6)
        );

        RecyclerView list = findViewById(R.id.affirmationsList);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new AffirmationAdapter(affirmations));
        list.setHasFixedSize(true);
    }
}
