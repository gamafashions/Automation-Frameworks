package JsonPlaceHolder_API;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ImplementationClass {
	
	@Test
	public void getUsersMethod() {
		RestAssured.baseURI="https://jsonplaceholder.typicode.com/users";
		RequestSpecification rs = RestAssured.given();
		Map<String, Object> map=new LinkedHashMap<>();
		map.put("accept", "application/json");
		rs.headers(map);
		Response response = rs.get();
		
		
		System.out.println("Status Code : "+response.getStatusCode());
		System.out.println("Status Line : "+response.getStatusLine());
		System.out.println("Respose Time : "+response.getTime());
		System.out.println("==========================================================");
		System.out.println("Headers : "+response.getHeaders());
		System.out.println("==========================================================");
		System.out.println("Session ID : "+response.sessionId());
		System.out.println("Cookies : "+response.cookies());
		System.out.println("Response Body : "+response.getBody().asPrettyString());
		
		List<Root> root = response.as(List.class);
		for(Root each:root) {
			int id = each.getId();
		
		
		Company company = each.getCompany();
		if(company.getName().equals("Romaguera-Crona")) {
			String catchPhrase = company.getCatchPhrase();
			System.out.println("Catch Phrase : "+catchPhrase);
		}
		
		if(each.getId()==6) {
			Geo geo = each.getAddress().getGeo();
			System.out.println("Geo : "+geo);
		}
		}
		
	}

}
