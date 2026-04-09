package StepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.response.Response.*;
import static org.hamcrest.Matchers.*;

import org.hamcrest.Matchers;

public class ActivitiesGetRqeStepDefinitions {

	static String getUrl;
	Response response;

//Start Daya sir's code

	@Given("Base URL which is as {string}")
	public void setURL(String url) {
		url = "https://fakerestapi.azurewebsites.net/api/v1/Activities";
		this.getUrl = url;
	}

	@When("I am sending the url you are going to perform get operation")
	public void performGetMethod() {
		response = given().when().get(getUrl);

	}

	@Then("I want to get a valid status code as 200")
	public void validateStatusCode() {
		response.then().statusCode(200);

	}

	@And("I want to complete valid response body or payloads should be displayed in the console")
	public void validateResponseBody() {
		response.then().body("title[0]", Matchers.equalTo("Activity 1"));
		response.then().body("dueDate[1]", Matchers.notNullValue());
		response.then().body("completed[2]", Matchers.notNullValue());

		System.out.println("🔹 Response Status Code: " + response.getStatusCode());
		System.out.println("🔹 Full Response Body:");
		response.prettyPrint();

	}

//End Daya sir's code
	  
//Start Grox code
	
		/*
		 * @Given("Base URL which is as {string}") public void setURL(String baseUrl) {
		 * RestAssured.baseURI = baseUrl;
		 * System.out.println("✅ Base URL set successfully: " + baseUrl); }
		 * 
		 * @When("I am sending the url you are going to perform get operation") public void
		 * sendGetRequest() { response = given() .when() .get();
		 * 
		 * System.out.println("✅ GET request sent successfully"); }
		 * 
		 * @Then("I want to get a valid status code as 200") public void
		 * validateStatusCode() { response.then().statusCode(200);
		 * System.out.println("✅ Status Code 200 verified"); }
		 * 
		 * @And("I want to complete valid response body or payloads should be displayed in the console"
		 * ) public void validateResponseBody() {
		 * System.out.println("🔹 Response Status Code: " + response.getStatusCode());
		 * System.out.println("🔹 Full Response Body:"); response.prettyPrint();
		 * 
		 * // Optional assertions response.then().body("size()", greaterThan(0)); }
		 */
	  
	  
//End Grox code
	
	
	
	
   
		  
	  
	
}
