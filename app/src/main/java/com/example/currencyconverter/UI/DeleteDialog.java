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
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import com.example.currencyconverter.db.Info;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DeleteDialog extends DialogFragment {
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder mb = new AlertDialog.Builder(requireContext());
        mb.setTitle("Delete");
        mb.setMessage("are you sure want to delete your account ?");
        mb.setPositiveButton("Yes", (dialog, which) -> {

            AppCompatActivity activity = (AppCompatActivity) getActivity();
            if (activity == null) return;

            SharedPreferences sp = activity.getSharedPreferences("login", MODE_PRIVATE);
            int id = sp.getInt("user_id", -1);
            sp.edit().clear().apply();

            Executors.newSingleThreadExecutor().execute(() -> {

                Info i = MainActivity.db.infoDao().getUserByID(id);
                if (i != null) {
                    MainActivity.db.massegDao().DeleteUserRelatedToMasseg(i.id);
                    MainActivity.db.infoDao().DeleteInfo(i);
                }

                activity.runOnUiThread(() -> {

                    if (activity.isFinishing() || activity.isDestroyed()) return;

                    Intent intent = new Intent(activity, loginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                    activity.startActivity(intent);
                    activity.finish();
                });
            });
        });
        mb.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            //do not do anything
            }
        });
        return mb.create();
    }
}
