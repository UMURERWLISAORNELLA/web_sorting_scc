package com.example.sorter.dto;

import com.example.sorter.model.Algorithm;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class SortRequest {
    @NotNull
    private Algorithm algorithm;

    @NotEmpty
    private List<Integer> data;

    private boolean ascending = true;

    public Algorithm getAlgorithm() { return algorithm; }
    public void setAlgorithm(Algorithm algorithm) { this.algorithm = algorithm; }
    public List<Integer> getData() { return data; }
    public void setData(List<Integer> data) { this.data = data; }
    public boolean isAscending() { return ascending; }
    public void setAscending(boolean ascending) { this.ascending = ascending; }
}
