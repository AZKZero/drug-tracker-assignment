package com.zero.rxnorm.di;

import static com.zero.rxnorm.data.Constants.BASE_URL;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.room.Room;

import com.zero.rxnorm.db.AppDatabase;
import com.zero.rxnorm.db.DrugDao;
import com.zero.rxnorm.repository.drugs.DrugsApiService;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {

    @Provides
    @Singleton
    public static Retrofit provideRetrofit() {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Provides
    @Singleton
    public static DrugsApiService provideApiService(Retrofit retrofit) {
        return retrofit.create(DrugsApiService.class);
    }

    @Provides
    @Singleton
    public static AppDatabase provideDatabase(@ApplicationContext Context context) {
        return Room.databaseBuilder(context, AppDatabase.class, "drugs.db")
                .fallbackToDestructiveMigration()
                .build();
    }

    @Provides
    @Singleton
    public static DrugDao provideDrugDao(AppDatabase db) {
        return db.drugDao();
    }

    @Provides
    @Singleton
    public ExecutorService provideBackgroundExecutor() {
        return Executors.newFixedThreadPool(2); // shared pool for IO tasks
    }

    @Provides
    @Singleton
    public Executor provideMainExecutor() {
        return command -> new Handler(Looper.getMainLooper()).post(command);
    }
}
