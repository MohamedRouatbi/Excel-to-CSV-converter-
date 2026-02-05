package com.excel.converter.repository;

import com.excel.converter.model.UploadHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UploadHistoryRepository extends JpaRepository<UploadHistory, Long> {
    List<UploadHistory> findByOrderByUploadTimestampDesc();
    List<UploadHistory> findTop10ByOrderByUploadTimestampDesc();
}
