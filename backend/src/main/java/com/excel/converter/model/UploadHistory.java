package com.excel.converter.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "upload_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "file_name")
    private String fileName;
    
    @Column(name = "total_rows")
    private Integer totalRows;
    
    @Column(name = "total_columns")
    private Integer totalColumns;
    
    @Column(name = "records_saved")
    private Integer recordsSaved;
    
    @Column(name = "upload_timestamp")
    private LocalDateTime uploadTimestamp;
    
    @Column(name = "status")
    private String status;
    
    @PrePersist
    protected void onCreate() {
        uploadTimestamp = LocalDateTime.now();
    }
}
