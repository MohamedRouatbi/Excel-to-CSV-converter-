package com.excel.converter.service;

import com.excel.converter.model.CsvData;
import com.excel.converter.model.UploadHistory;
import com.excel.converter.repository.CsvDataRepository;
import com.excel.converter.repository.UploadHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExcelProcessingService {
    
    private final CsvDataRepository csvDataRepository;
    private final UploadHistoryRepository uploadHistoryRepository;
    
    @Transactional
    public Map<String, Object> processAndSaveExcel(MultipartFile file) throws Exception {
        String fileName = file.getOriginalFilename();
        List<CsvData> csvDataList = new ArrayList<>();
        
        // Determine workbook type
        Workbook workbook;
        try (InputStream is = file.getInputStream()) {
            if (fileName.endsWith(".xlsx")) {
                workbook = new XSSFWorkbook(is);
            } else if (fileName.endsWith(".xls")) {
                workbook = new HSSFWorkbook(is);
            } else {
                throw new IllegalArgumentException("Unsupported file format");
            }
        }
        
        // Process first sheet
        Sheet sheet = workbook.getSheetAt(0);
        Row headerRow = sheet.getRow(0);
        
        if (headerRow == null) {
            workbook.close();
            throw new IllegalArgumentException("Excel file is empty");
        }
        
        // Get column headers
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            headers.add(getCellValueAsString(cell));
        }
        
        int totalRows = 0;
        int totalColumns = headers.size();
        
        // Process data rows
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            
            totalRows++;
            for (int j = 0; j < headers.size(); j++) {
                Cell cell = row.getCell(j);
                String cellValue = cell != null ? getCellValueAsString(cell) : "";
                
                CsvData csvData = new CsvData();
                csvData.setFileName(fileName);
                csvData.setRowNumber(i);
                csvData.setColumnName(headers.get(j));
                csvData.setCellValue(cellValue);
                
                csvDataList.add(csvData);
            }
        }
        
        workbook.close();
        
        // Save to database
        csvDataRepository.saveAll(csvDataList);
        
        // Save upload history
        UploadHistory history = new UploadHistory();
        history.setFileName(fileName);
        history.setTotalRows(totalRows);
        history.setTotalColumns(totalColumns);
        history.setRecordsSaved(csvDataList.size());
        history.setStatus("SUCCESS");
        uploadHistoryRepository.save(history);
        
        // Prepare response
        Map<String, Object> response = new HashMap<>();
        response.put("recordsSaved", csvDataList.size());
        response.put("summary", Map.of(
            "fileName", fileName,
            "totalRows", totalRows,
            "totalColumns", totalColumns,
            "headers", headers
        ));
        
        return response;
    }
    
    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }
    
    public List<CsvData> getAllRecords() {
        return csvDataRepository.findAll();
    }
    
    public List<UploadHistory> getUploadHistory() {
        return uploadHistoryRepository.findTop10ByOrderByUploadTimestampDesc();
    }
}
