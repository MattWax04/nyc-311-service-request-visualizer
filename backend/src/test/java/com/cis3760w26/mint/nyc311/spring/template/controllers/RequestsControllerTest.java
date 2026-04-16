package com.cis3760w26.mint.nyc311.spring.template.controllers;
/*
import com.cis3760w26.mint.nyc311.spring.template.requests.RequestsService;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RequestsControllerTest {

    @Mock
    private RequestsService requestsService;

    @InjectMocks
    private RequestsController requestsController;

    private Request sampleRequest;

    @BeforeEach
    void setUp() {
        sampleRequest = new Request(1, "Loud Party", 10.7128f, -14.0060f, 123123, "Closed");
    }

    @Test
    void addRequestReturnsCreatedRequest() {
        when(requestsService.addRequest(sampleRequest)).thenReturn(sampleRequest);

        Request result = requestsController.addRequest(sampleRequest);

        int id = result.getId();
        String problemDetail = result.getProblemDetail();

        assertNotNull(result);
        assertEquals(1, id);
        assertEquals("Loud Party", problemDetail);
        verify(requestsService, times(1)).addRequest(sampleRequest);
    }

    @Test
    void addRequestServiceReturnsNullReturnsNull() {
        when(requestsService.addRequest(sampleRequest)).thenReturn(null);

        Request result = requestsController.addRequest(sampleRequest);

        assertNull(result);
        verify(requestsService, times(1)).addRequest(sampleRequest);
    }

    @Test
    void getRequestExistingIdReturnsRequest() {
        when(requestsService.getRequest(1)).thenReturn(sampleRequest);

        Request result = requestsController.getRequest(1);

        int id = result.getId();

        assertNotNull(result);
        assertEquals(1, id);
        verify(requestsService, times(1)).getRequest(1);
    }

    @Test
    void updateRequestReturnsUpdatedRequest() {
        Request updated = new Request(1, "Resolved noise complaint", 40.7580f, -73.9855f, 123123, "Closed");
        when(requestsService.updateRequest(updated)).thenReturn(updated);

        Request result = requestsController.updateRequest(updated);

        assertNotNull(result);
        assertEquals("Resolved noise complaint", result.getProblemDetail());
        verify(requestsService, times(1)).updateRequest(updated);
    }

    @Test
    void updateRequestServiceReturnsNullReturnsNull() {
        when(requestsService.updateRequest(sampleRequest)).thenReturn(null);

        Request result = requestsController.updateRequest(sampleRequest);

        assertNull(result);
    }

    @Test
    void deleteRequestSuccessReturnsDeleted() {
        when(requestsService.deleteRequest(1)).thenReturn("Deleted");

        String result = requestsController.deleteRequest(1);

        assertEquals("Deleted", result);
        verify(requestsService, times(1)).deleteRequest(1);
    }

    @Test
    void deleteRequestFailureReturnsErrorMessage() {
        when(requestsService.deleteRequest(999)).thenReturn("Not found");

        String result = requestsController.deleteRequest(999);

        assertEquals("Not found", result);
    }

    @Test
    void allRequestsReturnsList() {
        Request request2 = new Request(2, "Loud Music/Party", 40.730f, -73.935f, 10001, "Open");
        List<Request> requests = Arrays.asList(sampleRequest, request2);
        when(requestsService.allRequests()).thenReturn(requests);

        Iterable<Request> result = requestsController.allRequests();

        assertNotNull(result);
        List<Request> resultList = (List<Request>) result;
        assertEquals(2, resultList.size());
        verify(requestsService, times(1)).allRequests();
    }

    @Test
    void countReturnsCount() {
        when(requestsService.count()).thenReturn((long) 10);

        Long result = requestsController.count();

        assertEquals(10, result);
        verify(requestsService, times(1)).count();
    }

    @Test
    void countZeroRequestsReturnsZero() {
        when(requestsService.count()).thenReturn((long) 0);

        Long result = requestsController.count();

        assertEquals(0, result);
    }

    @Test
    void complaintCountReturnsComplaintMap() {
        HashMap<String, Long> complaintCounts = new HashMap<>();
        complaintCounts.put("Noise", (long) 6000);
        complaintCounts.put("Other", (long) 4500);

        when(requestsService.complaintCount()).thenReturn(complaintCounts);

        HashMap<String,Long> result = requestsController.complaintCount();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(6000, result.get("Noise"));
        assertEquals(4500, result.get("Other"));
        verify(requestsService, times(1)).complaintCount();
    }
}
*/