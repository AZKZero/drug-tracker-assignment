package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.DrugsResponse;

import retrofit2.Call;

public interface ApiService {
    Call<DrugsResponse> getDrugs();
}
