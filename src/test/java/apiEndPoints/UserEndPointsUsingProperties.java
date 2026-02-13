package apiEndPoints;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.ResourceBundle;

import apiPayLoads.User;
import io.restassured.response.Response;

public class UserEndPointsUsingProperties {
	
	static String getUrl(String propertyName) throws IOException
	{
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/Routes.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		return prop.getProperty(propertyName);
	}
	
	public static Response createUser(User payload) throws IOException
	{
		
		String post_url = getUrl("post_url");
		Response response  = given()
		.header("Content-Type", "application/json")
		.header("accept","application/json")
		.body(payload)
		
		.when()
		.post(post_url);
		
		return response;
	}
	
	public static Response deleteUser(String userName) throws IOException
	{
		String delete_url = getUrl("delete_url");
		Response response =given()
		.pathParam("username", userName)
		.header("Content-Type","application/json")
		.header("accept","application/json")
		
		.when()
		.delete(delete_url);
		return response;
	}

}
