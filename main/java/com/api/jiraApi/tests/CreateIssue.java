package com.api.jiraApi.tests;

import com.api.common.ReusableMethods;
import com.api.jiraApi.files.IssueData;
import com.api.jiraApi.httpMethods.CreateIssueApi;
import org.testng.annotations.Test;

public class CreateIssue {

    @Test
    public void createIssue(){
        String issueId = ReusableMethods.rawToJson(CreateIssueApi.createIssue()).getString("id");
        String issueKey = ReusableMethods.rawToJson(CreateIssueApi.createIssue()).getString("key");
        String issueSelf = ReusableMethods.rawToJson(CreateIssueApi.createIssue()).getString("self");
        IssueData.issueId = issueId;

        System.out.println("id :"+issueId);
        System.out.println("key : "+issueKey);
        System.out.println("self :"+issueSelf);

    }
}
