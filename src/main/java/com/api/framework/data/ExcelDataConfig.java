package com.api.framework.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Excel data configuration utility
 */
public class ExcelDataConfig {
    XSSFWorkbook wb;
    XSSFSheet sheet1;
    FileOutputStream fout;
    File src;
    String excelpath = "./src/main/resources/APIList.xlsx";

    public ExcelDataConfig() {
        try {
            src = new File(excelpath);
            FileInputStream fis = new FileInputStream(src);
            wb = new XSSFWorkbook(fis);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ExcelDataConfig(String excelPath) {
        this.excelpath = excelPath;
        try {
            src = new File(excelpath);
            FileInputStream fis = new FileInputStream(src);
            wb = new XSSFWorkbook(fis);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // ==============Read Data from Excel==========================
    public String getData(String sheetName, int row, int column) {
        sheet1 = wb.getSheet(sheetName);
        String data = sheet1.getRow(row).getCell(column).getStringCellValue();
        return data;

    }

    // =================Write Data to Excel==========================
    public String putData(String sheetName, int row, int column, String value) throws IOException {
        fout = new FileOutputStream(src);
        fout.close();
        sheet1 = wb.getSheet(sheetName);
        sheet1.getRow(row).createCell(column).setCellValue(value);
        try {
            wb.write(fout);
            wb.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;

    }

}

