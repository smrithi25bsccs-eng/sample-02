package com.kindnesskarma.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kindnesskarma.app.ui.ActivityFragment;
import com.kindnesskarma.app.ui.ChallengesFragment;
import com.kindnesskarma.app.ui.CommunityMapFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected;
            int id = item.getItemId();
            if (id == R.id.nav_activity) {
                selected = new ActivityFragment();
            } else if (id == R.id.nav_map) {
                selected = new CommunityMapFragment();
            } else {
                selected = new ChallengesFragment();
            }
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, selected)
                    .commit();
            return true;
        });

        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_challenges);
        }
    }
}
