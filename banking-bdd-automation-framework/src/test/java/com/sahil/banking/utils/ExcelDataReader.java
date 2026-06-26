package com.sahil.banking.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExcelDataReader {

    private ExcelDataReader() {
    }

    public static List<Map<String, String>> readUsers(String resourcePath, String sheetName) {
        List<Map<String, String>> users = new ArrayList<>();
        try (InputStream input = ExcelDataReader.class.getClassLoader().getResourceAsStream(resourcePath);
             Workbook workbook = new XSSFWorkbook(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            Row header = sheet.getRow(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                Map<String, String> user = new HashMap<>();
                for (int c = 0; c < header.getLastCellNum(); c++) {
                    user.put(getCell(header, c), getCell(row, c));
                }
                users.add(user);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read Excel: " + resourcePath, e);
        }
        return users;
    }

    private static String getCell(Row row, int index) {
        Cell cell = row.getCell(index, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }
}
