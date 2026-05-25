package com.training.theinternet.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class ExcelReader {
    private static final Logger logger = LogManager.getLogger(ExcelReader.class);

    private ExcelReader() { }

    public static Object[][] getSheetData(String excelPath, String sheetName) {
        String fullPath = System.getProperty("user.dir") + File.separator + excelPath;
        DataFormatter dataFormatter = new DataFormatter();
        List<Object[]> records = new ArrayList<>();

        logger.info("Reading test data from excel file: {}", fullPath);

        try (InputStream inputStream = new FileInputStream(fullPath);
             Workbook workbook = new XSSFWorkbook(inputStream)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found in excel file: " + sheetName);
            }
            int lastRowNumber = sheet.getLastRowNum();
            for (int rowIndex = 1; rowIndex <= lastRowNumber; rowIndex++) { // skip header row
                Row row = sheet.getRow(rowIndex);
                if (row == null || isRowCompletelyEmpty(row)) {
                    continue;
                }
                String username = dataFormatter.formatCellValue(row.getCell(0));
                String password = dataFormatter.formatCellValue(row.getCell(1));
                String expectedResult = dataFormatter.formatCellValue(row.getCell(2));
                String expectedMessage = dataFormatter.formatCellValue(row.getCell(3));
                records.add(new Object[] { username, password, expectedResult, expectedMessage });
            }
        } catch (Exception e) {
            throw new RuntimeException("Unable to read test data from excel file: " + fullPath, e);
        }

        logger.info("Total data rows loaded from excel: {}", records.size());
        return records.toArray(new Object[0][0]);
    }

    private static boolean isRowCompletelyEmpty(Row row) {
        DataFormatter dataFormatter = new DataFormatter();
        for (Cell cell : row) {
            if (cell != null && !dataFormatter.formatCellValue(cell).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}