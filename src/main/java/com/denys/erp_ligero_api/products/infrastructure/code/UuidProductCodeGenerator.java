package com.denys.erp_ligero_api.products.infrastructure.code;

import com.denys.erp_ligero_api.products.domain.port.out.ProductCodeGenerator;
import org.springframework.stereotype.Component;

import java.text.Normalizer;
import java.util.Locale;
import java.util.UUID;

@Component
public class UuidProductCodeGenerator implements ProductCodeGenerator {

    @Override
    public String generate(String category) {

        String prefix = buildPrefix(category);

        String uuidPart = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();

        return prefix + "-" + uuidPart;
    }

    private String buildPrefix(String category) {
        if (category == null || category.isBlank()) {
            return "PROD";
        }

        String s = category.trim().toUpperCase(Locale.ROOT);

        s = Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "");

        s = s.replaceAll("[^A-Z0-9]", "");

        if (s.isBlank()) {
            return "PROD";
        }

        return s.length() >= 3 ? s.substring(0, 3) : String.format("%-3s", s).replace(' ', 'X');
    }
}