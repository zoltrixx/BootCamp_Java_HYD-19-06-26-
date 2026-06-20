package com.RestAssuredPractice;

	import org.json.JSONObject;
	import org.testng.annotations.BeforeClass;
	import org.testng.annotations.Test;

	import io.restassured.RestAssured;
	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	public class PostMethodPractice {
		
		@BeforeClass
		public void setup() {
			//Set base url
			RestAssured.baseURI="https://reqbin.com/echo/post/json";
		}
		
		@Test
		public void testPostRequestBDD() {
			System.out.println("---BDD APPROACH---");
			//Create JSON Object
			JSONObject requestBody=new JSONObject();
			requestBody.put("title," ,"ASTHA");
			requestBody.put("body","Professional");
			requestBody.put("userID" , "22051673");
			
			System.out.println("Request Body: "+requestBody.toString());
			
			//BDD Style Test- Given, When, Then
			given()
				.log().all() //Log response details
				.header("Content-Type","application/json")
				.body(requestBody.toString())
			.when()
				.post("/posts")
			.then()
				.log().all()
				.statusCode(201)
				.statusLine(containsString("201"))
				.contentType("application/json")
				.body("title", equalTo("ASTHA"))
				.body("body", equalTo("Professional"))
				.body("userID", equalTo("22051673"))
				.body("id", notNullValue())
				.time(lessThan(100000L));
				System.out.println("BDD Apporach Completed");                                                         
				
		}

	}

