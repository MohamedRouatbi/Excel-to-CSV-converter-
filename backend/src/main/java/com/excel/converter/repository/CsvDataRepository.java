package com.excel.converter.repository;

import com.excel.converter.model.CsvData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CsvDataRepository extends JpaRepository<CsvData, Long> {
    List<CsvData> findByFileName(String fileName);
    List<CsvData> findByFileNameOrderByRowNumberAsc(String fileName);
    void deleteByFileName(String fileName);
}
