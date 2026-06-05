package com.example.currencyconverter.UI;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;


import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.currencyconverter.databinding.ActivityProfileBinding;
import com.example.currencyconverter.db.Info;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ProfileActivity extends AppCompatActivity {
    SharedPreferences sp;
    ActivityResultLauncher<Intent> activityResultLauncher ;
    ActivityProfileBinding binding;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        sp=getSharedPreferences("login",MODE_PRIVATE);
        SharedPreferences prefs =
                getSharedPreferences("settings", MODE_PRIVATE);

        boolean darkMode = prefs.getBoolean("dark_mode", false);
        loadinfo();

        if (darkMode) {
            binding.toolbar.setBackgroundColor(Color.BLACK);
            binding.toolbar.setTitleTextColor(Color.WHITE);


        } else {
            binding.toolbar.setBackgroundColor(Color.WHITE);
            binding.toolbar.setTitleTextColor(Color.BLACK);

        }

        activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult o) {
                        if(o.getResultCode()==RESULT_OK)
                        {
                            loadinfo();
                        }
                    }


                });

        setSupportActionBar(binding.toolbar);

        // Enable back arrow
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("My Profile");
        }
    }

    private void loadinfo() {

        int user_id = sp.getInt("user_id",-1);
        if(user_id==-1)
        {
            Intent i = new Intent(ProfileActivity.this, loginActivity.class);
            startActivity(i);
            finish();

        }


        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                Info info = MainActivity.db.infoDao().getInfoById(user_id);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        binding.userNametvProfile.setText(info.getName());
                        binding.emailtvProfile.setText(info.getEmail());
                        binding.countrytvProfile.setText(info.getCountry());
                        if(info.profileImageUri != null){
                            binding.profileImg.setImageURI(Uri.parse(info.profileImageUri));
                        }
                    }
                });
            }
        });



    }
    public void editButtonHandler(View v)
    {
        Intent i = new Intent(ProfileActivity.this,editProfile.class);
        activityResultLauncher.launch(i);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish(); // goes back to MainActivity
        return true;
    }
}
