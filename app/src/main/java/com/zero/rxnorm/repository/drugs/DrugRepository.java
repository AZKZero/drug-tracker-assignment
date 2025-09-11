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

    private final Source remoteSource;
    private final Executor executor = Executors.newSingleThreadExecutor();
    private final LocalDrugSource localDrugSource;
    private final Executor mainThreadExecutor;
    private final ExecutorService backgroundExecutor;

    @Inject
    public DrugRepository(Source localSource, Source remoteSource) {
        this.localSource = localSource;
        this.remoteSource = remoteSource;
    }

    public void getDrugs(String tty, Callback<List<Drug>> callback) {
        executor.execute(() -> {
            List<Drug> drugs = remoteSource.getDrugsList(tty);
            if (!drugs.isEmpty()) {
                drugs.forEach(localSource::addNewDrug);
            } else {
                drugs = localSource.getDrugsList(tty);
            }
            callback.onResult(drugs);
        });
    }

    public void getMyMedications(IOToMainFuture.Success<List<Drug>> success, IOToMainFuture.Error error) {
        IOToMainFuture.runAsync(localDrugSource::getMyMedications, mainThreadExecutor, backgroundExecutor, success, error);
    }
}
