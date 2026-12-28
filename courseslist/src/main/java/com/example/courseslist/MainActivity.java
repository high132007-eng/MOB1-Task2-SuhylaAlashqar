package com.example.courseslist;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Course> courses = Arrays.asList(
                new Course(R.drawable.course_architecture, R.string.architecture, 58),
                new Course(R.drawable.course_automotive, R.string.automotive, 30),
                new Course(R.drawable.course_biology, R.string.biology, 90),
                new Course(R.drawable.course_crafts, R.string.crafts, 121),
                new Course(R.drawable.course_business, R.string.business, 78),
                new Course(R.drawable.course_culinary, R.string.culinary, 118),
                new Course(R.drawable.course_design, R.string.design, 423),
                new Course(R.drawable.course_ecology, R.string.ecology, 28),
                new Course(R.drawable.course_engineering, R.string.engineering, 67),
                new Course(R.drawable.course_fashion, R.string.fashion, 92),
                new Course(R.drawable.course_finance, R.string.finance, 100),
                new Course(R.drawable.course_film, R.string.film, 165),
                new Course(R.drawable.course_gaming, R.string.gaming, 37),
                new Course(R.drawable.course_geology, R.string.geology, 290)
        );

        RecyclerView grid = findViewById(R.id.courseGrid);
        grid.setLayoutManager(new GridLayoutManager(this, 2));
        grid.setAdapter(new CourseAdapter(courses));
        grid.setHasFixedSize(true);
    }
}
