package com.example.homework_week10;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    // Source 76, 77, 78: Declare the variables
    private RecyclerView movieRecyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Source 79

        setupRecyclerView(); // Source 80
        loadMovieData();    // Source 81
    }

    private void setupRecyclerView() {
        // Source 76: Link the variable to the ID in activity_main.xml
        movieRecyclerView = findViewById(R.id.movieRecyclerView);

        // This tells the list to draw items in a vertical column
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadMovieData() {
        // Source 81, 90: Use the utility to get the list from JSON
        movies = JsonUtils.loadMoviesFromJson(this);

        if (movies == null || movies.isEmpty()) {
            showError("No movie data found!"); // Source 82
        } else {
            // Source 83: Initialize the adapter with the data
            adapter = new MovieAdapter(movies);
            // Connect the adapter to the RecyclerView
            movieRecyclerView.setAdapter(adapter);
            adapter.notifyDataSetChanged();
        }
    }

    // Source 82: Method to show user-friendly error messages
    public void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show(); // Source 43
    }
}