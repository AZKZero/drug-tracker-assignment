package com.zero.rxnorm.search;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.databinding.ActivitySeachBinding;
import com.zero.rxnorm.details.DrugDetailsBottomSheet;

import java.util.Objects;
import java.util.Optional;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SearchActivity extends AppCompatActivity implements SearchItemsAdapter.SearchItemsAdapterCallback, DrugDetailsBottomSheet.Listener {
    private SearchViewModel viewModel;

    private final SearchItemsAdapter adapter = new SearchItemsAdapter(this);

    private ActivitySeachBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);

        binding = ActivitySeachBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.medications.setAdapter(adapter);

//        viewModel.fetchDrugs(name);
        viewModel.onDrugsFetched().observe(this, items -> {
            binding.shadowScrim.setVisibility(GONE);
            adapter.setItems(items);
        });
        viewModel.onDrugsFetchError().observe(this, throwable -> {
            binding.shadowScrim.setVisibility(GONE);
        });
        binding.searchMedication.setOnClickListener(v -> {
            var text = Optional.ofNullable(binding.searchE.getText()).map(Objects::toString).orElse("");
            if (!text.isBlank()) {
                binding.shadowScrim.setVisibility(VISIBLE);
                viewModel.fetchDrugs(text);
            }
        });

//        binding.searchBar


    }

    @Override
    public void onItemClicked(Drug drug) {
        DrugDetailsBottomSheet bottomSheet = new DrugDetailsBottomSheet().setDrug(drug).setListener(this);
        bottomSheet.show(getSupportFragmentManager(), "bottom_sheet");
    }

    @Override
    public void onAdd(Drug drug) {
        setResult(RESULT_OK, new Intent().putExtra("drug", drug));
        finish();
    }
}
