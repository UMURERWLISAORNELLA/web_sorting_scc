package com.example.sorter.dto;

import com.example.sorter.model.Algorithm;
import java.util.List;

public class SortResponse {
    private Algorithm algorithm;
    private boolean ascending;
    private List<Integer> input;
    private List<Integer> output;
    private long elapsedNanos;

    public SortResponse(Algorithm algorithm, boolean ascending, List<Integer> input, List<Integer> output, long elapsedNanos) {
        this.algorithm = algorithm;
        this.ascending = ascending;
        this.input = input;
        this.output = output;
        this.elapsedNanos = elapsedNanos;
    }

    public Algorithm getAlgorithm() { return algorithm; }
    public boolean isAscending() { return ascending; }
    public List<Integer> getInput() { return input; }
    public List<Integer> getOutput() { return output; }
    public long getElapsedNanos() { return elapsedNanos; }
}
