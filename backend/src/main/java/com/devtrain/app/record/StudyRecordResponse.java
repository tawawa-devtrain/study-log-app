package com.devtrain.app.record;

import java.time.LocalDate;

public record StudyRecordResponse(Long id, LocalDate studiedOn, String subject, int minutes) {
    // entity の内容を
    static StudyRecordResponse from(StudyRecord r) {
            return new StudyRecordResponse(r.getId(), r.getStudiedOn(), r.getSubject(), r.getMinutes());
    }
}