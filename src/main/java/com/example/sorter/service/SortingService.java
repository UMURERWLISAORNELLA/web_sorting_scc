package com.example.sorter.service;

import com.example.sorter.model.Algorithm;
import java.util.List;

public interface SortingService {
    List<Integer> sort(List<Integer> data, Algorithm algorithm, boolean ascending);
}
