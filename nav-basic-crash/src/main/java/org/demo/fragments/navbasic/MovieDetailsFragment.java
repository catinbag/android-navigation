package org.demo.fragments.navbasic;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import org.demo.fragments.core.data.Movies;
import org.demo.fragments.core.model.Movie;

public class MovieDetailsFragment extends Fragment {

    private static final String TAG = "CrashDemo";

    public MovieDetailsFragment() {
        super(R.layout.fragment_movie_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        long movieId = requireArguments().getLong("movieId");
        Movie movie = Movies.find(movieId);
        ((TextView) view.findViewById(R.id.title)).setText(movie.toString());
        ((TextView) view.findViewById(R.id.description)).setText(movie.getDescription());
        // Frame 8.2: action_list_to_details belongs to the list, not to this screen.
        // The educational call fails; the catch keeps the screen on the details.
        view.findViewById(R.id.button_wrong_action).setOnClickListener(v -> {
            try {
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_list_to_details);
            } catch (IllegalArgumentException e) {
                Log.e(TAG, e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        });
    }
}
