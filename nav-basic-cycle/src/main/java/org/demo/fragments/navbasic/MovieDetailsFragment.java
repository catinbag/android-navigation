package org.demo.fragments.navbasic;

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
        // The second leg of the loop: forward to the reviews screen.
        view.findViewById(R.id.button_reviews).setOnClickListener(v ->
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_details_to_reviews));
    }
}
