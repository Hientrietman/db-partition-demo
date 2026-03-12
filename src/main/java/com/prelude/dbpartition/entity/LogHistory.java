package com.prelude.dbpartition.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "log_history")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LogHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    private Instant createdDate;

    public LogHistory(String content, Instant createdDate){
        this.content = content;
        this.createdDate = createdDate;
    }
}