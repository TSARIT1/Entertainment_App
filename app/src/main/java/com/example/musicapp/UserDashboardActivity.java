package com.example.musicapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.example.musicapp.database.SessionManager;

public class UserDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private CardView cardHome, cardPlaylists, cardRecent;
    private Button btnLogout;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        sessionManager = new SessionManager(this);

        initViews();
        loadUserData();
        setupListeners();
    }

    private void initViews() {
        tvWelcome = findViewById(R.id.tvWelcome);
        cardHome = findViewById(R.id.cardHome);
        cardPlaylists = findViewById(R.id.cardPlaylists);
        cardRecent = findViewById(R.id.cardRecent);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void loadUserData() {
        String userName = sessionManager.getUserName();
        tvWelcome.setText("Welcome, " + (userName != null ? userName : "User") + "!");
    }

    private void setupListeners() {
        cardHome.setOnClickListener(v -> {
            // Navigate to home/music categories
        });

        cardPlaylists.setOnClickListener(v -> {
            // Navigate to playlists
        });

        cardRecent.setOnClickListener(v -> {
            // Navigate to recently played
        });

        btnLogout.setOnClickListener(v -> {
            sessionManager.logoutUser();
            Intent intent = new Intent(UserDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}