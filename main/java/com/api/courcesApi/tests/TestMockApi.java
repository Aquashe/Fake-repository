package com.api.courcesApi.tests;

import com.api.common.ReusableMethods;
import com.api.courcesApi.files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class TestMockApi {

    @Test
    public void testMockApi(){

        JsonPath coursesApiJson = ReusableMethods.rawToJson(Payload.coursePrice());
        int coursesCount = coursesApiJson.getInt("courses.size()");
        int totalAmount = coursesApiJson.getInt("dashboard.purchaseAmount");
        String firstCourseTitle = coursesApiJson.getString("courses[0].title");


        System.out.println("1. Courses Count : "+coursesCount);
        System.out.println("2. Total Amount  : "+totalAmount);
        System.out.println("3. First course Title : "+firstCourseTitle);
    }
}
