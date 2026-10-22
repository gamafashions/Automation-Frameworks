package GaneshPakage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ImplementationClass {
	
@Test
	public void getUsers() {
		RestAssured.baseURI  = "https://reqres.in/api/users";
		RequestSpecification rc=RestAssured.given();
		Map<String, String> map = new LinkedHashMap();
		map.put("accept", "application/json");
		rc.headers(map);
		Response res = rc.get();
		
		System.out.println("Response Code : "+res.getStatusCode());
		System.out.println("Response Line : "+res.getStatusLine());
		System.out.println("Response Time : "+res.getTime());
		System.out.println("Session ID : "+res.getSessionId());
		System.out.println("Cookies : "+res.getCookies());
		System.out.println("Content Type : "+res.getContentType());
		System.out.println("Age Header : "+res.getHeader("age"));
		System.out.println("==========================================================================");
		System.out.println("Response Headers : "+res.getHeaders());
		System.out.println("==========================================================================");
		System.out.println("Response Body Pretty : "+res.getBody().asPrettyString());
		
		RootClass root = res.as(RootClass.class);
		ArrayList<Data> data = root.getData();
		for(int i=0; i<data.size(); i++) {
			int id = data.get(i).getId();
			if(id==5) {
				System.out.println("Email : "+data.get(i).getEmail());
			}
		}
	}

@Test
public void getResource() {
	RestAssured.baseURI="https://reqres.in/api/unknown";
	RequestSpecification ra = RestAssured.given();
	Map<String, Object> map = new LinkedHashMap();
	map.put("accept", "application/json");
	ra.headers(map);
	Response respond = ra.get();
	
//	System.out.println("Status Code : "+respond.getStatusCode());
//	System.out.println("Statuc Line : "+respond.getStatusLine());
//	System.out.println("Response Time : "+respond.getTime());
//	System.out.println("Session ID : "+respond.sessionId());
//	System.out.println("Headers : "+respond.getHeaders());
//	System.out.println("Response Body : "+respond.getBody().asPrettyString());
	
	RootForResource root = respond.as(RootForResource.class);
	ArrayList<DataForResource> data = root.getData();
	for(int i=0; i<data.size();i++) {
		String color = data.get(i).getColor();
		if(color.equals("#7BC4C4")) {
		System.out.println("Pantone Value : "+data.get(i).getPantone_Value());	
		System.out.println("Name : "+data.get(i).getName());	
		}
	}
}






























}
