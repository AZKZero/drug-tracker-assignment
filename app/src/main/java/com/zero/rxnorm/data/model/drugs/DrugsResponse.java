package com.zero.rxnorm.data.model.drugs;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class DrugsResponse {
    @SerializedName("drugGroup") DrugGroup drugGroup;
}
