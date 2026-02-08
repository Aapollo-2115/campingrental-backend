package com.example.campingrental.service;

import com.example.campingrental.entity.Klient;
import com.example.campingrental.repo.KlientRepo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.stereotype.Component;

@Component
public class ReportHelper {

    private static final Logger logger = LogManager.getLogger(ReportHelper.class);
    private final KlientRepo klientRepo;

    public ReportHelper(KlientRepo klientRepo) {
        this.klientRepo = klientRepo;
    }

    public Klient zbudujObiektRaportu(Long id) {
        logger.info("Budowanie obiektu raportu dla klienta id={}", id);
        return klientRepo.findById(id).orElseThrow();
    }

    public XSSFWorkbook zbudujObiektPlikuXlsx(Klient k) {
        logger.info("Budowanie pliku XLSX dla klienta id={}", k.getId());

        XSSFWorkbook wb = new XSSFWorkbook();
        XSSFSheet sheet = wb.createSheet("Klient");

        int r = 0;
        XSSFRow header = sheet.createRow(r++);
        header.createCell(0).setCellValue("Pole");
        header.createCell(1).setCellValue("Wartosc");

        XSSFRow row1 = sheet.createRow(r++);
        row1.createCell(0).setCellValue("ID");
        row1.createCell(1).setCellValue(k.getId() == null ? "" : String.valueOf(k.getId()));

        XSSFRow row2 = sheet.createRow(r++);
        row2.createCell(0).setCellValue("Imie");
        row2.createCell(1).setCellValue(k.getImie() == null ? "" : k.getImie());

        XSSFRow row3 = sheet.createRow(r++);
        row3.createCell(0).setCellValue("Nazwisko");
        row3.createCell(1).setCellValue(k.getNazwisko() == null ? "" : k.getNazwisko());

        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);

        return wb;
    }
}
