package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.ExcelCreate;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;

// Excel 2.4. Обработка ошибок: отсутствие файла или листа, повторный запуск после создания.
// stdin (опц.): имя листа для чтения; по умолчанию — «Товары». «Бракованный» лист
// «NoSuchSheet» демонстрирует понятную ошибку.
public class ExcelSafeRead {
    public static void main(String[] args) {
        File f = WorkDir.file("goods.xlsx");
        String sheetName;
        try {
            BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
            String n = stdin.ready() ? stdin.readLine() : null;
            sheetName = (n == null || n.isBlank()) ? "Товары" : n.trim();
        } catch (IOException e) { sheetName = "Товары"; }

        try {
            if (!f.exists()) {
                System.out.println("Файл отсутствует, создаю демонстрационный…");
                try { ExcelCreate.main(new String[0]); } catch (Exception e) {
                    System.out.println("Не удалось создать файл: " + e.getMessage());
                    return;
                }
            }
            try (FileInputStream in = new FileInputStream(f); Workbook wb = new XSSFWorkbook(in)) {
                Sheet sheet = wb.getSheet(sheetName);
                if (sheet == null) {
                    System.out.println("Ошибка: лист \"" + sheetName + "\" не найден. Доступные листы:");
                    for (int i = 0; i < wb.getNumberOfSheets(); i++) System.out.println("  - " + wb.getSheetName(i));
                    return;
                }
                System.out.println("Лист: " + sheetName);
                for (Row row : sheet) {
                    StringBuilder sb = new StringBuilder();
                    for (Cell c : row) {
                        if (sb.length() > 0) sb.append(" | ");
                        sb.append(switch (c.getCellType()) {
                            case STRING -> c.getStringCellValue();
                            case NUMERIC -> Double.toString(c.getNumericCellValue());
                            default -> "";
                        });
                    }
                    System.out.println(sb);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            System.out.println("Рекомендация: проверьте, что файл xlsx, не повреждён и доступен для чтения.");
        } catch (Exception e) {
            System.out.println("Неожиданная ошибка: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
