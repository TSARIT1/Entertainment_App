package com.example.musicapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.example.musicapp.database.SessionManager;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private CardView cardManageSongs, cardManageUsers;
    private Button btnLogout;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        sessionManager = new SessionManager(this);

        initViews();
        loadAdminData();
        setupListeners();
    }

    private void initViews() {
        tvWelcome = findViewById(R.id.tvWelcome);
        cardManageSongs = findViewById(R.id.cardManageSongs);
        cardManageUsers = findViewById(R.id.cardManageUsers);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void loadAdminData() {
        String adminName = sessionManager.getUserName();
        tvWelcome.setText("Welcome, " + (adminName != null ? adminName : "Admin") + "!");
    }

    private void setupListeners() {
        cardManageSongs.setOnClickListener(v -> {
            // Navigate to song management
        });

        cardManageUsers.setOnClickListener(v -> {
            // Navigate to user management
        });

        btnLogout.setOnClickListener(v -> {
            sessionManager.logoutUser();
            Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}