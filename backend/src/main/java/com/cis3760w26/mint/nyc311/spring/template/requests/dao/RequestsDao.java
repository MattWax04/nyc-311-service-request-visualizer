package com.cis3760w26.mint.nyc311.spring.template.requests.dao;

import com.cis3760w26.mint.nyc311.spring.template.requests.models.Request;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface RequestsDao extends CrudRepository<Request, Integer> {

    @Query("SELECT COUNT(r) FROM Request r")
    Long getCount();

    @Query("SELECT COUNT(r) FROM Request r WHERE r.zipcode = ?1")
    Long getComplaintCount(Integer zipcode);

    @Query("SELECT COUNT(r) FROM Request r WHERE r.zipcode = ?1 AND r.problemStatus = ?2")
    Long getStatusCount(Integer zipcode, String problemString);

    //https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
    //Similarily to sort, the JPA query will return with a type(Object[]) different than what we want(hashmap)
    //We can take this and convert it over in implementation
    @Query("SELECT r.problemDetail, COUNT(r) FROM Request r GROUP BY r.problemDetail")
    List<Object[]> getCountByComplaints();

    //https://www.w3schools.com/sql/func_sqlserver_month.asp
    //MONTH used to grab the month number from datetime
    @Query("SELECT COUNT(r) FROM Request r WHERE MONTH(r.createdDate) = ?1")
    Long getCountByMonth(Integer month);

    @Query("SELECT COUNT(r) FROM Request r WHERE MONTH(r.createdDate) = ?1 AND r.problemStatus = ?2")
    Long getStatusByMonth(Integer month, String problemStatus);

    //order by count makes it easier to grab the most common complaint
    @Query("SELECT r.problemDetail, COUNT(r) FROM Request r WHERE MONTH(r.createdDate) = ?1 GROUP BY r.problemDetail ORDER BY COUNT(r) DESC")
    List<Object[]> getCountByMonthlyComplaints(Integer month);

}
