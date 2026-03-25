package api.endpoints;

import io.restassured.response.Response;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;

import api.payload.User;

public class UserEndPoint {

	public static Response createUser(User user)

	{
		Response response = 
			given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(user)
				
			.when()
				.post(Routes.post_url);
		return response;

	}
	
	
	public static Response readUser(String userName)

	{
		Response response = 
			given()
				.pathParam("username", userName)			
			.when()
				.get(Routes.get_url);
		return response;

	}

	public static Response UpdateUser(String userName, User user)

	{
		Response response = 
			given()
				.pathParam("username", userName)
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(user)
			.when()
				.put(Routes.update_url);
		return response;

	}

	public static Response deleteUser(String userName)

	{ 
		Response response = 
			given()
				.pathParam("username", userName)			
			.when()
				.delete(Routes.delete_url);
		return response;

	}
	

	
	
}
