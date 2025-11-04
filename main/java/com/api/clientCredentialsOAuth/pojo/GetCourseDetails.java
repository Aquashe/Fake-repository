package com.api.clientCredentialsOAuth.pojo;

import lombok.Data;

@Data
public class GetCourseDetails {
    private String instructor;
    private String url ;
    private String services;
    private String expertise;
    private Courses courses;
    private String linkedIn;
}
