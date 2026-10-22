package Execution;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

public class API_Testing_Using_Java {
	
	@Test
	private void test1() throws URISyntaxException {
		 try {
	           
//	            URL url = new URL("https://coderbyte.com/api/challenges/json/rest-get-simple");
	            URI uri = new URI("https://coderbyte.com/api/challenges/json/rest-get-simple");
	            URL url2 = uri.toURL();
	             
	            HttpURLConnection connection = (HttpURLConnection) url2.openConnection();
	            connection.setRequestMethod("GET");


	         
	            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));  

	            StringBuilder response = new StringBuilder();
	            String line;
	            while ((line = reader.readLine()) != null) {
	                response.append(line);
	            }
	            reader.close();

	            String jsonString = response.toString();
	            
	            System.out.println("jsonString "+jsonString);
	            
	            io.restassured.path.json.JsonPath js = new io.restassured.path.json.JsonPath(jsonString);
	            
	            String hobbie = js.getString("hobbies[1]");
	            
	            System.out.println("hobbie  "+hobbie);
	           
//	            List<String> hobbies = Arrays.asList(jsonString.split(",")); 
//	            System.out.println(hobbies.toString().replace("[", "").replace("]", ""));

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	
	@Test
	private void teste() {
		System.out.println("hihi");

	}


}
