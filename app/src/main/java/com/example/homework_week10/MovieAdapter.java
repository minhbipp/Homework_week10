package com.example.homework_week10;



import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;

    // Source 83: Constructor
    public MovieAdapter(List<Movie> movies) {
        this.movies = movies;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Source 84: Inflate the layout we created in 4.1
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.movie_item, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        // Source 86, 104: Bind the data to the view
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movies.size(); // Source 87
    }

    // Source 92: ViewHolder inner class
    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView, yearTextView, genreTextView;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            yearTextView = itemView.findViewById(R.id.yearTextView);
            genreTextView = itemView.findViewById(R.id.genreTextView);
        }

        public void bind(Movie movie) {
            // Source 37, 57: Show placeholders for missing data
            titleTextView.setText(movie.getTitle());

            // Handle display of the year
            if (movie.getYear() == 0) {
                yearTextView.setText("Year: N/A");
            } else {
                yearTextView.setText("Year: " + movie.getYear());
            }

            genreTextView.setText("Genre: " + movie.getGenre());
        }
    }
}