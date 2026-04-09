package activitiesRequests;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;


public class GetRequestTestCases {
	@Test
	public void verifyGetWithValidReq() {
		given()
		.when()
		.get("https://fakerestapi.azurewebsites.net/api/v1/Authors")
		.then()
		.log().all()
		.statusCode(200);
		
	}

}
