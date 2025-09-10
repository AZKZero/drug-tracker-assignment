package com.zero.rxnorm.data.model.drugs;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Drug {
    @PrimaryKey(autoGenerate = true) private int id;
    @SerializedName("language") private String language;
    @SerializedName("name") private String name;
    @SerializedName("psn") private String psn;
    @SerializedName("rxcui") private String rxcui;
    @SerializedName("suppress") private String suppress;
    @SerializedName("synonym") private String synonym;
    @SerializedName("tty") private String tty;
    @SerializedName("umlscui") private String umlscui;
}
