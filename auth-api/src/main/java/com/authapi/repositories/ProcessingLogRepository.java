package com.authapi.repositories;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.authapi.entities.ProcessingLog;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {}
