package com.example.campingrental.controller;

import com.example.campingrental.entity.Klient;
import com.example.campingrental.service.ReportHelper;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ReportController {

    private static final Logger logger = LogManager.getLogger(ReportController.class);
    private final ReportHelper helper;

    public ReportController(ReportHelper helper) {
        this.helper = helper;
    }

    @GetMapping("/raport")
    public ResponseEntity<String> getRaport(@RequestParam("id") Long id, HttpServletResponse odp) throws IOException {
        logger.info("Zadanie raportu XLSX dla klienta id={}", id);

        try {
            Klient dr = helper.zbudujObiektRaportu(id);
            XSSFWorkbook wb = helper.zbudujObiektPlikuXlsx(dr);

            odp.setContentType("application/octet-stream");
            odp.setHeader("Content-Disposition", "attachment; filename=plikRaportu.xlsx");
            odp.setHeader("Access-Control-Expose-Headers", "Content-Disposition");

            ServletOutputStream os = odp.getOutputStream();
            wb.write(os);
            wb.close();
            os.close();

            logger.info("Zbudowano raport XLSX dla klienta id={}", id);
            return new ResponseEntity<>("Zbudowano raport", HttpStatus.OK);

        } catch (IllegalArgumentException e) {
            logger.warn("Raport: {}", e.getMessage());
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}