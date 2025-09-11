package com.zero.rxnorm.details;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.BottomSheetDrugDetailsBinding;

import java.util.Optional;

public class DrugDetailsBottomSheet extends BottomSheetDialogFragment {

    private BottomSheetDrugDetailsBinding binding;

    private Listener listener;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = BottomSheetDrugDetailsBinding.inflate(inflater);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        binding.btnAddToMedication.setOnClickListener(v -> dismiss());
        Optional.ofNullable(getArguments())
                .<Drug>map(bundle -> bundle.getParcelable("drug"))
                .ifPresentOrElse(drug -> {
                    binding.prop1.setText("name: " + drug.getName());
                    binding.prop2.setText("psn: " + drug.getPsn());
                    binding.btnAddToMedication.setOnClickListener(v -> {
                        listener.onAdd(drug);
                        dismiss();
                    });
                }, this::dismiss);

    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            );
        }
    }

    public DrugDetailsBottomSheet setDrug(Drug drug) {
        var bundle = Optional.ofNullable(getArguments())
                .orElseGet(Bundle::new);
        bundle.putParcelable("drug", drug);
        setArguments(bundle);
        return this;
    }

    public DrugDetailsBottomSheet setListener(Listener listener) {
        this.listener = listener;
        return this;
    }

    public interface Listener {
        void onAdd(Drug drug);
    }
}
