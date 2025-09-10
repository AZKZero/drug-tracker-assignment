package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;

import java.util.List;

public interface Source {
    List<Drug> getDrugsList(String tty);

    default void addNewDrug(Drug drug) {
        // nothing
    }
}
