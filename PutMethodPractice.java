package com.RestAssuredPractice;
	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	import org.json.JSONObject;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	import io.restassured.RestAssured;

	public class PutMethodPractice {
		
		@BeforeClass
		public void setup() {
			RestAssured.baseURI="https://dummy.restapiexample.com/api/v1";
		}
		@Test
		public void updateEmployees() {
			JSONObject request= new JSONObject();
			request.put("name", "ASTHA");
			request.put("salary", "20000");
			request.put("age", "23");
			given()
				.header("Content-Type","application/json")
				.body(request.toString())
			.when()
				.put("/update/21")
				
				.then()
					.log().all()
					.statusCode(200)
					.body("status", equalTo("success"));
		}

	}

