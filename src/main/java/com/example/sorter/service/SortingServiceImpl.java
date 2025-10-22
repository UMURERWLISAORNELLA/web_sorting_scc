package com.example.sorter.service;

import com.example.sorter.model.Algorithm;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class SortingServiceImpl implements SortingService {

    @Override
    public List<Integer> sort(List<Integer> data, Algorithm algorithm, boolean ascending) {
        List<Integer> copy = new ArrayList<>(data);
        switch (algorithm) {
            case BUBBLE -> bubbleSort(copy, ascending);
            case SELECTION -> selectionSort(copy, ascending);
            case QUICK -> quickSort(copy, 0, copy.size() - 1, ascending);
            default -> throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
        }
        return copy;
    }

    private void bubbleSort(List<Integer> arr, boolean ascending) {
        int n = arr.size();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (compare(arr.get(j), arr.get(j+1), ascending) > 0) {
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j+1));
                    arr.set(j+1, temp);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    private void selectionSort(List<Integer> arr, boolean ascending) {
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            int targetIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (compare(arr.get(j), arr.get(targetIdx), ascending) < 0) {
                    targetIdx = j;
                }
            }
            int temp = arr.get(targetIdx);
            arr.set(targetIdx, arr.get(i));
            arr.set(i, temp);
        }
    }

    private void quickSort(List<Integer> arr, int low, int high, boolean ascending) {
        if (low < high) {
            int p = partition(arr, low, high, ascending);
            quickSort(arr, low, p - 1, ascending);
            quickSort(arr, p + 1, high, ascending);
        }
    }

    private int partition(List<Integer> arr, int low, int high, boolean ascending) {
        int pivot = arr.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(arr.get(j), pivot, ascending) <= 0) {
                i++;
                int tmp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, tmp);
            }
        }
        int tmp = arr.get(i+1);
        arr.set(i+1, arr.get(high));
        arr.set(high, tmp);
        return i + 1;
    }

    private int compare(int a, int b, boolean ascending) {
        return ascending ? Integer.compare(a, b) : Integer.compare(b, a);
    }

    public List<Integer> sampleData(int size) {
        Random r = new Random(42);
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) list.add(r.nextInt(100));
        return list;
    }
}
