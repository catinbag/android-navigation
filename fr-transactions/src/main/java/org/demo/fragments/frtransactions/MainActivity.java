package org.demo.fragments.frtransactions;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/** Module 0: the old navigation — the Activity drives FragmentManager transactions. */
public class MainActivity extends AppCompatActivity implements OnMovieClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // FragmentManager restores the fragments after rotation; the guard keeps one list.
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .add(R.id.container, MovieListFragment.class, null, "list")
                    .commit();
        }
    }

    @Override
    public void onMovieClick(long movieId) {
        showDetails(movieId);
    }

    // The old way: the factory method, replace() and the back stack. Compare with the action in nav-basic.
    void showDetails(long movieId) {
        Fragment details = MovieDetailsFragment.newInstance(movieId);
        getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.container, details, "details")
                .addToBackStack("details")
                .commit();
    }
}
