 package com.authorsRequests;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import com.utils.Utility;

public class AuthorsPostValidReqSpec {
	
	
	@Test
	public void validPostReqSpec() {
		
	given()
	.body(Utility.requestBody)
	.header("Content-Type",Utility.contentTypeVal)
	.when()
	.post(Utility.baseURL+Utility.authorsURL) 
	.then()
	//status code validation
	.statusCode(200)
	//Response body validation
	 .body("id", equalTo(Utility.ranNumber))             //equalTo is a method from hamcrest which is statically imported library to compare the expected and actual values
	 .body("idBook", equalTo(Utility.ranNumber))
	 .body("firstName", equalTo(Utility.generatedString))
	 .body("lastName", equalTo(Utility.generatedString))  
	 .log().all();
    
    
	}

}
