package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.db.DrugDao;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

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

    public void addNewDrug(Drug drug) {
       dao.insertDrug(drug);
    }
}
