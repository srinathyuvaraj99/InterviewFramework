package api.endPoints;

import api.payloads.ActivityData;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class EndPoints {
	
	public Response postActivity(ActivityData test)
	{
	Response res = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(test)
			.when()
			.post(Routes.postUrl);
			return res;
	}
	
	public Response getActivity(int id)
	{
		Response res = given()
					.pathParam("id", id)
					.when()
					.get(Routes.getUrl);
		return res;
	}
	
	public Response putActivity(ActivityData test, int id)
	{
	 Response res = given()
			 .pathParam("id", id)
			 .contentType(ContentType.JSON)
			 .accept(ContentType.JSON)
			 .body(test)
			 .when()
			 .put(Routes.putUrl);
	 return res;
	}
	
	public Response deleteActivity(int id)
	{
		Response res = given()
				.pathParam("id", id)
				.when()
				.delete(Routes.deleteUrl);
		return res;
		
	}

}
