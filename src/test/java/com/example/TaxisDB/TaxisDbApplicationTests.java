package com.example.TaxisDB;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class TaxisDbApplicationTests {

    @Test
    void contextLoads() {
        // Solo verifica que el contexto de Spring se cargue
    }
}

