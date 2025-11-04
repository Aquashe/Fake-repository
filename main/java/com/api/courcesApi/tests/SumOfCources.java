package com.api.courcesApi.tests;

import com.api.common.ReusableMethods;
import com.api.courcesApi.files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumOfCources {

    @Test
    public void sumOfCources(){

        JsonPath coursesApiJson = ReusableMethods.rawToJson(Payload.coursePrice());

        int coursesCount = coursesApiJson.getInt("courses.size()");
        int totalAmount = coursesApiJson.getInt("dashboard.purchaseAmount");
        int sum =0;
        for(int i=0; i<coursesCount;i++)
            sum += coursesApiJson.getInt("courses["+i+"].price") * coursesApiJson.getInt("courses["+i+"].copies");
        System.out.println("\tPurchase Amount : "+totalAmount+"\t\tTotal Courses Amount : "+sum);
        Assert.assertEquals(totalAmount,sum);
    }
}
