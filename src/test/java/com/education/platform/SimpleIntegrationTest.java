package com.education.platform;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SimpleIntegrationTest {

    @Test
    void contextLoads() {
        assertTrue(true);
    }

    @Test
    void testBasicMath() {
        int result = 2 + 2;
        assertTrue(result == 4, "2 + 2 должно быть 4");
    }
}