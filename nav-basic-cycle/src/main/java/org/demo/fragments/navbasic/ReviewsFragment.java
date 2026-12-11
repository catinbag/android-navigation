package org.demo.fragments.navbasic;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class ReviewsFragment extends Fragment {

    public ReviewsFragment() {
        super(R.layout.fragment_reviews);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // The loop closes here. Frame 5.R1.2 adds popUpTo to this action in the graph.
        view.findViewById(R.id.button_to_list).setOnClickListener(v ->
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_reviews_to_list));
    }
}
