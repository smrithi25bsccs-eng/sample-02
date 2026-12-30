package com.kindnesskarma.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.OvershootInterpolator;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION_MS = 2000L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View logo = findViewById(R.id.iv_splash_logo);
        View title = findViewById(R.id.tv_splash_title);
        View tagline = findViewById(R.id.tv_splash_tagline);

        logo.setScaleX(0.75f);
        logo.setScaleY(0.75f);
        logo.setAlpha(0f);
        title.setAlpha(0f);
        tagline.setAlpha(0f);

        logo.animate()
                .scaleX(1f)
                .scaleY(1f)
                .alpha(1f)
                .setDuration(700)
                .setInterpolator(new OvershootInterpolator())
                .start();

        title.animate()
                .alpha(1f)
                .setStartDelay(250)
                .setDuration(550)
                .start();

        tagline.animate()
                .alpha(1f)
                .setStartDelay(450)
                .setDuration(550)
                .start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            com.kindnesskarma.app.data.KarmaManager km = com.kindnesskarma.app.data.KarmaManager.getInstance(this);
            Class<?> target;
            if (!km.isOnboardingCompleted()) {
                target = OnboardingActivity.class;
            } else if (!km.isLoggedIn()) {
                target = AuthActivity.class;
            } else {
                target = MainActivity.class;
            }
            startActivity(new Intent(SplashActivity.this, target));
            finish();
        }, SPLASH_DURATION_MS);
    }
}
