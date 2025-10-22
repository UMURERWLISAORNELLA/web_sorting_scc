package com.example.sorter.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class SortOnlyRequest {
    @NotEmpty
    private List<Integer> data;
    private boolean ascending = true;

    public List<Integer> getData() { return data; }
    public void setData(List<Integer> data) { this.data = data; }
    public boolean isAscending() { return ascending; }
    public void setAscending(boolean ascending) { this.ascending = ascending; }
}
