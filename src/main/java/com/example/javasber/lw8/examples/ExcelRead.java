package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;

// 1.5.3 Чтение xlsx-файла.
public class ExcelRead {
    public static void main(String[] args) throws Exception {
        File f = WorkDir.file("goods.xlsx");
        if (!f.exists()) {
            ExcelCreate.main(new String[0]);
            System.out.println("---");
        }
        try (FileInputStream in = new FileInputStream(f); Workbook wb = new XSSFWorkbook(in)) {
            Sheet sheet = wb.getSheet("Товары");
            for (Row row : sheet) {
                StringBuilder sb = new StringBuilder();
                for (Cell c : row) {
                    if (sb.length() > 0) sb.append(" | ");
                    sb.append(switch (c.getCellType()) {
                        case STRING -> c.getStringCellValue();
                        case NUMERIC -> Double.toString(c.getNumericCellValue());
                        case BOOLEAN -> Boolean.toString(c.getBooleanCellValue());
                        default -> "";
                    });
                }
                System.out.println(sb);
            }
        }
    }
}
