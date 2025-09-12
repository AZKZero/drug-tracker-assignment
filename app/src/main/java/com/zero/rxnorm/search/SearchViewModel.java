package com.zero.rxnorm.search;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.repository.drugs.DrugRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class SearchViewModel extends ViewModel {

    private final DrugRepository repository;

    @Inject
    public SearchViewModel(DrugRepository repository) {
        this.repository = repository;
    }
    private final MutableLiveData<List<Drug>> drugsLiveData = new MutableLiveData<>();
    private final MutableLiveData<Throwable> drugsErrorLiveData = new MutableLiveData<>();

    public LiveData<List<Drug>> onDrugsFetched() {
        return drugsLiveData;
    }

    public LiveData<Throwable> onDrugsFetchError() {
        return drugsErrorLiveData;
    }

    void fetchDrugs(String name) {
        repository.getDrugs("SBD", name, drugsLiveData::postValue, error -> {
            drugsErrorLiveData.postValue(error);
           error.printStackTrace();
        });
    }
}
