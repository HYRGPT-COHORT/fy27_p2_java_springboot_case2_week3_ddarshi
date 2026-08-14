package com.deloitte.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.dto.IssueDTO;

@FeignClient(name = "Issue-Service")
public interface IssueClient {

    @GetMapping("/issues/assigned/{assigneeId}")
    List<IssueDTO> getIssuesByAssignee(@PathVariable("assigneeId") Integer assigneeId);

}