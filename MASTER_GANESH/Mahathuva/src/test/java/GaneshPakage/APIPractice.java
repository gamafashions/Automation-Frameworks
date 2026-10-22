package GaneshPakage;
import java.util.LinkedHashMap;
import java.util.Map;
import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import net.bytebuddy.NamingStrategy.Suffixing.BaseNameResolver.ForGivenType;

public class APIPractice {
	 
	
	 
		
		/**
		 * What is RequestSpecification? REST Assured is a popular Java library for
		 * testing REST APIs, RequestSpecification is an Interface available in REST
		 * Assured library having methods for making HTTP requests
		 */
	 
		/*
		 * Requirements Request
		 *
		 * 1.URL          - no method
		 * 2.HTTP Methods - log().all().post(),put(),get(),delete(),patch()
		 * 3.Content-Type - contentType()
		 * 4.Requestbody  - body()
		 * 5.Headers -    - header(),headers()
		 * 6.Params       - pathParam(),queryParam()
		 * 7.Authorization - auth()
		 *
		 *
		 */
		
		
		/*
		 * Response
		 *
		 * 1.Statuscode       - getStatusCode()
		 * 2.Statusline       - getstatusline()
		 * 3.Responsetime     - getTime()
		 * 4.Responsebody     - getBody()
		 * 5.Responseheader   - getHeader(),getHeaders()
		 * 6.Contenttype      - getContenttype()
		 * 7.Authorization    - getAuth()
		 * 8.Cookies          - getCookie(),getCookie()
		 * 9.SessionId        - getSessionId()
		 *
		 */
	 
		/**
		 * curl -X 'GET' \ 'https://reqres.in/api/users'
		 * \ -H 'accept: application/json'
		 */
		
		/*
		 * 1.Initialization
		 * 2.baseURI
		 * 3.basePath
		 * 4.header
		 * 5.queryparams
		 * 6.body
		 * 6.auth
		 * 7.methods
		 *
		 */
	 
	 
	 
		private void get() {
			
			RestAssured.baseURI = "https://reqres.in/"; // https://reqres.in/api/users
			RestAssured.basePath = "api/users";			
			// Initialize Rest Assured
			RequestSpecification request = RestAssured.given();// upcasting

			
//			RestAssured.baseURI = "https://reqres.in/api/users";
			
			Map<String,Object>map = new LinkedHashMap();
			map.put("accept", "application/json");
			map.put("content-type", "application/json");
			
//			request.header("accept", "application/json")
			Response response = request.headers(map)
//					.log().all().get();
					
			.log().all().get("https://reqres.in/api/users");
			
			int statusCode = response.getStatusCode();
			System.out.println("statusCode "+statusCode);
			
			String statusLine = response.getStatusLine();
			System.out.println("statusLine "+statusLine);
			
			String sessionId = response.getSessionId();
			System.out.println("sessionId "+sessionId);
			
			String contentType = response.getContentType();
			System.out.println("contentType "+contentType);
			
			long time = response.getTime();
			System.out.println("time "+time);
			
			System.out.println("========================");
			Headers headers = response.getHeaders();
			System.out.println("headers "+headers);
			System.out.println("========================");
			
			String prettyStringBody = response.getBody().asPrettyString();
			System.out.println("prettyStringBody "+prettyStringBody);
			
			//Validating response body
//	        System.out.println("============================Response Validation =============");
//			Root root = response.as(Root.class);
//		
//		int page = root.getPage();
//		System.out.println("page "+page);
//		
//		int per_page = root.getPer_page();
//		System.out.println("per_page "+per_page);
//		
//		ArrayList<Datum> data = root.getData();
//		
//		String firstEmail = data.get(0).getEmail();
//		System.out.println("First Email "+firstEmail);
//		
//		for (int i = 0; i < data.size(); i++) {
//			int id = data.get(i).getId();
//			if(id==3) {
//				String first_name = data.get(i).getFirst_name();
//				System.out.println("Id 1_first_name "+first_name);
//			}
//		}
		
	 
	 
		}
		
		public static void main(String[] args) {
			APIPractice t = new APIPractice();
			t.get();
		}
		
		
	 
	}
	 
	 


