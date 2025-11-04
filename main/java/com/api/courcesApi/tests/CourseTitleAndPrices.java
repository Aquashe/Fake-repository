package com.api.courcesApi.tests;

import com.api.common.ReusableMethods;
import com.api.courcesApi.files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class CourseTitleAndPrices {
    
    @Test
    public void printCourseTitleAndPrices(){

        JsonPath coursesApiJson = ReusableMethods.rawToJson(Payload.coursePrice());
        int coursesCount = coursesApiJson.getInt("courses.size()");
        
        for(int i=0; i<coursesCount;i++)
            System.out.println("\t"+coursesApiJson.get("courses["+i+"].title")+": "+coursesApiJson.get("courses["+i+"].price"));
    }
}
