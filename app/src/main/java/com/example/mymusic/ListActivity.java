package com.example.mymusic;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<String> animals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        listView = findViewById(R.id.listView);

        animals = new ArrayList<>();
        animals.add("Собака");
        animals.add("Кошка");
        animals.add("Лев");
        animals.add("Тигр");
        animals.add("Слон");
        animals.add("Жираф");


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, animals);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedAnimals = animals.get(position);
                Toast.makeText(ListActivity.this, "Вы выбрали: " + selectedAnimals, Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}