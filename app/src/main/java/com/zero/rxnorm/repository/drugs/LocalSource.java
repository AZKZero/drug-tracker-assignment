package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.db.DrugDao;

import java.util.Collections;
import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class LocalSource implements Source {
    DrugDao dao;
    @Inject
    public LocalSource(DrugDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Drug> getDrugsList(String tty) {
        return dao.getAllDrugs();
    }

    @Override
    public void addNewDrug(Drug drug) {
       dao.insertDrug(drug);
    }
}
