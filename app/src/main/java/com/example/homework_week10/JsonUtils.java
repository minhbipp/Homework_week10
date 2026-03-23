package com.example.homework_week10;
import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {
    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();
        try {
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray jsonArray = new JSONArray(json);
            android.util.Log.d("JSON_DEBUG", "Total items in JSON: " + jsonArray.length());

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.optJSONObject(i);

                // Skip the empty {} in your file
                if (obj == null || obj.length() == 0) {
                    android.util.Log.d("JSON_DEBUG", "Skipping empty object at index " + i);
                    continue;
                }

                String title = obj.optString("title", "Unknown Title");

                // Handle the "nineteen-ninety-four" and negative year errors
                int year = 0;
                try {
                    Object yearVal = obj.get("year");
                    if (yearVal instanceof Integer) {
                        year = Math.abs((Integer) yearVal);
                    } else if (yearVal instanceof String) {
                        year = Integer.parseInt((String) yearVal);
                    }
                } catch (Exception e) {
                    year = 0; // This handles "nineteen-ninety-four"
                }

                movieList.add(new Movie(title, year, obj.optString("genre", "N/A"), null));
            }
            android.util.Log.d("JSON_DEBUG", "Successfully added movies: " + movieList.size());

        } catch (Exception e) {
            android.util.Log.e("JSON_DEBUG", "CRITICAL ERROR: " + e.getMessage());
        }
        return movieList;
    }
    private static void handleJsonException(Exception e) {
        e.printStackTrace();
    }
}