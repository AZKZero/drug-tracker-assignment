package com.zero.rxnorm.home;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.firebase.auth.FirebaseAuth;
import com.zero.rxnorm.IntroActivity;
import com.zero.rxnorm.addnew.AddDrugActivity;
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

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            finishAffinity();
            viewModel.clearDrugs();
            startActivity(new Intent(this, IntroActivity.class));
            return;
        }

        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.medications.setAdapter(adapter);
        adapter.attachGestureCallbackToRecyclerView(binding.medications);

        viewModel.getDrugLiveData().observe(this, adapter::setItems);
        viewModel.onError().observe(this, s -> {
            Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
        });
        binding.addMedication.setOnClickListener(v -> {
            launcher.launch(new Intent(this, SearchActivity.class));
        });
        binding.addNewDrug.setOnClickListener(v -> {
            startActivity(new Intent(this, AddDrugActivity.class));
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

        binding.toolbar.setNavigationOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            finishAffinity();
            viewModel.clearDrugs();
            startActivity(new Intent(this, IntroActivity.class));
        });
    }

    @Override
    public void onDeleteSwiped(Drug drug) {
        viewModel.deleteDrug(drug);
    }

    @Override
    public void onDrugClicked(Drug drug) {
        Intent intent = new Intent(Intent.ACTION_INSERT)
                .setData(CalendarContract.Events.CONTENT_URI)
                .putExtra(CalendarContract.Events.TITLE, "Take Medication")
                .putExtra(CalendarContract.Events.DESCRIPTION, drug.getName());

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No Calendar app found", Toast.LENGTH_SHORT).show();
        }
    }
}
