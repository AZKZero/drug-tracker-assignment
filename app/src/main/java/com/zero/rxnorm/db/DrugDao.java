package com.zero.rxnorm.db;

import androidx.lifecycle.LiveData;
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

    @Query("SELECT COUNT(*) FROM Drug")
    int countDrug();

    @Query("SELECT COUNT(*) FROM Drug WHERE isCreated = 1")
    int countCreatedDrug();

    @Query("SELECT * FROM Drug")
    List<Drug> getMyMedications();

    @Query("SELECT * FROM Drug")
    LiveData<List<Drug>> getMyMedicationsAsLiveData();

    @Query("SELECT * FROM Drug WHERE id = :id")
    Drug getDrugById(int id);

    @Query("DELETE FROM Drug")
    void clearAll();

    @Query("DELETE FROM Drug WHERE id=:id")
    void deleteDrug(int id);
}
