package Mahath_Practice_API;

import java.util.LinkedHashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SignUp {

	@Test
public void signuProcess() {
//	RestAssured.baseURI="https://reqres.in/api/register";
	RestAssured.baseURI="https://reqres.in/signup";
	RequestSpecification rs = RestAssured.given();
	Map<String, Object> map = new LinkedHashMap<>();
	map.put("accept", "application/json");
	map.put("Content-Type", "application/json");
	rs.headers(map);
	Response respond = rs.get();
	System.out.println("Response Code : "+respond.getStatusCode());
	System.out.println("Response Line : "+respond.getStatusLine());
	System.out.println("Response Time : "+respond.getTime());
	System.out.println("Response Headers :"+respond.getHeaders());
	System.out.println("Response Body : "+respond.getBody().asPrettyString());
	
}

}
