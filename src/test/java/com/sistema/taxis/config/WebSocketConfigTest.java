
package com.sistema.taxis.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class WebSocketConfigTest {

    @Test
    void debeCrearWebSocketConfig() {
        WebSocketConfig config = new WebSocketConfig();

        assertNotNull(config);
    }
}

