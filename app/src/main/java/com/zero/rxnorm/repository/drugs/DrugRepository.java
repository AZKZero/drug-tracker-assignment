package com.zero.rxnorm.repository.drugs;

import com.zero.rxnorm.data.model.drugs.Drug;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class DrugRepository {

    private final Source localSource;
    private final Source remoteSource;
    private final Executor executor = Executors.newSingleThreadExecutor();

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

    public interface Callback<T> {
        void onResult(T drugs);
    }
}
