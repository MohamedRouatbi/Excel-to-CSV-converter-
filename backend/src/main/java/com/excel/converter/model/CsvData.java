package com.excel.converter.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "csv_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsvData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "file_name")
    private String fileName;
    
    @Column(name = "row_number")
    private Integer rowNumber;
    
    @Column(name = "column_name")
    private String columnName;
    
    @Column(name = "cell_value", columnDefinition = "TEXT")
    private String cellValue;
    
    @Column(name = "upload_timestamp")
    private LocalDateTime uploadTimestamp;
    
    @PrePersist
    protected void onCreate() {
        uploadTimestamp = LocalDateTime.now();
    }
}
