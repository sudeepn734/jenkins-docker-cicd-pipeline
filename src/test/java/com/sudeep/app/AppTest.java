package com.sudeep.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {
    @Test
    void greetingMentionsPipeline() {
        assertTrue(App.greeting().contains("CI/CD pipeline"));
    }
}
