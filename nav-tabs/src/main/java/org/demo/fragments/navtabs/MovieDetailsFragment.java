package org.demo.fragments.navtabs;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import androidx.viewpager2.widget.ViewPager2;

import org.demo.fragments.core.data.Movies;
import org.demo.fragments.core.model.Movie;

public class MovieDetailsFragment extends Fragment {

    @Nullable
    private TabLayoutMediator mediator;

    public MovieDetailsFragment() {
        super(R.layout.fragment_movie_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        long movieId = requireArguments().getLong("movieId");
        Movie movie = Movies.find(movieId);
        ((TextView) view.findViewById(R.id.title)).setText(movie.toString());

        ViewPager2 pager = view.findViewById(R.id.pager);
        pager.setAdapter(new DetailsPagerAdapter(this, movieId));

        TabLayout tabs = view.findViewById(R.id.tabs);
        // Frame 7.R4.1: the mediator binds the two pages to the two tabs.
        mediator = new TabLayoutMediator(tabs, pager,
                (tab, position) -> tab.setText(position == 0
                        ? R.string.tab_description : R.string.tab_reviews));
        mediator.attach();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Frame 7.R4.1: detach the mediator when the details View is destroyed.
        if (mediator != null) {
            mediator.detach();
            mediator = null;
        }
    }
}
