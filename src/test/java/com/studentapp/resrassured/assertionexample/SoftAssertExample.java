package com.studentapp.resrassured.assertionexample;

import com.studentapp.constants.EndPoints;
import com.studentapp.testbase.TestBase;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

/**
 * Created by Jay
 */
public class SoftAssertExample extends TestBase {

    @Test
    public void hardAssert() {
        given()
                .when().get(EndPoints.GET_ALL_STUDENT)
                .then()
                .body("[0].id", equalTo(2))
                .body("[0].firstName", equalTo("Murphy"))
                .body("[0].lastName", equalTo("Holmes"))
                .body("[0].programme", equalTo("Financial Analysis"));


    }

    @Test
    public void softAssert() {
        given()
                .when().get(EndPoints.GET_ALL_STUDENT)
                .then()
                .body("[0].id", equalTo(2),"[0].firstName", equalTo("Murphy"),"[0].lastName", equalTo("Holmes"),"[0].programme", equalTo("Financial Analysis"));

    }
}