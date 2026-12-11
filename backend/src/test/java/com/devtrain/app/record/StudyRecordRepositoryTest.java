package com.devtrain.app.record;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

@DataJpaTest
public class StudyRecordRepositoryTest {
    @Autowired
    private StudyRecordRepository studyRecordRepository;
    @Autowired
    private TestEntityManager entityManager;

    @Test
    void testSaveAndFind() {
        // entity の作成と保存
        StudyRecord savedRecord = studyRecordRepository.save(new StudyRecord(LocalDate.of(2026, 12, 9), "数学", 45));
        entityManager.flush();   // INSERT を DB に確実に送る
        entityManager.clear();   // キャッシュを空にする → 次の findById は DB から読む

        // id が生成されているか
        StudyRecord foundRecord = studyRecordRepository.findById(savedRecord.getId()).orElse(null);
        assertThat(foundRecord).isNotNull();
        assertThat(foundRecord.getId()).isNotNull();
        assertThat(foundRecord).isNotSameAs(savedRecord);

        // 保存したentitiy が正しく保存され取得できるかの確認
        assertThat(foundRecord.getStudiedOn()).isEqualTo(LocalDate.of(2026, 12, 9));
        assertThat(foundRecord.getSubject()).isEqualTo("数学");
        assertThat(foundRecord.getMinutes()).isEqualTo(45);
    }
}