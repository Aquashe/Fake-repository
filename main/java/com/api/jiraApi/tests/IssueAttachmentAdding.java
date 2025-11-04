package com.api.jiraApi.tests;

import com.api.common.ReusableMethods;
import com.api.jiraApi.httpMethods.AddAttachmentApi;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

public class IssueAttachmentAdding {
    @Test
    public void addAttachmentToIssue(){
        String issueSelf = ReusableMethods.rawToJson(AddAttachmentApi.addAttachment()).getString("self");
        String issueId = ReusableMethods.rawToJson(AddAttachmentApi.addAttachment()).getString("id");
        String filename = ReusableMethods.rawToJson(AddAttachmentApi.addAttachment()).getString("filename");

        try {
            URL resource = IssueAttachmentAdding.class.getClassLoader().getResource("data/Image.png");
            Assert.assertEquals(filename, "["+Paths.get(resource.toURI()).toFile().getName()+"]");
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        System.out.println("self :"+issueSelf);
        System.out.println("id :"+issueId);
        System.out.println("filename : "+filename);
    }
}
