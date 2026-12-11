package org.demo.fragments.navtabs;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/** Two pages inside the details screen: «Описание» and «Отзывы». */
public class DetailsPagerAdapter extends FragmentStateAdapter {

    private final long movieId;

    public DetailsPagerAdapter(@NonNull Fragment fragment, long movieId) {
        super(fragment);
        this.movieId = movieId;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return position == 0
                ? PageFragment.newInstance(movieId, PageFragment.MODE_DESCRIPTION)
                : PageFragment.newInstance(movieId, PageFragment.MODE_REVIEWS);
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
