package org.example.filter;

import java.util.List;

public interface Filter<T> {
    List<T> filter(List<T> items);
    Filter<T> and(Filter<T> other);
    Filter<T> or(Filter<T> other);
    Filter<T> not();
} 