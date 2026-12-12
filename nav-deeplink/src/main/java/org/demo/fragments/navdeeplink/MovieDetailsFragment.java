package org.demo.fragments.navdeeplink;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.demo.fragments.core.data.Movies;
import org.demo.fragments.core.model.Movie;

import java.util.NoSuchElementException;

public class MovieDetailsFragment extends Fragment {

    public MovieDetailsFragment() {
        super(R.layout.fragment_movie_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        long movieId = requireArguments().getLong("movieId");
        try {
            Movie movie = Movies.find(movieId);
            ((TextView) view.findViewById(R.id.title)).setText(movie.toString());
            ((TextView) view.findViewById(R.id.description)).setText(movie.getDescription());
        } catch (NoSuchElementException e) {
            // Deep link with an unknown id: the screen stays and shows "Фильм не найден".
            ((TextView) view.findViewById(R.id.title)).setText(R.string.details_not_found);
            ((TextView) view.findViewById(R.id.description)).setText(e.getMessage());
        }
    }
}
