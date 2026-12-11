package org.demo.fragments.navbasic;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MovieDetailsFragment extends Fragment {

    public MovieDetailsFragment() {
        super(R.layout.fragment_movie_details);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // Stub of stage 3: a fixed heading for every movie. The movieId argument is added in the main demo.
        ((TextView) view.findViewById(R.id.title)).setText(R.string.details_fixed_title);
        ((TextView) view.findViewById(R.id.description)).setText(R.string.details_fixed_description);
    }
}
