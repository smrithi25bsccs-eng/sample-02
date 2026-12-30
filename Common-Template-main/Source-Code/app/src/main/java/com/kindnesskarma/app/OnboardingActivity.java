package com.kindnesskarma.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.kindnesskarma.app.data.KarmaManager;

public class OnboardingActivity extends AppCompatActivity {

    private int currentPage = 0;

    private final String[] titles = {
            "Daily Challenges",
            "Log Good Deeds",
            "Earn Karma Points"
    };

    private final String[] descriptions = {
            "Take on bite-sized daily kindness challenges designed to brighten your community.",
            "Record any act of kindness—big or small—and track your positive impact over time.",
            "Collect Karma points, build your daily streak, and unlock community milestones."
    };

    private final int[] icons = {
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_edit,
            android.R.drawable.btn_star_big_on
    };

    private ImageView ivIcon;
    private TextView tvStep;
    private TextView tvTitle;
    private TextView tvDesc;
    private MaterialButton btnNext;
    private View dot1, dot2, dot3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        ivIcon = findViewById(R.id.iv_onboarding_icon);
        tvStep = findViewById(R.id.tv_onboarding_step);
        tvTitle = findViewById(R.id.tv_onboarding_title);
        tvDesc = findViewById(R.id.tv_onboarding_desc);
        btnNext = findViewById(R.id.btn_next);
        dot1 = findViewById(R.id.dot_1);
        dot2 = findViewById(R.id.dot_2);
        dot3 = findViewById(R.id.dot_3);

        findViewById(R.id.btn_skip).setOnClickListener(v -> finishOnboarding());
        btnNext.setOnClickListener(v -> {
            if (currentPage < titles.length - 1) {
                currentPage++;
                renderPage();
            } else {
                finishOnboarding();
            }
        });

        renderPage();
    }

    private void renderPage() {
        ivIcon.setImageResource(icons[currentPage]);
        tvStep.setText((currentPage + 1) + " of " + titles.length);
        tvTitle.setText(titles[currentPage]);
        tvDesc.setText(descriptions[currentPage]);
        btnNext.setText(currentPage == titles.length - 1 ? "Get Started" : "Next");

        int active = ContextCompat.getColor(this, R.color.primary);
        int inactive = ContextCompat.getColor(this, R.color.divider);
        dot1.setBackgroundColor(currentPage == 0 ? active : inactive);
        dot2.setBackgroundColor(currentPage == 1 ? active : inactive);
        dot3.setBackgroundColor(currentPage == 2 ? active : inactive);
    }

    private void finishOnboarding() {
        KarmaManager km = KarmaManager.getInstance(this);
        km.setOnboardingCompleted(true);
        Class<?> target = km.isLoggedIn() ? MainActivity.class : AuthActivity.class;
        startActivity(new Intent(this, target));
        finish();
    }
}
