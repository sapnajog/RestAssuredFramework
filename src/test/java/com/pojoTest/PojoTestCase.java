package com.pojoTest;

import com.pojoClasses.PojoClassExample;
import com.utils.Utility;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class PojoTestCase {
	@Test
	public void verifyPostWithValidReqSpec() {
		PojoClassExample pojo = new PojoClassExample();
		
		pojo.setId(123);
		pojo.setTitle("rest");
		pojo.setDueDate("2026-03-05T10:46:49.738Z");
		pojo.setCompleted(true);
		
		given()
		.body(pojo)
		.header("Content-Type","application/json")
		.when()
		.post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		.then()
		.statusCode(200)
		.body("id",equalTo(123))
		.body("title",equalTo("rest"))
		//.body("dueDate",hasItem(2026))
		.body("completed",equalTo(true))
		.log().all();
	}

}
