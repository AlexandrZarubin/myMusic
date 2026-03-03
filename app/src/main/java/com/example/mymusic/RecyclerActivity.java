package com.example.mymusic;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerActivity extends AppCompatActivity {

    private RecyclerView animalRecyclerView;
    private ArrayList<Animal> animalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler);

        animalRecyclerView = findViewById(R.id.animalRecyclerView);

        animalRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        animalList = new ArrayList<>();
        animalList.add(new Animal("Собака", "Домашнее", 3, R.drawable.dog));
        animalList.add(new Animal("Кошка", "Домашнее", 2, R.drawable.cat));
        animalList.add(new Animal("Лев", "Хищник", 5, R.drawable.lion));

        AnimalAdapter adapter = new AnimalAdapter(this, animalList);
        animalRecyclerView.setAdapter(adapter);
    }
}