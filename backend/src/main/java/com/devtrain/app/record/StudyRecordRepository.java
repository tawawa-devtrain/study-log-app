package com.devtrain.app.record;

import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository を継承することで、entity に対する基本操作が自動的に継承されるため、自作のメソッドが不要になる
public interface StudyRecordRepository extends JpaRepository<StudyRecord, Long> {
}