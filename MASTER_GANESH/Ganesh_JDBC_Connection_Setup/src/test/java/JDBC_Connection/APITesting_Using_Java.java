package JDBC_Connection;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLPermission;

import org.testng.annotations.Test;

public class APITesting_Using_Java {
	
	@Test
	private void get() throws IOException {
		URL url = new URL("https://reqres.in/api/users?page=2");
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
//        httpURLConnection.setRequestMethod("HEAD");
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();

        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        System.out.println("responseCode "+responseCode);
        System.out.println("responseMessage "+responseMessage);
        
	}

@Test
	private void getResponse() throws IOException {
	    URL url = new URL("https://reqres.in/api/users?page=2");
	    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
	    httpURLConnection.setRequestMethod("GET");
	    httpURLConnection.connect();

	    int responseCode = httpURLConnection.getResponseCode();
	    String responseMessage = httpURLConnection.getResponseMessage();
	    InputStream inputStream = httpURLConnection.getInputStream();
	    InputStreamReader inputReader = new InputStreamReader(inputStream);
	    System.out.println("Response Code: " + responseCode);
	    System.out.println("Response Message: " + responseMessage);
	    System.out.println("Response : " + HttpURLConnection.HTTP_OK);
	   
	    if (responseCode == HttpURLConnection.HTTP_OK) {
	    	BufferedReader in = new BufferedReader(inputReader);
	    	StringBuilder responseBody = new StringBuilder();
	        String inputLine;

	        while ((inputLine = in.readLine()) != null) {
	            responseBody.append(inputLine);
	        }
	        in.close();

	        System.out.println("Response Body: " + responseBody.toString());
	    } else {
	        System.out.println("Failed to fetch data. HTTP response code: " + responseCode);
	    }
	    
	}

	
}
