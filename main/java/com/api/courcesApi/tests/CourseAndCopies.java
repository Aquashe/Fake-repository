package com.api.courcesApi.tests;

import com.api.common.ReusableMethods;
import com.api.courcesApi.files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

public class CourseAndCopies {

    @Test
    public void printCourseCopies(){

        JsonPath coursesApiJson = ReusableMethods.rawToJson(Payload.coursePrice());
        String courseName = "RPA";
        String property = "copies";

        for(int i=0; i<coursesApiJson.getInt("courses.size()");i++){
            if(coursesApiJson.getString("courses["+i+"].title").equalsIgnoreCase(courseName)){
                System.out.println("Number of copies sold by "+courseName+" :\t"+coursesApiJson.getString("courses["+i+"]."+property+""));
                break;
            }
        }


    }
}
