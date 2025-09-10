package com.zero.rxnorm.data.model.drugs;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import lombok.Data;

@Data
public class ConceptGroup {
    @SerializedName("conceptProperties") List<Drug> drugs;
    @SerializedName("tty") String tty;
}
