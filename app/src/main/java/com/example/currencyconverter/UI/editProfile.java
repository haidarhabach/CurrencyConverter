package com.example.currencyconverter.UI;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.currencyconverter.R;
import com.example.currencyconverter.databinding.ActivityEditProfileBinding;
import com.example.currencyconverter.db.Info;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class editProfile extends AppCompatActivity {
    String name,email,country;
    int id ;
    private Uri selectedImageUri = null;
    private ActivityResultLauncher<String> pickImageLauncher;
ActivityEditProfileBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityEditProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPreferences sp = getSharedPreferences("login",MODE_PRIVATE);
        id=sp.getInt("user_id",-1);
//        if(id == -1)
//        {
//            Intent i = new Intent(editProfile.this, loginActivity.class);
//            startActivity(i);
//            finish();
//        }
        binding.cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        pickImageLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {

                        // display photo
                        binding.profileImage.setImageURI(uri);

                        // copy into file
                        String path = copyImageToInternalStorage(uri);

                        if (path != null) {
                            selectedImageUri = Uri.fromFile(new File(path));
                        }
                    }
                }
        );
        binding.profileImage.setOnClickListener(v -> pickImageLauncher.launch("image/*"));


        loadUserData();
    }

    private void loadUserData() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> {
            // every time update the photo reload and this lambda () like old syntax bs lltshel
            Info info = MainActivity.db.infoDao().getInfoById(id);
            if (info != null) {
                runOnUiThread(() -> {
                    binding.usernameEditText.setText(info.getName());
                    binding.emailEditText.setText(info.getEmail());
                    binding.countryEditText.setText(info.getCountry());

                    if (info.profileImageUri != null) {
                        binding.profileImage.setImageURI(Uri.parse(info.profileImageUri));
                    }
                });
            }
        });
    }
public  void delete(View v)
{
            DeleteDialog dialog = new DeleteDialog();
            dialog.show(getSupportFragmentManager(),"Delete_Dialog");
}

public  void logout (View v)
{
            LogoutDialog logout = new LogoutDialog();
            logout.show(getSupportFragmentManager(),"logout_Dialog");
}
    public void saveBtnHandler(View v)
    {
        if(!TextUtils.isEmpty(binding.usernameEditText.getText().toString()))
        {
         name =binding.usernameEditText.getText().toString();
        }
        if(!TextUtils.isEmpty(binding.countryEditText.getText().toString()))
        {
            country =binding.countryEditText.getText().toString();
        }
        if(!TextUtils.isEmpty(binding.emailEditText.getText().toString()))
        {
            email =binding.emailEditText.getText().toString();
        }

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(new Runnable() {
            @Override
            public void run() {
                Info i = MainActivity.db.infoDao().getInfoById(id);
                if(email!=null)
                {
                    i.email=email;
                }
                if(country!=null)
                {
                    i.country=country;
                }
                if(name!=null)
                {
                    i.user_name=name;
                }
//                save photo in db
                if (selectedImageUri != null) {
                    i.profileImageUri = selectedImageUri.toString();
                }
                MainActivity.db.infoDao().UpdateInfo(i);
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        setResult(RESULT_OK);
                        finish();
                    }
                });
            }
        });

    }
    private String copyImageToInternalStorage(Uri uri) {

        String fileName = "profile_" + System.currentTimeMillis() + ".jpg";

        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);

            File file = new File(getFilesDir(), fileName);

            OutputStream outputStream = new FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int len;

            while ((len = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, len);
            }

            outputStream.close();
            inputStream.close();

            return file.getAbsolutePath();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}