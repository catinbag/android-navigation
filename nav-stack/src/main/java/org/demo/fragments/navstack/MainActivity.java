package org.demo.fragments.navstack;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "StackDemo";

    private TextView stackInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        stackInfo = findViewById(R.id.stack_info);
        NavHostFragment host = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host);
        NavController navController = host.getNavController();
        // Every navigation command passes here: log the current screen.
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            Log.i(TAG, "current destination: " + destination.getDisplayName());
            renderStack(host);
        });
        // The host holds the fragments; attach or detach of any fragment redraws the panel.
        host.getChildFragmentManager().registerFragmentLifecycleCallbacks(
                new FragmentManager.FragmentLifecycleCallbacks() {
                    @Override
                    public void onFragmentAttached(@NonNull FragmentManager fm,
                                                   @NonNull Fragment f, @NonNull Context context) {
                        renderStack(host);
                    }

                    @Override
                    public void onFragmentDetached(@NonNull FragmentManager fm,
                                                   @NonNull Fragment f) {
                        renderStack(host);
                    }
                }, false);
        renderStack(host);
    }

    // The panel shows the fragments of the host, top first: the visible back stack.
    private void renderStack(NavHostFragment host) {
        stackInfo.post(() -> {
            List<Fragment> fragments = host.getChildFragmentManager().getFragments();
            StringBuilder builder = new StringBuilder("Stack (top first):");
            for (int i = fragments.size() - 1; i >= 0; i--) {
                builder.append(' ').append(fragments.get(i).getClass().getSimpleName());
                if (i > 0) {
                    builder.append(" ▸");
                }
            }
            builder.append(" · depth ").append(fragments.size());
            stackInfo.setText(builder.toString());
        });
    }
}
