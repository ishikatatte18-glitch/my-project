package com.example.healthconnect;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;

public class SplashScrren extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_scrren);

        // Load animations
        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_animation);
        Animation textAnim = AnimationUtils.loadAnimation(this, R.anim.splash_text_animation);

        // Find views
        ImageView ivLogo = findViewById(R.id.ivSplashLogo);
        TextView tvAppName = findViewById(R.id.tvAppName);
        TextView tvAppCategory = findViewById(R.id.tvAppCategory);
        TextView tvTagline = findViewById(R.id.tvTagline);
        LinearLayout loadingDots = findViewById(R.id.loadingDots);

        // Start animations
        ivLogo.startAnimation(logoAnim);
        tvAppName.startAnimation(textAnim);
        tvAppCategory.startAnimation(textAnim);
        tvTagline.startAnimation(textAnim);
        loadingDots.startAnimation(textAnim);

        // Transition to LoginActivity after delay
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashScrren.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 3000); // 3 seconds delay
    }
}
