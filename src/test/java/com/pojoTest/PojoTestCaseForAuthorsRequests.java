package com.pojoTest;
import io.restassured.RestAssured.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.pojoClasses.PojoClassForAuthorsRequests;
import com.utils.Utility;

/** * This class is used to validate the POST request for Authors endpoint using POJO class.
 * It creates an instance of the POJO class, sets the required fields, and then sends a POST request to the API.
 * The response is validated to ensure that the data sent in the request matches the data received in the response.
 * It uses the RestAssured library for making HTTP requests and Hamcrest matchers for validating the response.
 * It uses Utility class to generate random data for the request body and to store common values like base URL and content type.
 * 
 * @author Sapna Jogdand
 */

public class PojoTestCaseForAuthorsRequests {
	@Test
	public void verifyPostReqSpecForAuthors() {
		PojoClassForAuthorsRequests pojo = new PojoClassForAuthorsRequests();
		pojo.setId(Utility.ranNumber);
		pojo.setIdBook(Utility.ranNumber);
		pojo.setFirstName(Utility.generatedString);	
		pojo.setLastName(Utility.generatedString);
		
		 given()
		.body(pojo)
		.header("Content-Type",Utility.contentTypeVal)
		.when()
		.post(Utility.baseURL + Utility.authorsURL)
		.then()
		.statusCode(200)
		.body("id",equalTo(Utility.ranNumber))
		.body("idBook",equalTo(Utility.ranNumber))
        .body("firstName",equalTo(Utility.generatedString))
		.body("lastName",equalTo(Utility.generatedString))
		.log().all();
		
	}

}
