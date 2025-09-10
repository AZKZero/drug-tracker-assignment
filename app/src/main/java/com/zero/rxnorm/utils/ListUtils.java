package com.zero.rxnorm.utils;

import java.util.List;

public class ListUtils {
    public static <T> List<T> orEmpty(List<T> target) {
        return target != null ? target : List.of();
    }
}
