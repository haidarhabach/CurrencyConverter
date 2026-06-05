package com.example.currencyconverter.UI;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.currencyconverter.databinding.FragmentCurrencyConverterBinding;

import java.text.DecimalFormat;
import java.util.Objects;


public class CurrencyConverterFragment extends Fragment {
FragmentCurrencyConverterBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding= FragmentCurrencyConverterBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rateFrom,rateTo;
                rateFrom="1";
                rateTo= "0.85";
                double originalAmount = Double.parseDouble(Objects.requireNonNull(binding.AmountEd.getText()).toString());
                double amount = originalAmount;
                String from = binding.FromsourceSpinner.getSelectedItem().toString();
                String to  = binding.TotargetSpinner.getSelectedItem().toString();
                switch (from) {
                    case "USD":
                        rateFrom="1";
                        break;

                    case "LBP":
                        rateFrom="90000";
                        amount = amount / 90000;
                        break;

                    case "EUR":
                        rateFrom="0.85";
                        amount = amount / 0.85;
                        break;

                    case "GBP":
                        rateFrom="0.75";
                        amount = amount / 0.75;
                        break;

                    case "JPY":
                        rateFrom="155";

                        amount = amount / 155;
                        break;

                    case "SAR":
                        rateFrom="3.75";

                        amount = amount / 3.75;
                        break;

                    case "AED":
                        rateFrom="3.67";

                        amount = amount / 3.67;
                        break;

                    case "CAD":
                        rateFrom="1.37";

                        amount = amount / 1.37;
                        break;

                    case "KWD":
                        rateFrom="0.30";

                        amount = amount / 0.30;
                        break;

                    case "RUB":
                        rateFrom="79";
                        amount = amount / 79;
                        break;
                }

                switch (to) {
                    case "USD":
                        rateTo="1";
                        break;

                    case "LBP":
                        rateTo="90.000";

                        amount = amount * 90000;
                        break;

                    case "EUR":
                        rateTo="0.85";

                        amount = amount * 0.85;
                        break;

                    case "GBP":
                        rateTo="0.75";
                        amount = amount * 0.75;
                        break;

                    case "JPY":
                        rateTo="155";
                        amount = amount * 155;
                        break;

                    case "SAR":
                        rateTo="3.75";
                        amount = amount * 3.75;
                        break;

                    case "AED":
                        rateTo="3.67";
                        amount = amount * 3.67;
                        break;

                    case "CAD":
                        rateTo="1.37";
                        amount = amount * 1.37;
                        break;

                    case "KWD":
                        rateTo="0.30";
                        amount = amount * 0.30;
                        break;

                    case "RUB":
                        rateTo="79";
                        amount = amount * 79;
                        break;
                }
                DecimalFormat df = new DecimalFormat("#,###.00");
                binding.resultTv.setText(String.valueOf(df.format(amount)));
                binding.rateNameSourceTv.setText(from);
                binding.rateNameTargetTv.setText(to);
                binding.rateSourceTv.setText(rateFrom);
                binding.rateTargetTv.setText(rateTo);

            }
        });

    }
}