package com.devtrain.app.record;

import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/records")
public class StudyRecordController {

    private final StudyRecordRepository repository;

    public StudyRecordController(StudyRecordRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<StudyRecordResponse> create(@Valid @RequestBody CreateStudyRecordRequest request) {
        StudyRecord savedRecord = repository.save(request.toEntity());
        return ResponseEntity.created(URI.create("/api/records/" + savedRecord.getId()))
            .body(StudyRecordResponse.from(savedRecord));
    }
}