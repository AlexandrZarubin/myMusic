package com.example.mymusic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;


public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder> {

    private Context context;
    private List<Animal> animalList;

    public AnimalAdapter(Context context, List<Animal> animalList) {
        this.context = context;
        this.animalList = animalList;
    }

    @NonNull
    @Override
    public AnimalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemView = LayoutInflater.from(context).inflate(R.layout.item_animal, parent, false);
        return new AnimalViewHolder(itemView);
    }
    @Override
    public void onBindViewHolder(@NonNull AnimalViewHolder holder, int position) {

        Animal animal = animalList.get(position);
        holder.animalNameTextView.setText(animal.getName());
        holder.animalInfoTextView.setText(animal.getType() + ", " + animal.getAge() + " лет");
        holder.animalImageView.setImageResource(animal.getImageResId());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(context, "Вы выбрали: " + animal.getName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return animalList.size();
    }


    static class AnimalViewHolder extends RecyclerView.ViewHolder {

        ImageView animalImageView;
        TextView animalNameTextView;
        TextView animalInfoTextView;

        public AnimalViewHolder(@NonNull View itemView) {
            super(itemView);

            animalImageView = itemView.findViewById(R.id.animalImageView);
            animalNameTextView = itemView.findViewById(R.id.animalNameTextView);
            animalInfoTextView = itemView.findViewById(R.id.animalInfoTextView);
        }
    }
}