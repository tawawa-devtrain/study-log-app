package com.devtrain.app.record;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class StudyRecord {
    // DB の各要素に対応するフィールドを定義
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate studiedOn;

    @Column(nullable = false, length = 50)
    private String subject;

    @Column(nullable = false)
    private int minutes;

    // JPA の仕様上、引数なしのコンストラクタが必要
    protected StudyRecord() {
    }

    public StudyRecord(LocalDate studiedOn, String subject, int minutes) {
        this.studiedOn = studiedOn;
        this.subject = subject;
        this.minutes = minutes;
    }

    // 値を返すための getter メソッドを定義
    public Long getId() { return this.id; }
    public LocalDate getStudiedOn() { return this.studiedOn; }
    public String getSubject() { return this.subject; }
    public int getMinutes() { return this.minutes; }
}
