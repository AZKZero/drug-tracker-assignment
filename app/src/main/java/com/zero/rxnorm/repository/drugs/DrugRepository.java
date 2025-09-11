package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;
import com.zero.rxnorm.repository.Repository;
import com.zero.rxnorm.utils.IOToMainFuture;

import java.util.List;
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

    public void getDrugs(String tty, IOToMainFuture.Success<List<Drug>> success, IOToMainFuture.Error error) {
        IOToMainFuture.runAsync(() -> remoteDrugSource.getDrugsList(tty), mainThreadExecutor, backgroundExecutor, success, error);
    }

    public void getMyMedications(IOToMainFuture.Success<List<Drug>> success, IOToMainFuture.Error error) {
        IOToMainFuture.runAsync(localDrugSource::getMyMedications, mainThreadExecutor, backgroundExecutor, success, error);
    }
}
