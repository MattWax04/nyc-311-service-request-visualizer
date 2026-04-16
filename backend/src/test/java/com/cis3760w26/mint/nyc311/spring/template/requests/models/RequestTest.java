package com.cis3760w26.mint.nyc311.spring.template.requests.models;
/*
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Testing if the getters are being set correctly and if the setters are updating the values correctly
class RequestTest {

    @Test
    void testingDataInput() {
        Request req = new Request(1, "Pothole", 40.7128f, -74.0060f, 10001, "Open");

        int id = req.getId();
        String problem = req.getProblemDetail();
        Float lat = req.getLatitude();
        Float lng = req.getLongitude();
        Integer zip = req.getZipcode();
        String status = req.getProblemStatus();

        assertEquals(1, id);
        assertEquals("Pothole", problem);
        assertEquals(40.7128f, lat);
        assertEquals(-74.0060f, lng);
        assertEquals(10001, zip);
        assertEquals("Open", status);
    }
   
    @Test
    void testingDataNULL() {
        Request req = new Request();
        
        
        Integer id = req.getId();
        String problem = req.getProblemDetail();
        Float lat = req.getLatitude();
        Float lng = req.getLongitude();

        assertNull(id);
        assertNull(problem);
        assertNull(lat);
        assertNull(lng);
    }
    
    @Test
    void updateID() {
        Request req = new Request(123, "Loud Music", 40.7128f, -74.0060f, 10001, "Open");

        req.setId(123);
        assertEquals(123, req.getId());
    } 

    @Test
    void updateLatutide() {
        Request req = new Request(123, "Loud Music", 23.7128f, -74.0060f, 10001, "Open");

        req.setLatitude(23.7128f);
        assertEquals(23.7128f, req.getLatitude());
    } 

    @Test
    void updateLong() {
        Request req = new Request(123, "Loud Music", 40.7128f, -14.0060f, 10001, "Open");

        req.setLongitude(-14.0060f);
        assertEquals(-14.0060f, req.getLongitude());
    }

}
*/