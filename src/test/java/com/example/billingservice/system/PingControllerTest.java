package com.example.billingservice.system;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PingControllerTest {

    @Test
    void pingLiefertStatusOk() {
        var antwort = new PingController().ping();
        assertEquals("ok", antwort.get("status"));
    }
}