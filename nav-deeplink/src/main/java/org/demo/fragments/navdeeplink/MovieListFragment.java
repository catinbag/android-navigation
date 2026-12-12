package org.demo.fragments.navdeeplink;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import org.demo.fragments.core.data.Movies;

public class MovieListFragment extends Fragment {

    public MovieListFragment() {
        super(R.layout.fragment_movie_list);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView list = view.findViewById(R.id.list);
        list.setAdapter(new MovieAdapter(Movies.sample(),
                movie -> openDetails(movie.getId())));
        // Programmatic deep link: the buttons run the same URI templates as the adb commands.
        view.findViewById(R.id.open_movie_one).setOnClickListener(
                v -> openByUri("movies-app://movie/1"));
        view.findViewById(R.id.open_movie_unknown).setOnClickListener(
                v -> openByUri("movies-app://movie/999"));
    }

    // The usual entry: the controller is taken from the graph host, the id travels in the Bundle.
    private void openDetails(long movieId) {
        Bundle args = new Bundle();
        args.putLong("movieId", movieId);
        NavHostFragment.findNavController(this)
                .navigate(R.id.action_list_to_details, args);
    }

    // The URI goes through the deep link matching: {movieId} becomes the movieId argument.
    private void openByUri(String uri) {
        NavHostFragment.findNavController(this).navigate(Uri.parse(uri));
    }
}
