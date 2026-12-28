package com.example.courseslist;

public class Course {
    private final int image;
    private final int name;
    private final int count;

    public Course(int image, int name, int count) {
        this.image = image;
        this.name = name;
        this.count = count;
    }

    public int getImage() {
        return image;
    }

    public int getName() {
        return name;
    }

    public int getCount() {
        return count;
    }
}
