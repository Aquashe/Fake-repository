package com.api.clientCredentialsOAuth.tests;

import com.api.clientCredentialsOAuth.httpMethods.GetCourceDetailsApi;
import com.api.clientCredentialsOAuth.pojo.Courses;
import com.api.clientCredentialsOAuth.pojo.GetCourseDetails;
import com.api.common.ReusableMethods;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class CourseDetails {

    @Test
    public static  void getCourseDetails(){
        String instructor = GetCourceDetailsApi.getCourseDetails().getInstructor();
        String url = GetCourceDetailsApi.getCourseDetails().getUrl();
        String services = GetCourceDetailsApi.getCourseDetails().getServices();
        String expertise = GetCourceDetailsApi.getCourseDetails().getExpertise();
        String linkedIn = GetCourceDetailsApi.getCourseDetails().getLinkedIn();
        Courses courses = GetCourceDetailsApi.getCourseDetails().getCourses();

        System.out.println("instructor :"+instructor);
        System.out.println("url :"+url);
        System.out.println("services :"+services);
        System.out.println("expertise :"+expertise);
        System.out.println("linkedIn : "+linkedIn);
        System.out.println("Courses :"+courses.toString());

    }
}
