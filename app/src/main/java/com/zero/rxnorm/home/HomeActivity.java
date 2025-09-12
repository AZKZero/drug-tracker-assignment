package com.zero.rxnorm.home;

import android.content.Intent;
import android.os.Bundle;
import android.provider.AlarmClock;
import android.util.Log;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.ActivityHomeBinding;
import com.zero.rxnorm.search.SearchActivity;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeActivity extends AppCompatActivity implements MyMedicationAdapter.MyMedicationAdapterCallback {
    private HomeViewModel viewModel;

    private final MyMedicationAdapter adapter = new MyMedicationAdapter(this);

    private ActivityHomeBinding binding;

    private ActivityResultLauncher<Intent> launcher;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.medications.setAdapter(adapter);
        adapter.attachGestureCallbackToRecyclerView(binding.medications);

        viewModel.getDrugLiveData().observe(this, adapter::setItems);
        binding.addMedication.setOnClickListener(v -> {
            launcher.launch(new Intent(this, SearchActivity.class));
        });

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            Drug drug = data.getParcelableExtra("drug");
                            Log.e("TAG", "onCreate: "+drug);
                            viewModel.saveDrug(drug);
                        }
                    }
                }
        );
    }

    @Override
    public void onDeleteSwiped(Drug drug) {
        viewModel.deleteDrug(drug);
    }

    @Override
    public void onDrugClicked(Drug drug) {
        Intent intent = new Intent(AlarmClock.ACTION_SHOW_ALARMS);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
