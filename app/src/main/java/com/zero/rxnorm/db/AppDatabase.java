package com.zero.rxnorm.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.zero.rxnorm.data.model.drugs.Drug;

@Database(entities = {Drug.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract DrugDao drugDao();
}
