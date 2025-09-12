package com.zero.rxnorm.addnew;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.ActivityAddNewBinding;

import java.util.Objects;
import java.util.Optional;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class AddDrugActivity extends AppCompatActivity {


    private ActivityAddNewBinding binding;
    private AddNewDrugViewModel viewModel;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddNewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(AddNewDrugViewModel.class);
        setListeners();
        viewModel.onAddSuccess().observe(this, unused -> {
            finish();
        });
        viewModel.onError().observe(this, error -> {
            Toast.makeText(this, "Error: " + error, Toast.LENGTH_SHORT).show();
        });
    }

    private void setListeners() {
        binding.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        binding.nameE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.name.setError(null);
            }
        });
        binding.rxcuiE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.rxcui.setError(null);
            }
        });
        binding.psnE.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                binding.psn.setError(null);
            }
        });

        binding.add.setOnClickListener(v -> validateInput());
    }

    private void validateInput() {
        var name = Optional.ofNullable(binding.nameE.getText()).map(Objects::toString).orElse("");
        if (name.isBlank()) {
            binding.name.setError("Invalid Name");
            return;
        }
        var rxcui = Optional.ofNullable(binding.rxcuiE.getText()).map(Objects::toString).orElse("");
        if (rxcui.isBlank()) {
            binding.rxcui.setError("Invalid Rxcui");
            return;
        }
        var psn = Optional.ofNullable(binding.psnE.getText()).map(Objects::toString).orElse("");
        if (psn.isBlank()) {
            binding.psn.setError("Invalid Psn");
            return;
        }

        addNewDrug(name, rxcui, psn);
    }

    private void addNewDrug(String name, String rxcui, String psn) {
        Drug drug = new Drug();
        drug.setName(name);
        drug.setRxcui(rxcui);
        drug.setPsn(psn);
        drug.setIsCreated(true);
        viewModel.createDrug(drug);
    }

}
