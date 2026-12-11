package org.demo.fragments.navstack;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import org.demo.fragments.core.data.Movies;
import org.demo.fragments.core.model.Movie;

public class MovieDetailsFragment extends Fragment {

    public MovieDetailsFragment() {
        super(R.layout.fragment_movie_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        long movieId = requireArguments().getLong("movieId");
        Movie movie = Movies.find(movieId);
        ((TextView) view.findViewById(R.id.title)).setText(movie.toString());
        ((TextView) view.findViewById(R.id.description)).setText(movie.getDescription());
        // The programmatic pop: the same as the system Back, but from code.
        view.findViewById(R.id.button_pop).setOnClickListener(v ->
                NavHostFragment.findNavController(this).popBackStack());
    }
}
