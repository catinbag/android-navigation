package org.demo.fragments.navtabs;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.demo.fragments.core.data.Movies;
import org.demo.fragments.core.model.Movie;

/** One page of the details ViewPager2. Reads the movie itself, like the details screen does. */
public class PageFragment extends Fragment {

    private static final String ARG_MOVIE_ID = "movie_id";
    private static final String ARG_MODE = "mode";

    static final String MODE_DESCRIPTION = "description";
    static final String MODE_REVIEWS = "reviews";

    public PageFragment() {
        super(R.layout.fragment_page);
    }

    public static PageFragment newInstance(long movieId, String mode) {
        Bundle args = new Bundle();
        args.putLong(ARG_MOVIE_ID, movieId);
        args.putString(ARG_MODE, mode);
        PageFragment fragment = new PageFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        long movieId = requireArguments().getLong(ARG_MOVIE_ID);
        TextView text = view.findViewById(R.id.page_text);
        if (MODE_REVIEWS.equals(requireArguments().getString(ARG_MODE))) {
            text.setText(R.string.reviews_page_text);
        } else {
            Movie movie = Movies.find(movieId);
            text.setText(movie.getDescription());
        }
    }
}
