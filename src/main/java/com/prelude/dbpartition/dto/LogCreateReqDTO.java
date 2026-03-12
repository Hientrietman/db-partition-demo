package com.prelude.dbpartition.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogCreateReqDTO {
    private String content;
    private Instant createdDate;
}
