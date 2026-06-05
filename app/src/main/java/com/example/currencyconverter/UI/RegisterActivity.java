package com.example.currencyconverter.UI;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import com.example.currencyconverter.databinding.ActivityRegisterBinding;
import com.example.currencyconverter.db.AppDataBase;
import com.example.currencyconverter.db.Info;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {

    ActivityRegisterBinding binding;
    public AppDataBase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        db = Room.databaseBuilder(
                getApplicationContext(),
                AppDataBase.class,
                "chat_db"
        ).fallbackToDestructiveMigration().build();

        // Initialize click listeners
        setupClickListeners();
    }

    private void setupClickListeners() {
        // Register button click - IMPORTANT: Add onClick listener programmatically
        binding.regid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerbtnHandler(v);
            }
        });

        // Login link click
        binding.loginLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(RegisterActivity.this, loginActivity.class);
                startActivity(i);
                finish(); // Close register activity
            }
        });
    }

    public void registerbtnHandler(View v) {
        // Get input values
        String name = binding.edRegisterName.getText().toString().trim();
        String email = binding.edRegisterEmail.getText().toString().trim();
        String password = binding.edRegisterPass.getText().toString().trim();
        String confirmPassword = binding.edConfirmPass.getText().toString().trim();
        String country = binding.edRegisterCountry.getText().toString().trim();

        // Validate inputs
        if (!validateInputs(name, email, password, confirmPassword, country)) {
            return;
        }

        // Show loading state
        binding.regid.setText("Creating Account...");
        binding.regid.setEnabled(false);

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    // Check if user already exists with this email (if method exists)
                    // If you don't have getUserByEmail method, you can skip this check
                    // or implement it in your InfoDao

                    // Create new user
                    Info i = new Info();
                    i.user_name = name;
                    i.country = country;
                    i.email = email;
                    i.password = password;

                    // Insert into database
                    db.infoDao().InsertInfo(i);

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            // Show success message
                            Toast.makeText(RegisterActivity.this,
                                    "Registration successful!", Toast.LENGTH_SHORT).show();

                            // Navigate back to login
                            Intent intent = new Intent(RegisterActivity.this, loginActivity.class);
                            intent.putExtra("registered_email", email);
                            startActivity(intent);
                            finish();
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            binding.regid.setText("Create Account");
                            binding.regid.setEnabled(true);
                            Toast.makeText(RegisterActivity.this,
                                    "Registration failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

    private boolean validateInputs(String name, String email, String password,
                                   String confirmPassword, String country) {

        boolean isValid = true;

        // Reset errors
        binding.edRegisterName.setError(null);
        binding.edRegisterEmail.setError(null);
        binding.edRegisterPass.setError(null);
        binding.edConfirmPass.setError(null);
        binding.edRegisterCountry.setError(null);

        // Check for empty fields
        if (TextUtils.isEmpty(name)) {
            binding.edRegisterName.setError("Full name is required");
            binding.edRegisterName.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(email)) {
            binding.edRegisterEmail.setError("Email is required");
            binding.edRegisterEmail.requestFocus();
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.edRegisterEmail.setError("Please enter a valid email");
            binding.edRegisterEmail.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(password)) {
            binding.edRegisterPass.setError("Password is required");
            binding.edRegisterPass.requestFocus();
            isValid = false;
        } else if (password.length() < 6) {
            binding.edRegisterPass.setError("Password must be at least 6 characters");
            binding.edRegisterPass.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            binding.edConfirmPass.setError("Please confirm your password");
            binding.edConfirmPass.requestFocus();
            isValid = false;
        } else if (!password.equals(confirmPassword)) {
            binding.edConfirmPass.setError("Passwords do not match");
            binding.edConfirmPass.requestFocus();
            isValid = false;
        }

        if (TextUtils.isEmpty(country)) {
            binding.edRegisterCountry.setError("Country is required");
            binding.edRegisterCountry.requestFocus();
            isValid = false;
        }

        return isValid;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}