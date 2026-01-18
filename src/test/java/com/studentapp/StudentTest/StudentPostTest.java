package com.studentapp.StudentTest;

import com.studentapp.model.StudentPojo;
import com.studentapp.testbase.TestBase;
import com.studentapp.utils.TestUtils;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/*
 *  Created by Jay
 */
public class StudentPostTest extends TestBase {

    @Test
    public void createStudent() {

        String email= TestUtils.getRandomValue()+ "piyu123@gmail.com";
        List<String> courseList=new ArrayList<>();
        courseList.add("Selenium");
        courseList.add("Java");

        StudentPojo studentPojo=new StudentPojo();
        studentPojo.setFirstName("Piyu");
        studentPojo.setLastName("Mahida");
        studentPojo.setEmail(email);
        studentPojo.setProgramme("API Automation");
        studentPojo.setCourses(courseList);
        Response response=SerenityRest.given()
                .header("Content-Type","application/json")
                .when()
                .body(studentPojo)
                .post();
            response.then().log().all().statusCode(201);


    }
}