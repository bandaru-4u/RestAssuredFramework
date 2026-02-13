package apiEndPoints;
import static io.restassured.RestAssured.given;

import apiPayLoads.User;
import io.restassured.response.Response;

public class UserEndPoints {
	
	public static Response createUser(User payload)
	{
		Response response  = given()
		.header("Content-Type", "application/json")
		.header("accept","application/json")
		.body(payload)
		
		.when()
		.post(Routes.postUrl);
		
		return response;
	}
	
	
	public static Response getUser(String userName)
	{
		Response response = given()
		.pathParam("username", userName)
		
		.when()
		.get(Routes.getUrl);
		
		return response;
	}
	
	
	public static Response updateUser(User payload, String userName)
	{
		Response response  = given()
				.pathParam("username", userName)
				.header("Content-Type", "application/json")
				.header("accept","application/json")
				.body(payload)
				
				.when()
				.put(Routes.updateUrl);
				
				return response;
	}
	
	public static Response deleteUser(String userName)
	{
		Response response =given()
		.pathParam("username", userName)
		.header("Content-Type","application/json")
		.header("accept","application/json")
		
		.when()
		.delete(Routes.deleteUrl);
		return response;
	}

}
