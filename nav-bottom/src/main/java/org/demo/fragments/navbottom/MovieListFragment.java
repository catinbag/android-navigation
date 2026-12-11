package org.demo.fragments.navbottom;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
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
    }

    // The controller is taken from the graph host; the movie id travels in the Bundle.
    private void openDetails(long movieId) {
        Bundle args = new Bundle();
        args.putLong("movieId", movieId);
        NavHostFragment.findNavController(this)
                .navigate(R.id.action_list_to_details, args);
    }
}
