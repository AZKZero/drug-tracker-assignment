package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.data.model.drugs.DrugGroup;
import com.zero.rxnorm.data.model.drugs.DrugsResponse;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class RemoteDrugSource implements DrugSource {
    private final DrugsApiService drugsApiService;

    @Inject
    public RemoteDrugSource(DrugsApiService drugsApiService) {
        this.drugsApiService = drugsApiService;
    }

    public List<Drug> getDrugsList(String tty, String name) {
        try {
            var a = drugsApiService.getDrugs(name, "psn").execute();
            if (a.isSuccessful()) {
                return Optional.ofNullable(a.body())
                        .map(DrugsResponse::getDrugGroup)
                        .map(DrugGroup::getConceptGroup).flatMap(groups -> groups.stream().filter(group -> group.getTty().equalsIgnoreCase(tty)).findFirst())
                        .map(group1 -> group1.getDrugs().stream().limit(10).collect(Collectors.toList()))
                        .orElse(List.of());
            } else {
                // nothing for now
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
    }
}
