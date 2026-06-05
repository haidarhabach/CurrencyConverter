package com.example.currencyconverter.UI;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import com.example.currencyconverter.databinding.ActivityLoginBinding;
import com.example.currencyconverter.db.AppDataBase;
import com.example.currencyconverter.db.Info;
import com.example.currencyconverter.db.InfoDao;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class loginActivity extends AppCompatActivity {

    ActivityLoginBinding binding;
    AppDataBase db;
    InfoDao infoDao;
    SharedPreferences sp;
    ExecutorService executor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize components
        sp = getSharedPreferences("login", MODE_PRIVATE);
        executor = Executors.newSingleThreadExecutor();

        // Initialize database
        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDataBase.class,
                "chat_db"
        ).fallbackToDestructiveMigration().build();
        infoDao = db.infoDao();

        // Setup UI theme
        setupTheme();

        // Setup click listeners
        setupClickListeners();

        // Check if user is already logged in
        checkExistingLogin();
    }

    private void setupTheme() {
        LinearLayout loginLayout = binding.layoutchange;
        int nightModeFlags = getResources().getConfiguration().uiMode &
                Configuration.UI_MODE_NIGHT_MASK;

        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
            // Dark Mode
            loginLayout.setBackgroundColor(Color.parseColor("#121212"));
        } else {
            // Light Mode
            loginLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        }
    }

    private void setupClickListeners() {
        // Login button click
        binding.loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        // Register button click
        binding.registerbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(loginActivity.this, RegisterActivity.class));
            }
        });

        // Check for registered email from RegisterActivity
        if (getIntent().hasExtra("registered_email")) {
            String email = getIntent().getStringExtra("registered_email");
            binding.userNameEdLogin.setText(email);
            Toast.makeText(this, "Registration successful! Please login.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void checkExistingLogin() {
        if (sp.contains("user_id")) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }

    public void loginUser() {
        String userName = binding.userNameEdLogin.getText().toString().trim();
        String password = binding.passwordEdLogin.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(userName)) {
            binding.userNameEdLogin.setError("Username is required");
            binding.userNameEdLogin.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            binding.passwordEdLogin.setError("Password is required");
            binding.passwordEdLogin.requestFocus();
            return;
        }

        // Show loading state
        binding.loginButton.setText("Logging in...");
        binding.loginButton.setEnabled(false);

        // Check login in background thread
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    // Check if user exists
                    Info user = infoDao.checkUserInfo(userName);

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            binding.loginButton.setText("Login");
                            binding.loginButton.setEnabled(true);

                            if (user == null) {
                                // User doesn't exist
                                Toast.makeText(loginActivity.this,
                                        "User not found. Please register first.",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }

                            // Check password
                            if (password.equals(user.getPassword())) {
                                // Login successful
                                SharedPreferences.Editor ed = sp.edit();
                                ed.putInt("user_id", user.getId());
                                ed.putString("user_name", user.getName());
                                ed.putString("user_email", user.getEmail());
                                ed.putString("user_country", user.getCountry());
                                ed.putBoolean("isLoggedIn", true);
                                ed.apply();

                                Toast.makeText(loginActivity.this,
                                        "Login successful!", Toast.LENGTH_SHORT).show();

                                // Navigate to MainActivity
                                Intent intent = new Intent(loginActivity.this, MainActivity.class);
                                startActivity(intent);
                                finish();
                            } else {
                                // Wrong password
                                Toast.makeText(loginActivity.this,
                                        "Invalid password. Please try again.",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            binding.loginButton.setText("Login");
                            binding.loginButton.setEnabled(true);
                            Toast.makeText(loginActivity.this,
                                    "Login failed: " + e.getMessage(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

    // Keep the old Login method for XML onClick compatibility
    public void Login(View v) {
        loginUser();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}