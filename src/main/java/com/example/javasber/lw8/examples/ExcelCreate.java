package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;

// 1.5.2 Создание xlsx-файла «Товары» с двумя строками.
public class ExcelCreate {
    public static void main(String[] args) throws Exception {
        File f = WorkDir.file("goods.xlsx");
        try (Workbook wb = new XSSFWorkbook(); FileOutputStream out = new FileOutputStream(f)) {
            Sheet sheet = wb.createSheet("Товары");
            String[] header = {"Название", "Характеристики", "Стоимость"};
            Row hr = sheet.createRow(0);
            for (int i = 0; i < header.length; i++) hr.createCell(i).setCellValue(header[i]);

            Object[][] data = {
                    {"Книга", "Чистый код — Р. Мартин", 1490.0},
                    {"Компьютер", "i7, 16GB, SSD", 89990.0},
            };
            for (int r = 0; r < data.length; r++) {
                Row row = sheet.createRow(r + 1);
                row.createCell(0).setCellValue((String) data[r][0]);
                row.createCell(1).setCellValue((String) data[r][1]);
                row.createCell(2).setCellValue((Double) data[r][2]);
            }
            wb.write(out);
        }
        System.out.println("Файл создан: " + f + " (" + f.length() + " байт)");
    }
}
