package com.example.sorter.controller;

import com.example.sorter.dto.SortRequest;
import com.example.sorter.dto.SortResponse;
import com.example.sorter.model.Algorithm;
import com.example.sorter.service.SortingServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping(path = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
public class SortController {

    private final SortingServiceImpl sortingService;

    public SortController(SortingServiceImpl sortingService) {
        this.sortingService = sortingService;
    }

    @GetMapping("/algorithms")
    public List<Algorithm> algorithms() {
        return Arrays.asList(Algorithm.values());
    }

    @GetMapping("/sample")
    public List<Integer> sample(@RequestParam(defaultValue = "12") int size) {
        return sortingService.sampleData(size);
    }

    @PostMapping("/sort")
    public SortResponse sort(@RequestBody @Valid SortRequest request) {
        long t0 = System.nanoTime();
        List<Integer> out = sortingService.sort(request.getData(), request.getAlgorithm(), request.isAscending());
        long elapsed = System.nanoTime() - t0;
        return new SortResponse(request.getAlgorithm(), request.isAscending(), request.getData(), out, elapsed);
    }

    @PostMapping("/sort/bubble")
    public SortResponse sortBubble(@RequestBody @Valid com.example.sorter.dto.SortOnlyRequest request) {
        long t0 = System.nanoTime();
        var out = sortingService.sort(request.getData(), Algorithm.BUBBLE, request.isAscending());
        long elapsed = System.nanoTime() - t0;
        return new SortResponse(Algorithm.BUBBLE, request.isAscending(), request.getData(), out, elapsed);
    }

    @PostMapping("/sort/selection")
    public SortResponse sortSelection(@RequestBody @Valid com.example.sorter.dto.SortOnlyRequest request) {
        long t0 = System.nanoTime();
        var out = sortingService.sort(request.getData(), Algorithm.SELECTION, request.isAscending());
        long elapsed = System.nanoTime() - t0;
        return new SortResponse(Algorithm.SELECTION, request.isAscending(), request.getData(), out, elapsed);
    }

    @PostMapping("/sort/quick")
    public SortResponse sortQuick(@RequestBody @Valid com.example.sorter.dto.SortOnlyRequest request) {
        long t0 = System.nanoTime();
        var out = sortingService.sort(request.getData(), Algorithm.QUICK, request.isAscending());
        long elapsed = System.nanoTime() - t0;
        return new SortResponse(Algorithm.QUICK, request.isAscending(), request.getData(), out, elapsed);
    }
}
