package com.RestAssuredPractice;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteMethodPractice {
	
	@BeforeClass
	public void setup() {
		RestAssured.baseURI="https://dummy.restapiexample.com/api/v1";
	}
	@Test
	public void getAllEmployees() {
		given()
		.when()
			.delete("/delete/2")
			
			.then()
				.log().all()
				.statusCode(200)
				.body("status", equalTo("success"));
	}

}