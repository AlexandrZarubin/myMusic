package com.example.mymusic;

public class Animal {

    private String name;
    private String type;
    private int age;
    private int imageResId;

    public Animal(String name, String type, int age, int imageResId) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getAge() { return age; }
    public int getImageResId() { return imageResId; }
}