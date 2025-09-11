package com.zero.rxnorm.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.zero.rxnorm.data.model.drugs.Drug;

import java.util.List;

@Dao
public interface DrugDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDrugs(List<Drug> drugs);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertDrug(Drug drug);

    @Query("SELECT * FROM Drug")
    List<Drug> getMyMedications();

    @Query("SELECT * FROM Drug WHERE id = :id")
    Drug getDrugById(int id);

    @Query("DELETE FROM Drug")
    void clearAll();
}
