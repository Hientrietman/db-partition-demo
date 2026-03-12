package com.prelude.dbpartition.service;

import com.prelude.dbpartition.dto.LogCreateReqDTO;
import com.prelude.dbpartition.entity.LogHistory;
import com.prelude.dbpartition.repository.LogHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LogHistoryService {
    private final LogHistoryRepository logHistoryRepository;

    public LogHistory createLog (LogCreateReqDTO dto){
        LogHistory toSave = new LogHistory(dto.getContent(), dto.getCreatedDate());
        return logHistoryRepository.save(toSave);
    }

    public List<LogHistory> findLogHistoryByCreatedDate(Instant instant){
        return logHistoryRepository.findLogHistoryByCreatedDate(instant);
    }
}
