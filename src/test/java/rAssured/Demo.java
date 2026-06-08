package rAssured;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class Demo {
	
	String id;
	@Test (priority=1)
	
	
	void getUser()
	{
		given()
//		.auth().basic("x-api-key", "reqres_2a4608563cf84c0f9620b5c3fa1e9bcc")
//		.queryParam("x-api-key", "reqres_2a4608563cf84c0f9620b5c3fa1e9bcc")
		
		.when()
		   .get("https://gorest.co.in/public/v2/users")
		.then()
		   .statusCode(200)
		   .log().all();
		
	}
	
	@Test(priority=2)
	void createUser()
	{
		HashMap<String,String> data = new HashMap<>();
		data.put("name", "Navi");
		data.put("email", "navi.kumar@xample.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		id =given()
		   .contentType("application/json")
		   .header("Authorization","Bearer b92cf52e297c425805e5d9d7b23dbd42857a3eeb84faca6df76a1a2442dab0dc")
		   .body(data)
		
		.when()
		   .post("https://gorest.co.in/public/v2/users")
		   .jsonPath().getString("id");
		
//		.then()
//		   .statusCode(201)
//		   .log().all()
		;
	}
	
	@Test(priority=3,dependsOnMethods="createUser")
	void updateUser()
	{
		HashMap<String,String> data = new HashMap<>();
		data.put("name", "Hamsa");
		data.put("email", "hamsa@xample.com");
		data.put("gender", "male");
		data.put("status", "active");
		
		given()
		   .contentType("application/json")
		   .header("Authorization","Bearer b92cf52e297c425805e5d9d7b23dbd42857a3eeb84faca6df76a1a2442dab0dc")
		   .body(data)
		
		.when()
		   .put("https://gorest.co.in/public/v2/users/"+id)
		.then()
		    .statusCode(200)
		    .log().all();
		
	}
	
	@Test(priority=4)
	void delete()
	{
		given()
		   .contentType("application/json")
		   .header("Authorization","Bearer b92cf52e297c425805e5d9d7b23dbd42857a3eeb84faca6df76a1a2442dab0dc")
		   
		
		.when()
		   .put("https://gorest.co.in/public/v2/users/"+id)
		.then()
		    .statusCode(200)
		    .log().all();
	}


}
