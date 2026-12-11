package org.demo.fragments.frtransactions;

/** How the list calls the Activity. The Navigation modules do not need this interface. */
public interface OnMovieClickListener {
    void onMovieClick(long movieId);
}
