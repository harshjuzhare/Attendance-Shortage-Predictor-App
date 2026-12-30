package com.harsh.attendancepredictor;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.Snackbar;

/**
 * Entry point for the Attendance Shortage Predictor application.
 * The dashboard is the first screen; feature screens will be added as
 * separate modules in subsequent milestones.
 */
public class MainActivity extends AppCompatActivity {

    private View rootView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        rootView = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return windowInsets;
        });

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView navigation = findViewById(R.id.bottom_navigation);
        navigation.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.navigation_home) {
                return true;
            }

            String message;
            if (item.getItemId() == R.id.navigation_subjects) {
                message = getString(R.string.subjects_coming_soon);
            } else if (item.getItemId() == R.id.navigation_predictor) {
                message = getString(R.string.predictor_coming_soon);
            } else {
                message = getString(R.string.history_coming_soon);
            }
            Snackbar.make(rootView, message, Snackbar.LENGTH_SHORT).show();
            return true;
        });
    }
}
