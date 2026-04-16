package com.cis3760w26.mint.nyc311.spring.template.requests;

import com.cis3760w26.mint.nyc311.spring.template.requests.models.Request;
import java.util.HashMap;

public interface RequestsService {
    public Request addRequest(Request newRequest);

    public Request getRequest(Integer id);
    
    public Request updateRequest(Request updatedRequest);

    //keeping delete as a string for now(basing implementation off original to-do list but can be changed if needed)
    public String deleteRequest(Integer id);

    public Iterable<Request> allRequests();

    public Long count();

    public Integer complaintByZipcode(Integer zipcode);

    public Integer statusByZipcode(Integer zipcode, String problemStatus);

    public HashMap<String, Long> complaintCount();

    public Long countByMonth(Integer month);

    public Integer statusByMonth(Integer month, String problemStatus);

    public String getMostCommonComplaintByMonth(Integer month);

    public HashMap<String, Long> monthlyReport(Integer month);
}
