package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.ConceptGroup;
import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.data.model.drugs.DrugGroup;
import com.zero.rxnorm.data.model.drugs.DrugsResponse;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class RemoteDrugSource implements DrugSource {
    private final DrugsApiService drugsApiService;

    @Inject
    public RemoteDrugSource(DrugsApiService drugsApiService) {
        this.drugsApiService = drugsApiService;
    }

    public List<Drug> getDrugsList(String tty) {
        try {
            var a = drugsApiService.getDrugs("cymbalta", "psn").execute();
            if (a.isSuccessful()) {
                return Optional.ofNullable(a.body())
                        .map(DrugsResponse::getDrugGroup)
                        .map(DrugGroup::getConceptGroup).flatMap(groups -> groups.stream().filter(group -> group.getTty().equalsIgnoreCase(tty)).findFirst())
                        .map(ConceptGroup::getDrugs)
                        .orElse(List.of());
            } else {
                // something
            }
        } catch (Exception e) {
            // something
        }
        return Collections.emptyList();
    }
}
