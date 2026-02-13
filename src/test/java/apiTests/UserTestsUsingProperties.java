package apiTests;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import apiEndPoints.*;
import apiPayLoads.User;
import io.restassured.response.Response;

public class UserTestsUsingProperties {
	
	Faker faker;
	User userPayLoad;
	public Logger logger;
	@BeforeClass
	public void setUp()
	{
		faker= new Faker();
		userPayLoad=new User();
		logger=LogManager.getLogger(this.getClass());
		
		
		userPayLoad.setId(faker.idNumber().hashCode());	
		userPayLoad.setUsername(faker.name().username());		
		userPayLoad.setFirstName(faker.name().firstName());	
		userPayLoad.setLastName(faker.name().lastName());
		userPayLoad.setEmail(faker.internet().emailAddress());
		userPayLoad.setPhone(faker.phoneNumber().toString());
	}

	@Test(priority=1)
	public void testPostUser() throws IOException
	{
		logger.info("***Creating User****");
		Response response=UserEndPointsUsingProperties.createUser(userPayLoad);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("***User is Created****");
	}

	@Test(priority = 2)
	public void testDeleteUserByName() throws IOException
	{
		logger.info("***Deleting User Info ****");
		Response response = UserEndPointsUsingProperties.deleteUser(userPayLoad.getUsername());
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("***UserInfo is deleted ****");
	}
}
