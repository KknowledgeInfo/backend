package org.smartweb.controller;

import org.smartweb.dto.SampleDto;
import org.smartweb.service.SampleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sample")
public class SampleController {

    private final SampleService sampleService;

    public SampleController(SampleService sampleService) {
        this.sampleService = sampleService;
    }

    @GetMapping
    public ResponseEntity<List<SampleDto>> list() {
        return ResponseEntity.ok(sampleService.findAll());
    }

    @PostMapping
    public ResponseEntity<SampleDto> create(@RequestBody SampleDto dto) {
        return ResponseEntity.ok(sampleService.create(dto));
    }
}

