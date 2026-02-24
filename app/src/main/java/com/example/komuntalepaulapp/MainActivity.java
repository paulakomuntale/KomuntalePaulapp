
package com.example.komuntalepaulapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find all views
        resultText = findViewById(R.id.resultText);
        Button foodButton = findViewById(R.id.foodButton);
        Button movieButton = findViewById(R.id.movieButton);
        Button musicButton = findViewById(R.id.musicButton);
        Button travelButton = findViewById(R.id.travelButton);
        Button hobbyButton = findViewById(R.id.hobbyButton);

        // Set up button clicks
        foodButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites("🍕 Favorite Foods",
                        "Pizza", "Sushi", "Tacos", "Ice Cream", "Chocolate");
            }
        });

        movieButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites("🎬 Favorite Movies",
                        "The Matrix", "Inception", "Star Wars", "The Godfather", "Avatar");
            }
        });

        musicButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites("🎵 Favorite Music",
                        "Rock", "Pop", "Hip-Hop", "Jazz", "Classical");
            }
        });

        travelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites("✈️ Favorite Places",
                        "Paris", "Tokyo", "New York", "London", "Sydney");
            }
        });

        hobbyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFavorites("⚽ Favorite Hobbies",
                        "Reading", "Gaming", "Sports", "Photography", "Cooking");
            }
        });
    }

    private void showFavorites(String title, String... items) {
        StringBuilder message = new StringBuilder(title + "\n\n");
        for (String item : items) {
            message.append("• ").append(item).append("\n");
        }
        resultText.setText(message.toString());
    }
}