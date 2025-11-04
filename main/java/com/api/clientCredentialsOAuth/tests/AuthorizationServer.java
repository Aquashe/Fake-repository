package com.api.clientCredentialsOAuth.tests;

import com.api.clientCredentialsOAuth.files.TokenData;
import com.api.clientCredentialsOAuth.httpMethods.AuthorizationServerApi;
import com.api.clientCredentialsOAuth.httpMethods.GetCourceDetailsApi;
import com.api.clientCredentialsOAuth.pojo.Courses;
import com.api.common.ReusableMethods;
import org.testng.annotations.Test;

import java.lang.reflect.Field;
import java.util.List;


public class AuthorizationServer {

    @Test
    public void authorizationServerSend(){
        String  accessToken = ReusableMethods.rawToJson(AuthorizationServerApi.authorizationServerEndpoint()).getString("access_token");
        String tokenType = ReusableMethods.rawToJson(AuthorizationServerApi.authorizationServerEndpoint()).getString("token_type");
        String expiresIn = ReusableMethods.rawToJson(AuthorizationServerApi.authorizationServerEndpoint()).getString("expires_in");
        String refreshToken = ReusableMethods.rawToJson(AuthorizationServerApi.authorizationServerEndpoint()).getString("refresh_token");
        String scope = ReusableMethods.rawToJson(AuthorizationServerApi.authorizationServerEndpoint()).getString("scope");

        TokenData.addNewAccessToken(accessToken);

        System.out.println("access_token :"+accessToken);
        System.out.println("token_type :"+tokenType);
        System.out.println("expires_in :"+expiresIn);
        System.out.println("refresh_token :"+refreshToken);
        System.out.println("scope :"+scope);
    }

    @Test
    public static  void getCourseDetails(){
        String instructor = GetCourceDetailsApi.getCourseDetails().getInstructor();
        String url = GetCourceDetailsApi.getCourseDetails().getUrl();
        String services = GetCourceDetailsApi.getCourseDetails().getServices();
        String expertise = GetCourceDetailsApi.getCourseDetails().getExpertise();
        Courses courses = GetCourceDetailsApi.getCourseDetails().getCourses();
        String linkedIn = GetCourceDetailsApi.getCourseDetails().getLinkedIn();

        System.out.println("instructor :"+instructor);
        System.out.println("url :"+url);
        System.out.println("services :"+services);
        System.out.println("expertise :"+expertise);
        System.out.println("Courses :");
        try {
            for (Field field : courses.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                Object value = field.get(courses);
                if (value instanceof List<?> list) {
                    System.out.println("\t"+field.getName()+": ");
                    if (list.isEmpty()) {
                        System.out.println("  (No courses found)");
                    } else {
                        for (Object item : list) {
                            for (Field innerField : item.getClass().getDeclaredFields()) {
                                innerField.setAccessible(true);
                                System.out.println("\t\t" + innerField.getName() + ": " + innerField.get(item));
                            }
                            System.out.println(); // space between courses
                        }
                    }
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        System.out.println("linkedIn : "+linkedIn);
    }


}
