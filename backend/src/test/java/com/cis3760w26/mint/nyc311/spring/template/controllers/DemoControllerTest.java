package com.cis3760w26.mint.nyc311.spring.template.controllers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DemoControllerTest {

    DemoController connect = new DemoController();

    @Test
    void testReturnPing() {
        String result = connect.getDemo();
        assertEquals("ping!", result);
    }
}