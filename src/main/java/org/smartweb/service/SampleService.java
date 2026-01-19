package org.smartweb.service;

import org.smartweb.dto.SampleDto;
import org.smartweb.entity.SampleEntity;
import org.smartweb.repository.SampleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SampleService {

    private final SampleRepository repository;

    public SampleService(SampleRepository repository) {
        this.repository = repository;
    }

    public List<SampleDto> findAll() {
        return repository.findAll().stream()
                .map(e -> new SampleDto(e.getId(), e.getName()))
                .collect(Collectors.toList());
    }

    public SampleDto create(SampleDto dto) {
        SampleEntity entity = new SampleEntity(dto.getName());
        SampleEntity saved = repository.save(entity);
        return new SampleDto(saved.getId(), saved.getName());
    }
}

