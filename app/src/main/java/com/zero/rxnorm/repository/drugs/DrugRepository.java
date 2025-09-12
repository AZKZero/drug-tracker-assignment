package com.zero.rxnorm.repository.drugs;

import androidx.lifecycle.LiveData;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.repository.Repository;
import com.zero.rxnorm.utils.IOToMainFuture;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class DrugRepository implements Repository {

    private final LocalDrugSource localDrugSource;
    private final RemoteDrugSource remoteDrugSource;
    private final Executor mainThreadExecutor;
    private final ExecutorService backgroundExecutor;

    @Inject
    public DrugRepository(LocalDrugSource localDrugSource, RemoteDrugSource remoteDrugSource, Executor mainThreadExecutor, ExecutorService backgroundExecutor) {
        this.localDrugSource = localDrugSource;
        this.remoteDrugSource = remoteDrugSource;
        this.mainThreadExecutor = mainThreadExecutor;
        this.backgroundExecutor = backgroundExecutor;
    }

    public void getDrugs(String tty, String name, IOToMainFuture.Success<List<Drug>> success, IOToMainFuture.Error error) {
        IOToMainFuture.supplyAsync(() -> remoteDrugSource.getDrugsList(tty, name), mainThreadExecutor, backgroundExecutor, success, error);
    }

    public void getMyMedications(IOToMainFuture.Success<List<Drug>> success, IOToMainFuture.Error error) {
        IOToMainFuture.supplyAsync(localDrugSource::getMyMedications, mainThreadExecutor, backgroundExecutor, success, error);
    }

    public LiveData<List<Drug>> getMyMedicationsAsLiveData() {
        return localDrugSource.getMyMedicationsAsLiveData();
    }

    public void deleteDrug(Drug drug) {
        CompletableFuture.runAsync(() -> localDrugSource.deleteDrug(drug)).whenComplete((unused, throwable) -> {});
    }

    public void saveDrug(Drug drug, IOToMainFuture.Error error) {
        IOToMainFuture.runAsync(() -> localDrugSource.addNewDrug(drug), mainThreadExecutor, backgroundExecutor, error);
    }

    public void createDrug(Drug drug, IOToMainFuture.Success<Void> success, IOToMainFuture.Error error) {
        IOToMainFuture.runAsync(() -> localDrugSource.createNewDrug(drug), mainThreadExecutor, backgroundExecutor, success, error);
    }

    public void clearDrugs() {
        CompletableFuture.runAsync(localDrugSource::clearAll);
    }
}
