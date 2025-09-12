package com.zero.rxnorm.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.repository.drugs.DrugRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class HomeViewModel extends ViewModel {

    private final DrugRepository repository;

    @Inject
    public HomeViewModel(DrugRepository repository) {
        this.repository = repository;
    }
    private final MutableLiveData<List<Drug>> drugsLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public LiveData<List<Drug>> onDrugsFetched() {
        return drugsLiveData;
    }

    public LiveData<String> onError() {
        return errorLiveData;
    }

    void fetchDrugs() {
        repository.getMyMedications(drugsLiveData::postValue, error -> {
            // nothing at the moment
        });
    }

    public LiveData<List<Drug>> getDrugLiveData() {
        return repository.getMyMedicationsAsLiveData();
    }

    void deleteDrug(Drug drug) {
        repository.deleteDrug(drug);
    }

    void saveDrug(Drug drug) {
        repository.saveDrug(drug, error -> errorLiveData.postValue(error.getMessage()));
    }

    void clearDrugs() {
        repository.clearDrugs();
    }
}
