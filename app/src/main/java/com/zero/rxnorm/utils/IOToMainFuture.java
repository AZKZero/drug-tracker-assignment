package com.zero.rxnorm.utils;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;

public class IOToMainFuture {

    public static <T> void runAsync(Supplier<T> supplier, Executor main, ExecutorService background, Success<T> success, Error error) {
        CompletableFuture
                .supplyAsync(supplier, background)
                .whenCompleteAsync((result, thrown) -> {
                    if (thrown != null) {
                        Throwable cause = thrown instanceof CompletionException ? thrown.getCause() : thrown;
                        error.onError(cause);
                    } else {
                        success.onResult(result);
                    }
                }, main);
    }

    public interface Success<T> {
        void onResult(T result);
    }

    public interface Error {
        void onError(Throwable error);
    }
}
