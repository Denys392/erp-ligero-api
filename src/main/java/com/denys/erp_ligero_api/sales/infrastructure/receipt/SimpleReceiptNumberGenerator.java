package com.denys.erp_ligero_api.sales.infrastructure.receipt;

import com.denys.erp_ligero_api.sales.domain.port.out.ReceiptNumberGenerator;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class SimpleReceiptNumberGenerator implements ReceiptNumberGenerator {

    @Override
    public String nextReceiptNumber() {
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String shortId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "BOL-" + date + "-" + shortId;
    }
}