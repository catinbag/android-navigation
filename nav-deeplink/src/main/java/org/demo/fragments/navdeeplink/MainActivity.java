package org.demo.fragments.navdeeplink;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/** Holds the NavHostFragment. The graph in the layout opens the list at start. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
}
