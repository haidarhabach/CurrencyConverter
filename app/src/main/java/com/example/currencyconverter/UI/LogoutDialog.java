package com.example.currencyconverter.UI;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.currencyconverter.R;

public class LogoutDialog extends DialogFragment {
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        AlertDialog.Builder mb = new AlertDialog.Builder(requireContext());
        mb.setTitle("Logout");
        mb.setMessage("Are you sure you want to logout?");
        mb.setPositiveButton("yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                SharedPreferences sp = requireContext().getSharedPreferences("login", MODE_PRIVATE);
                SharedPreferences.Editor sp1 =sp.edit();
                sp1.clear();
                sp1.apply();
//                zbta
                Intent i = new Intent(requireContext(),loginActivity.class);
//                              hay lymhe kel screen (tasks) l2den y htk bwhde jdede(login)

                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);

                startActivity(i);
                return;
            }
        });
        mb.setNegativeButton("no", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //do nothing
            }
        });
        return mb.create();
    }
}
