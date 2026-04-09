package activitiesRequests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class PostReqValidations {
	@Test
	public void verifyPostWithValidReqSpec() {
		given()
		.body("{\r\n"
				+ "  \"id\": 123,\r\n"
				+ "  \"title\": \"rest\",\r\n"
				+ "  \"dueDate\": \"2026-03-05T10:46:49.738Z\",\r\n"
				+ "  \"completed\": true\r\n"
				+ "}\r\n"
				)
		.header("Content-Type","application/json")
		.pathParam("activities", "api/v1/Activities")
		.when()
		.post("https://fakerestapi.azurewebsites.net/{activities}")
		.then()
		.statusCode(200)
		.body("id",hasItem(123))
		.body("title",equalTo("rest"))
		.body("dueDate",hasItem(2026))
		.body("completed",equalTo(true))
		
		.log().all();
		
	}
@Test
public void verifyPostWithInvalidReqSpec() {
	given().body("{\r\n"
			+ "  \"id\": '123' ,\r\n"
			+ "  \"title\": \"Rest\",\r\n"
			+ "  \"dueDate\": \"2026-03-05T10:46:49.738Z\",\r\n"
			+ "  \"completed\": true\r\n"
			+ "}\r\n"
			+ "}")
	.header("Content-Type","application/json")
	.when()
	.post("https://fakerestapi.azurewebsites.net/api/v1/Activities")
	.then()
	.statusCode(200)
	.log().all();

}

public void verifyPostWithInvalidReqSpec1() {
	given().body("{\r\n"
			+ "  \"id\": 123,\r\n"
			+ "  \"title\": \"rest\",\r\n"
			+ "  \"dueDate\": \"2026-03-05T10:46:49.738Z\",\r\n"
			+ "  \"completed\": true\r\n"
			+ "}\r\n"
			+ "}")
	.header("Content-Type","application/json")
	.queryParam("page", "1")
	.queryParam("per_page", "20")
	.when()
	.post("https://fakerestapi.public/v2/users")    //public/v2/users?page=1&per_page=20
	.then()
	.statusCode(400)
	.log().all();
	
   }

} 
 