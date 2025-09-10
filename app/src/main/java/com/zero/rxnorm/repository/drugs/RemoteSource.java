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
public class RemoteSource implements Source {
    private final ApiService apiService;

    @Inject
    public RemoteSource(ApiService apiService) {
        this.apiService = apiService;
    }

    @Override
    public List<Drug> getDrugsList(String tty) {
        try {
            var a = apiService.getDrugs().execute();
            if (a.isSuccessful()) {
                return Optional.ofNullable(a.body())
                        .map(DrugsResponse::getDrugGroup)
                        .map(DrugGroup::getConceptGroup).flatMap(groups -> groups.stream().filter(group -> group.getTty().equalsIgnoreCase("sbd")).findFirst())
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
