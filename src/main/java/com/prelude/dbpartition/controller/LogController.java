package com.prelude.dbpartition.controller;

import com.prelude.dbpartition.dto.LogCreateReqDTO;
import com.prelude.dbpartition.entity.LogHistory;
import com.prelude.dbpartition.service.LogHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/logs")
@RequiredArgsConstructor
public class LogController {

    private final LogHistoryService logHistoryService;

    @PostMapping
    public ResponseEntity<LogHistory> createLog(@RequestBody LogCreateReqDTO dto){
        return ResponseEntity.ok(logHistoryService.createLog(dto));
    }
}
