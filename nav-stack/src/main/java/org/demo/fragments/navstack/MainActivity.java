package org.demo.fragments.navstack;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "StackDemo";

    private TextView stackInfo;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        stackInfo = findViewById(R.id.stack_info);
        NavHostFragment host = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host);
        navController = host.getNavController();
        // Every navigation command passes here: log the current screen.
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            Log.i(TAG, "current destination: " + destination.getDisplayName());
            renderStack();
        });
        renderStack();
    }

    // The panel shows the NavController back stack, top first: the visible navigation stack.
    private void renderStack() {
        stackInfo.post(() -> {
            List<NavBackStackEntry> destinations = new ArrayList<>();
            for (NavBackStackEntry entry : navController.getCurrentBackStack().getValue()) {
                // The queue also holds the root graph entry; only screens are shown.
                if (!(entry.getDestination() instanceof NavGraph)) {
                    destinations.add(entry);
                }
            }
            StringBuilder builder = new StringBuilder("Stack (top first):");
            for (int i = destinations.size() - 1; i >= 0; i--) {
                builder.append(' ').append(shortName(destinations.get(i)));
                if (i > 0) {
                    builder.append(" ▸");
                }
            }
            builder.append(" · depth ").append(destinations.size());
            stackInfo.setText(builder.toString());
        });
    }

    // "org.demo.fragments.navstack:id/movie_details" becomes "movie_details".
    private static String shortName(NavBackStackEntry entry) {
        String name = entry.getDestination().getDisplayName();
        int id = name.lastIndexOf('/');
        return id >= 0 ? name.substring(id + 1) : name;
    }
}
