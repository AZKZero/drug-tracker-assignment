package com.zero.rxnorm.data.model.drugs;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import lombok.Data;

@Data
public class DrugGroup {
    @SerializedName("conceptGroup") private List<ConceptGroup> conceptGroup;
    @SerializedName("name") private String name;
}

