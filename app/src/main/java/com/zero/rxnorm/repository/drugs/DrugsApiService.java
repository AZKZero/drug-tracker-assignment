package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.DrugsResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface DrugsApiService {
    @GET("REST/drugs.json")
    Call<DrugsResponse> getDrugs(@Query("name") String drugName, @Query("expand") String expand);
}
