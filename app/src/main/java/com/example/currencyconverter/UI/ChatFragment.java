package com.example.currencyconverter.UI;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.currencyconverter.R;
import com.example.currencyconverter.databinding.FragmentChatBinding;
import com.example.currencyconverter.db.AppDataBase;
import com.example.currencyconverter.db.Masseg;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class ChatFragment extends Fragment {
    AppDataBase db;CustomAdapter adapter ;
    FragmentChatBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentChatBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        SharedPreferences sp = getActivity().getSharedPreferences("login",MODE_PRIVATE);
        int user_id = sp.getInt("user_id",-1);

        db = MainActivity.db;
        adapter=new CustomAdapter(new ArrayList<Masseg>());
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
//        ha hatyta mshen m ya3ml loading mn fo2

        layoutManager.setStackFromEnd(true);

        binding.chatRecycleView.setLayoutManager(layoutManager);
        binding.chatRecycleView.setAdapter(adapter);

        db.massegDao().getAllMasseg().observe(getViewLifecycleOwner(), new Observer<List<Masseg>>() {
            @Override
            public void onChanged(List<Masseg> massegs) {
                adapter= new CustomAdapter((ArrayList<Masseg>) massegs);
                binding.chatRecycleView.setAdapter(adapter);
            }
        });
    binding.sendBtn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Masseg x = new Masseg();
            x.text=binding.messageET.getText().toString();
            x.userId=user_id;
            x.timestamp=System.currentTimeMillis();
            binding.messageET.setText("");
            ExecutorService executorService = Executors.newSingleThreadExecutor();
            executorService.execute(new Runnable() {
                @Override
                public void run() {
                    db.massegDao().insertMessage(x);
                }
            });
        }
    });
    }
}