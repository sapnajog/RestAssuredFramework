package activitiesRequests;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

public class ValidGetMethod {
	@Test
	public void verifyGetWithValidReqSpec() {
		given()
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Activities")
		.then()
		.log().all()            // to log the response details
		.statusCode(200);
		
	}
	
	
}
