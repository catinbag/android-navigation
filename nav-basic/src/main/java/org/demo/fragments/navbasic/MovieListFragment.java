package org.demo.fragments.navbasic;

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
        list.setAdapter(new MovieAdapter(Movies.sample(), movie -> openDetails()));
    }

    // The controller is taken from the graph host, then the action id declared in the graph.
    private void openDetails() {
        NavController navController = NavHostFragment.findNavController(this);
        navController.navigate(R.id.action_list_to_details);
    }
}
