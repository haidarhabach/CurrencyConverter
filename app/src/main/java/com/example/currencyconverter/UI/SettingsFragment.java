package com.example.currencyconverter.UI;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.Toast;

import com.example.currencyconverter.R;
import com.example.currencyconverter.databinding.FragmentSettingsBinding;

import java.util.Objects;


public class SettingsFragment extends Fragment {
FragmentSettingsBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding= FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SharedPreferences prefs =
                requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE);

        boolean savedMode = prefs.getBoolean("dark_mode", false);
        binding.darkMode.setChecked(savedMode);
//        listener 3al switch
        binding.rateAppbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW,
                        Uri.parse("market://details?id=" + "com.google.android.youtube"));
                startActivity(intent);
            }
        });
        binding.shareAppbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String shareText = "Check out this app: https://play.google.com/store/apps/details?id=com.google.android.youtube";
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
                Intent chooser = Intent.createChooser(shareIntent, "Share via");
                startActivity(chooser);
            }
        });
        ActivityResultLauncher<String> a = registerForActivityResult(new ActivityResultContracts.RequestPermission(),
                new ActivityResultCallback<Boolean>() {
                    @Override
                    public void onActivityResult(Boolean o) {
                      if(o)
                      {
                          dotheToast();
                      }
                    }
                });
            binding.notificationSwitch.setOnCheckedChangeListener(((buttonView, isChecked) ->{
                if(isChecked)
                {
                 if(ContextCompat.checkSelfPermission(requireContext(),android.Manifest.permission.POST_NOTIFICATIONS)
                 == PackageManager.PERMISSION_GRANTED)
                 {
                  dotheToast();
                 }
                 else if(shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS))
                 {
                     Toast.makeText(getContext(), "this permission use for notification", Toast.LENGTH_SHORT).show();
                    a.launch(Manifest.permission.POST_NOTIFICATIONS);
                 }
                 else {
                     a.launch(Manifest.permission.POST_NOTIFICATIONS);

                 }
                }
            } ));


        binding.darkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
//            3am ts2l sho button view w ischecked eh ? buttonview heye l check box lhtta w is checked lzer true or false
//hone 3am save l mode l3emlo click or unclick
            prefs.edit().putBoolean("dark_mode", isChecked).apply();
//change theme  here
            if (isChecked) {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO);
            }
//            change toolbar (for avoid the toolbar white in setting before go to main )
            Toolbar toolbar = requireActivity().findViewById(R.id.toolbar);
            if (isChecked) {
                toolbar.setTitleTextColor(Color.WHITE);

                toolbar.setBackgroundColor(Color.BLACK);
            } else {
                toolbar.setTitleTextColor(Color.BLACK);
                toolbar.setBackgroundColor(Color.WHITE);
            }
        });



    }

    private void dotheToast() {
        Toast.makeText(getContext(), "Notification Service has been Activated", Toast.LENGTH_SHORT).show();
    }
}