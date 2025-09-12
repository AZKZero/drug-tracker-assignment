package com.zero.rxnorm.repository.drugs;

import androidx.lifecycle.LiveData;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.db.DrugDao;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import lombok.SneakyThrows;

@Singleton
public class LocalDrugSource implements DrugSource {
    DrugDao dao;
    @Inject
    public LocalDrugSource(DrugDao dao) {
        this.dao = dao;
    }

    public List<Drug> getMyMedications() {
        return dao.getMyMedications();
    }

    public LiveData<List<Drug>> getMyMedicationsAsLiveData() {
        return dao.getMyMedicationsAsLiveData();
    }

    @SneakyThrows
    public void addNewDrug(Drug drug){
        var count = dao.countDrug();
        if (count>=7) {
            throw new Exception("You cannot add more than 7");
        }
       dao.insertDrug(drug);
    }

    @SneakyThrows
    public void createNewDrug(Drug drug){
        var count = dao.countCreatedDrug();
        if (count>=3) {
            throw new Exception("You cannot add more than 3");
        }
       dao.insertDrug(drug);
    }

    public void deleteDrug(Drug drug) {
        dao.deleteDrug(drug.getId());
    }

    public void clearAll() {
        dao.clearAll();
    }
}
