package com.cis3760w26.mint.nyc311.spring.template.requests;
/*
import com.cis3760w26.mint.nyc311.spring.template.requests.dao.RequestsDao;
import com.cis3760w26.mint.nyc311.spring.template.requests.models.Request;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// These are the test cases for the Getters and Setters of the Request class
// backend/src/main/java/com/cis3760w26/mint/nyc311/spring/template/requests/models/Request.java
@ExtendWith(MockitoExtension.class)
class RequestsServiceImplTest {
    @Mock
    private RequestsDao requestsDao;

    @InjectMocks
    private RequestsServiceImpl requestsService;

    private Request sampleRequest;

    @BeforeEach
    void setUp() {
        sampleRequest = new Request(1, "Pothole", 40.7128f, -74.0060f, 10001, "Open");
    }

    @Test
    void addRequestSuccessReturnsRequest() {
        when(requestsDao.save(sampleRequest)).thenReturn(sampleRequest);

        Request result = requestsService.addRequest(sampleRequest);

        int id = result.getId();
        String problemDetail = result.getProblemDetail();
        Integer zip = result.getZipcode(); 
        String status = result.getProblemStatus();


        assertNotNull(result);
        assertEquals(1, id);
        assertEquals("Pothole", problemDetail);
        assertEquals(10001, zip);
        assertEquals("Open", status);

        verify(requestsDao, times(1)).save(sampleRequest);
    }

    @Test
    void addRequestDaoThrowsReturnsNull() {
        when(requestsDao.save(sampleRequest)).thenThrow(new RuntimeException("DB error"));

        // System.out.println("Testing");

        Request result = requestsService.addRequest(sampleRequest);

        assertNull(result);
        verify(requestsDao, times(1)).save(sampleRequest);
    }

    @Test
    void getRequestExistingIdReturnsRequest() {
        when(requestsDao.findById(1)).thenReturn(Optional.of(sampleRequest));

        Request result = requestsService.getRequest(1);

        int id = result.getId();
        String problemDetail = result.getProblemDetail();


        assertNotNull(result);
        assertEquals(1, id);
        assertEquals("Pothole", problemDetail);
        verify(requestsDao, times(1)).findById(1);
    }

    @Test
    void getRequestNonExistingIdThrowsException() {
        when(requestsDao.findById(999)).thenReturn(Optional.empty());

        assertThrows(Exception.class, () -> requestsService.getRequest(999));
        verify(requestsDao, times(1)).findById(999);
    }

    @Test
    void updateRequestSuccessReturnsUpdatedRequest() {
    
        Request updated = new Request(1, "Loud Party", 10.7128f, -14.0060f, 123123, "Closed");

    
        when(requestsDao.save(updated)).thenReturn(updated);
        when(requestsDao.findById(1)).thenReturn(Optional.of(updated));
    
        Request result = requestsService.updateRequest(updated);
    
        int id = result.getId();
        String problemDetail = result.getProblemDetail();
    
        assertNotNull(result);
        assertEquals(1, id);
        assertEquals("Loud Party", problemDetail);
        assertEquals(123123, result.getZipcode());
        assertEquals("Closed", result.getProblemStatus());

        verify(requestsDao, times(1)).save(updated);
        verify(requestsDao, times(1)).findById(1);
    }

    @Test
    void deleteRequestSuccessReturnsDeleted() {
        doNothing().when(requestsDao).deleteById(1);

        String result = requestsService.deleteRequest(1);

        assertEquals("Deleted", result);
        verify(requestsDao, times(1)).deleteById(1);
    }

    @Test
    void deleteRequestDaoThrowsReturnsErrorMessage() {
        doThrow(new RuntimeException("Not found")).when(requestsDao).deleteById(999);

        String result = requestsService.deleteRequest(999);

        assertEquals("Not found", result);
        verify(requestsDao, times(1)).deleteById(999);
    }

    @Test
    void allRequestsReturnsAllRequests() {
        Request request2 = new Request(1, "Other", 10.1238f, -7.1230f, 9999, "Closed");

        List<Request> requests = Arrays.asList(sampleRequest, request2);
        when(requestsDao.findAll()).thenReturn(requests);

        Iterable<Request> result = requestsService.allRequests();

        assertNotNull(result);
        List<Request> resultList = (List<Request>) result;


        assertEquals(2, resultList.size());
        verify(requestsDao, times(1)).findAll();
    }

    @Test
    void allRequestsEmptyReturnsEmptyList() {
        when(requestsDao.findAll()).thenReturn(Arrays.asList());

        Iterable<Request> result = requestsService.allRequests();

        assertNotNull(result);
        assertFalse(result.iterator().hasNext());
        verify(requestsDao, times(1)).findAll();
    }

    @Test
    void countReturnsCount() {
        when(requestsDao.getCount()).thenReturn(5L);

        Long result = requestsService.count();

        assertEquals(5L, result);
        verify(requestsDao, times(1)).getCount();
    }

    @Test
    void countZeroRequestsReturnsZero() {
        when(requestsDao.getCount()).thenReturn(0L);

        Long result = requestsService.count();

        assertEquals(0L, result);
        verify(requestsDao, times(1)).getCount();
    }

    @Test
    void complaintCountGroupsSmallAndOtherComplaintsIntoOther() {
        List<Object[]> complaintRows = Arrays.asList(
            new Object[] { "Noise", 6000L },
            new Object[] { "Pothole", 3000L },
            new Object[] { "Other", 1500L }
        );

        System.out.println("Working");
        when(requestsDao.getCountByComplaints()).thenReturn(complaintRows);

        HashMap<String,Long> result = requestsService.complaintCount();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(6000L, result.get("Noise"));
        assertEquals(4500L, result.get("Other"));
        verify(requestsDao, times(1)).getCountByComplaints();
    }

    @Test
    void complaintCountDoesNotCreateOtherWhenNoSmallCategoriesExist() {
        List<Object[]> complaintRows = Arrays.asList(
            new Object[] { "Noise", 6000L },
            new Object[] { "Pothole", 7000L }
        );

        when(requestsDao.getCountByComplaints()).thenReturn(complaintRows);

        HashMap<String,Long> result = requestsService.complaintCount();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(6000L, result.get("Noise"));
        assertEquals(7000L, result.get("Pothole"));
        assertFalse(result.containsKey("Other"));
        verify(requestsDao, times(1)).getCountByComplaints();
    }

}
*/