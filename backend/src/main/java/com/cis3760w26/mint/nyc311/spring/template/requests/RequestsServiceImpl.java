package com.cis3760w26.mint.nyc311.spring.template.requests;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cis3760w26.mint.nyc311.spring.template.requests.dao.RequestsDao;
import com.cis3760w26.mint.nyc311.spring.template.requests.models.Request;

@Service
public class RequestsServiceImpl implements RequestsService {
    
    @Autowired
    private RequestsDao requestsDao;

    
    @Override
    public Request addRequest(Request newRequest) {
        try {
            requestsDao.save(newRequest);
        } catch (Exception exception) {
            return null;
        }
        return newRequest;
    }

    @Override
    public Request getRequest(Integer id) {
        return requestsDao.findById(id).get();
    }

    @Override
    public Request updateRequest(Request updatedRequest) {
        try {
            requestsDao.save(updatedRequest);
        } catch (Exception exception) {
            return null;
        }
        return getRequest(updatedRequest.getId());
    }

    //keeping delete as a string for now(basing implementation off original to-do list but can be changed if needed)
    @Override
    public String deleteRequest(Integer id) {
        try {
            requestsDao.deleteById(id);
        } catch (Exception exception) {
            return exception.getMessage();
        }
        return "Deleted";
    }

    @Override
    public Iterable<Request> allRequests() {
        return requestsDao.findAll();
    }

    @Override
    public Long count() {
        return requestsDao.getCount().longValue();
    }

    @Override
    public Integer complaintByZipcode(Integer zipcode) {
        return requestsDao.getComplaintCount(zipcode).intValue();
    }

    @Override
    public Integer statusByZipcode(Integer zipcode, String problemStatus) {
        return requestsDao.getStatusCount(zipcode, problemStatus).intValue();
    }

    @Override
    public HashMap<String, Long> complaintCount() {
        //the JPA query returns a list of Objects
        List<Object[]> list = requestsDao.getCountByComplaints();
        //create a hashmap to store data easily
        HashMap<String, Long> complaintCounts = new HashMap<>();

        //count for other categories(to avoid 100's of small counts)
        Long finalCount = (long)0;

        //loop through the object pairs(each row has the problemDetail and count)
        for (Object[] entry : list) {
            //need to be casted back
            String complaint = (String)entry[0];
            Long count = (Long)entry[1];

            //check for small detail(under 5000) or the Other category
            if ((count < 5000) || (complaint.equals("Other"))) {
                //add it to the main count
                finalCount += count;
            } else {
                //valid category, put in the hashmap
                complaintCounts.put(complaint, count);
            }
        }

        //if there is an existing count, add it to the map
        if (finalCount > 0) {
            complaintCounts.put("Other", finalCount);
        }

        return complaintCounts;
    }

    @Override
    public Long countByMonth(Integer month) {
        return requestsDao.getCountByMonth(month).longValue();
    }

    @Override
    public Integer statusByMonth(Integer month, String problemStatus) {
        return requestsDao.getStatusByMonth(month, problemStatus).intValue();
    }

    @Override
    public String getMostCommonComplaintByMonth(Integer month) {
        List<Object[]> list = requestsDao.getCountByMonthlyComplaints(month);

        //make sure list isn't empty and consider Other being the largest(we prefer something that will give us more insight)
        if (list.size() > 0) {
            //the first entry is the most common complaint since the query is ordered by count
            if (((String)list.get(0)[0]).equals("Other") && list.size() > 1) {
                //if the most common complaint is other, return the second most common complaint
                return (String)list.get(1)[0];
            } else {
                //return the most common complaint even if it is other
                return (String)list.get(0)[0];
            }
        } else {
            return "No complaints";
        }
    }

    @Override
    public HashMap<String, Long> monthlyReport(Integer month) {
        //create a hashmap to store counts
        HashMap<String, Long> monthReport = new HashMap<>();

        //convert the counts to longs for the map
        monthReport.put("totalCount", countByMonth(month));
        monthReport.put("openCount", statusByMonth(month, "Open").longValue());
        monthReport.put("closedCount", statusByMonth(month, "Closed").longValue());
        monthReport.put("inprogressCount", statusByMonth(month, "In Progress").longValue());

        return monthReport;
    }


}