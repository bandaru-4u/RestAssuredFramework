package apiTests;

import org.testng.Assert;
import org.testng.annotations.Test;

import apiEndPoints.UserEndPoints;
import apiPayLoads.User;
import apiUtils.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTests {
	
	@Test(priority = 1, dataProvider="Data", dataProviderClass=DataProviders.class)
	public void testPostUser(double userID, String userName, String firstName, String lastName, String email,  String password, double phoneNumber)
	{
		User userPayLoad = new User();
		
		userPayLoad.setId((int)userID);	
		userPayLoad.setUsername(userName);		
		userPayLoad.setFirstName(firstName);	
		userPayLoad.setLastName(lastName);
		userPayLoad.setEmail(email);
		userPayLoad.setPassword(String.valueOf(password));
		userPayLoad.setPhone(String.valueOf(phoneNumber));
		
		Response response=	UserEndPoints.createUser(userPayLoad);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
	@Test(priority=2, dataProvider="Users", dataProviderClass=DataProviders.class)
	public void testDeleteUser(String userName)
	{
	Response response = UserEndPoints.deleteUser(userName);
	response.then().log().all();
Assert.assertEquals(response.getStatusCode(),200);	
	}
		
	

}
