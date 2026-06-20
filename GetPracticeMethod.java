package com.RestAssuredPractice;


import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GetPracticeMethod {


	@BeforeClass
	public void setup() {
		RestAssured.baseURI="https://dummy.restapiexample.com/api/v1";
	}
	@Test
	public void getAllEmployees() {
		given()
		.when()
			.get("/employees")
			
			.then()
				.log().all()
				.statusCode(200)
				.body("status", equalTo("success"))
				.body("data",notNullValue());
	}
}