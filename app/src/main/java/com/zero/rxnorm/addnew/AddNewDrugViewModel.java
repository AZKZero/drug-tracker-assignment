package com.zero.rxnorm.addnew;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.repository.drugs.DrugRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class AddNewDrugViewModel extends ViewModel {

    private final DrugRepository repository;

    @Inject
    public AddNewDrugViewModel(DrugRepository repository) {
        this.repository = repository;
    }

    private final MutableLiveData<Void> onAddSuccessLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public LiveData<Void> onAddSuccess() {
        return onAddSuccessLiveData;
    }

    public LiveData<String> onError() {
        return errorLiveData;
    }

    void createDrug(Drug drug) {
        repository.createDrug(
                drug,
                onAddSuccessLiveData::postValue,
                error -> errorLiveData.postValue(error.getMessage()));
    }

    void clearDrugs() {
        repository.clearDrugs();
    }
}
