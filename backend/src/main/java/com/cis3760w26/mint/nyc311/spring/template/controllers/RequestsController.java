package com.cis3760w26.mint.nyc311.spring.template.controllers;

import com.cis3760w26.mint.nyc311.spring.template.requests.RequestsService;
import com.cis3760w26.mint.nyc311.spring.template.requests.models.Request;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/requests")
public class RequestsController {
    private RequestsService requestsService;

    @Autowired
    RequestsController(RequestsService requestsService) {
        this.requestsService = requestsService;
    }

    @PostMapping("/add")
    public @ResponseBody Request addRequest(@RequestBody Request newRequest) {
        return requestsService.addRequest(newRequest);
    }

    @GetMapping("/{id}")
    public @ResponseBody Request getRequest(@PathVariable Integer id) {
        return requestsService.getRequest(id);
    }

    @PutMapping("/update")
    public @ResponseBody Request updateRequest(@RequestBody Request updatedRequest) {
        return requestsService.updateRequest(updatedRequest);
    }

    //keeping delete as a string for now(basing implementation off original to-do list but can be changed if needed)
    @DeleteMapping("/delete/{id}")
    public @ResponseBody String deleteRequest(@PathVariable Integer id) {
        return requestsService.deleteRequest(id);
    }

    @GetMapping("/all")
    public @ResponseBody Iterable<Request> allRequests() {
        return requestsService.allRequests();
    }

    @GetMapping("/count")
    public @ResponseBody Long count() {
        return requestsService.count();
    }

    @GetMapping("/count/zipcode/{zipcode}")
    public @ResponseBody Integer complaintByZipcode(@PathVariable Integer zipcode) {
        return requestsService.complaintByZipcode(zipcode);
    }

    @GetMapping("/count/status/{zipcode}/{problemStatus}")
    public @ResponseBody Integer statusByZipcode(@PathVariable Integer zipcode, @PathVariable String problemStatus) {
        return requestsService.statusByZipcode(zipcode, problemStatus);
    }

    @GetMapping("/count/complaints")
    public @ResponseBody HashMap<String, Long> complaintCount() {
        return requestsService.complaintCount();
    }

    @GetMapping("/report/complaint/month/{month}")
    public @ResponseBody String getMostCommonComplaintByMonth(@PathVariable Integer month) {
        return requestsService.getMostCommonComplaintByMonth(month);
    }

    @GetMapping("/report/count/month/{month}")
    public @ResponseBody HashMap<String, Long> monthlyReport(@PathVariable Integer month) {
        return requestsService.monthlyReport(month);
    }
}