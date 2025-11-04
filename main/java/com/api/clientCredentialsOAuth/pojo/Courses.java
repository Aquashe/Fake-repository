package com.api.clientCredentialsOAuth.pojo;

import lombok.Data;

import java.lang.reflect.Field;
import java.util.List;

@Data
public class Courses {
    private List<CourseDetails> webAutomation;
    private List<CourseDetails> api;
    private List<CourseDetails> mobile;

}
