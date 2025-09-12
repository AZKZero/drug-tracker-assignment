package com.zero.rxnorm.data.model.drugs;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Drug implements Parcelable {
    @PrimaryKey(autoGenerate = true) private int id;
    @SerializedName("language") private String language;
    @SerializedName("name") private String name;
    @SerializedName("psn") private String psn;
    @SerializedName("rxcui") private String rxcui;
    @SerializedName("suppress") private String suppress;
    @SerializedName("synonym") private String synonym;
    @SerializedName("tty") private String tty;
    @SerializedName("umlscui") private String umlscui;
    @SerializedName("iscraeted") private Boolean isCreated = Boolean.FALSE;


    protected Drug(Parcel in) {
        id = in.readInt();
        language = in.readString();
        name = in.readString();
        psn = in.readString();
        rxcui = in.readString();
        suppress = in.readString();
        synonym = in.readString();
        tty = in.readString();
        umlscui = in.readString();
        isCreated = in.readBoolean();
    }

    public static final Parcelable.Creator<Drug> CREATOR = new Parcelable.Creator<>() {
        @Override
        public Drug createFromParcel(Parcel in) {
            return new Drug(in);
        }

        @Override
        public Drug[] newArray(int size) {
            return new Drug[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int flags) {
        parcel.writeInt(id);
        parcel.writeString(language);
        parcel.writeString(name);
        parcel.writeString(psn);
        parcel.writeString(rxcui);
        parcel.writeString(suppress);
        parcel.writeString(synonym);
        parcel.writeString(tty);
        parcel.writeString(umlscui);
        parcel.writeBoolean(isCreated);
    }
}
