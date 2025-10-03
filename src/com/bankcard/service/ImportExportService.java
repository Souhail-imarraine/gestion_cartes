package com.bankcard.service;

import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * Import/Export service interface for handling Excel files
 */
public interface ImportExportService {
    
    /**
     * Import operations from Excel file
     * @param filePath Path to Excel file
     * @return Number of imported operations
     */
    int importOperationsFromExcel(String filePath);
    
    /**
     * Import cards from Excel file
     * @param filePath Path to Excel file
     * @return Number of imported cards
     */
    int importCardsFromExcel(String filePath);
    
    /**
     * Export operations to Excel file
     * @param filePath Output file path
     * @param operations List of operations to export
     * @return true if export successful
     */
    boolean exportOperationsToExcel(String filePath, List<Map<String, Object>> operations);
    
    /**
     * Export cards to Excel file
     * @param filePath Output file path
     * @param cards List of cards to export
     * @return true if export successful
     */
    boolean exportCardsToExcel(String filePath, List<Map<String, Object>> cards);
    
    /**
     * Export fraud report to Excel
     * @param filePath Output file path
     * @return true if export successful
     */
    boolean exportFraudReportToExcel(String filePath);
    
    /**
     * Validate Excel file format
     * @param file Excel file to validate
     * @param expectedColumns Expected column names
     * @return true if format is valid
     */
    boolean validateExcelFormat(File file, List<String> expectedColumns);
}