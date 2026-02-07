package com.api.automation;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;


public class BaseTest {
//initial
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }
}
