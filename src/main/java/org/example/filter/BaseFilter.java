package org.example.filter;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class BaseFilter<T> implements Filter<T> {
    protected Predicate<T> predicate;

    public BaseFilter(Predicate<T> predicate) {
        this.predicate = predicate;
    }

    @Override
    public List<T> filter(List<T> items) {
        return items.stream().filter(predicate).collect(Collectors.toList());
    }

    @Override
    public Filter<T> and(Filter<T> other) {
        return new CompositeFilter<>(this.predicate.and(((BaseFilter<T>) other).predicate));
    }

    @Override
    public Filter<T> or(Filter<T> other) {
        return new CompositeFilter<>(this.predicate.or(((BaseFilter<T>) other).predicate));
    }

    @Override
    public Filter<T> not() {
        return new CompositeFilter<>(this.predicate.negate());
    }

    private static class CompositeFilter<T> extends BaseFilter<T> {
        public CompositeFilter(Predicate<T> predicate) {
            super(predicate);
        }
    }
} 