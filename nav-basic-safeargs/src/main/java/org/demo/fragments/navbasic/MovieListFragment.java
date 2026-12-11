package org.demo.fragments.navbasic;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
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

    // The generated Directions class carries the action id and the typed argument.
    private void openDetails(long movieId) {
        NavDirections action = MovieListFragmentDirections.actionListToDetails(movieId);
        NavHostFragment.findNavController(this).navigate(action);
    }
}
