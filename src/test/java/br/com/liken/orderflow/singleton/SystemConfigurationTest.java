package br.com.liken.orderflow.singleton;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SystemConfigurationTest {
    @Test
    void shouldReturnTheSameInstance() {
        var firstConfiguration = SystemConfiguration.getInstance();
        var secondConfiguration = SystemConfiguration.getInstance();

        assertSame(firstConfiguration, secondConfiguration);
    }

    @Test
    void shouldExposeTheApplicationName() {
        var configuration = SystemConfiguration.getInstance();

        assertEquals("OrderFlow", configuration.applicationName());
    }
}
