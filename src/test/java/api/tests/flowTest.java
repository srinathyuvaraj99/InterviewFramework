package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endPoints.EndPoints;
import api.payloads.ActivityData;
import io.restassured.response.Response;

public class flowTest {
	Faker faker = new Faker();
	ActivityData data = new ActivityData();
	EndPoints endPoint = new EndPoints();
	@BeforeClass
	public void setupData()
	{
		int id = Integer.parseInt(faker.number().digits(2));
		data.setId(id);
		data.setDueDate("2026-06-04T16:47:58.135Z");
		data.setCompleted(faker.bool().bool());
		data.setTitle("Activity"+faker.number());
		/*data.setId(1);
		data.setDueDate("2026-06-04T16:47:58.135Z");
		data.setCompleted(faker.bool().bool());
		data.setTitle("Activity"+faker.number());*/
		
	}
	
	@Test(priority=1,groups="creation")
	public void testCreateActivity()
	{
		Response res = endPoint.postActivity(data);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	@Test(priority=2,groups="update")
	
	public void testPutActivity()
	{
		data.setTitle("UpdatedTitle");
		Response res = endPoint.putActivity(data,data.getId());
		res.then().log().all();
		Assert.assertEquals(res.jsonPath().getString("title"),"UpdatedTitle");
	}
	
	@Test(priority=3,groups="fetch")
	public void testGetActivity()
	{
		Response res = endPoint.getActivity(30);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority=4,groups="delete")
	public void testDeleteActivity()
	{
		Response res = endPoint.deleteActivity(30);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	

}
