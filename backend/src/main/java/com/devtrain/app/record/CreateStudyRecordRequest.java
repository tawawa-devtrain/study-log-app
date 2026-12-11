package com.devtrain.app.record;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record CreateStudyRecordRequest(
                @NotNull LocalDate studiedOn,
                @NotBlank @Size(max = 50) String subject,
                @NotNull @Min(1) @Max(600) Integer minutes) {

    StudyRecord toEntity() {
        return new StudyRecord(studiedOn, subject, minutes);
    }
}