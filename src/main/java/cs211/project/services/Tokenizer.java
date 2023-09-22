package cs211.project.services;

import java.util.function.Function;

@FunctionalInterface
public interface Tokenizer<T> extends Function<T, T[]> { }
