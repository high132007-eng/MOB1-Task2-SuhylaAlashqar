package com.example.courseslist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseHolder> {
    private final List<Course> courses;

    public CourseAdapter(List<Course> courses) {
        this.courses = courses;
    }

    @NonNull
    @Override
    public CourseHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseHolder holder, int position) {
        Course course = courses.get(position);
        holder.image.setImageResource(course.getImage());
        holder.name.setText(course.getName());
        holder.count.setText(String.valueOf(course.getCount()));
        holder.count.setContentDescription(holder.itemView.getContext()
                .getString(R.string.lesson_count, course.getCount()));
    }

    @Override
    public int getItemCount() {
        return courses.size();
    }

    public static class CourseHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView count;

        public CourseHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.courseImage);
            name = itemView.findViewById(R.id.courseName);
            count = itemView.findViewById(R.id.courseCount);
        }
    }
}
