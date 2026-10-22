package APIProject;

public class APISummary {
	 
/**
* Making Request
*
* 1.HTTP/HTTPS methods **
* 2.URL  **
* 3.Accept/Content-type : application/json
* 4.Header - key:value (Accept/Content-type : application/json)
* 5.Request body - POST,PUT,PATCH (Rarely need(95% no need) based on the API design)
* 6.Params - path/query param
*   path : /mobile
*   query:?samsung=a30&ram=4gb&rom=256gb
* 7.Authorization
* 8.Cookies
*
*/
		
		
/**
* Response
*
*  1.Response code/ status code **
*  2.status line : OK  **
*  3.Response time  **
*  4.content-type : application/json **
*  5.Response body  **
*  6.Response header (Authorization)
*  7.Response cookies
*  
*/
		
/**
* CRUD operations:
* create   - POST
* retrieve  - GET
* update   - PUT/PATCH
* delete   - DELETE
*
*/
		
/**
*  Head     - to check only the available header (No response body)
*  Options  - to check only the available request methods (No response body)
*/
		
/**
* URI - URL+URN
* URI- uniformed resource identifier
* URL- uniformed resource locator
* URN- uniformed resource number
*/
		
/**
* Authentication vs Authorization
*
* Authentication is the process of verifying the identity of a user.
* Authorization is the process of verifying the permissions of an authenticated user.
*
*/
		
/**
* Authorization (security & Privilege (Access Restricted))
*
* 1. No Auth
* 2. Basic Auth **
* 3. Bearer Token Auth **
* 4. O Auth 2 (2 Factor)
* 5. O Auth 1
* 6. JWT (Json web Token ) Auth
* 7. API Key Auth
*/
		
		
/**
*
* Bearer Token :Bearer fgchjkl;i9876r5e467890iougfsre45trdgfcdsdrtyuiojkhvhcde54trdgfc
* JWT Token :fgchjkl;i9876r5e467890iougfsre45trdgfcdsdrtyuiojkhvhcde54trdgfc
*/
		
/**
* Request body mandatory
*
* POST
* PUT
* PATCH
*/
		
		
/**
* Response body mandatory
*
* POST
* GET
* PUT
*/
		
/**
* No Request body
*
* GET
* DELETE
*/
		
/**
* No Response body
*
* DELETE
* PATCH
*/
		
		
/**
* What is Idempotent?
	 
No matter how many times you make the same request, the result stays the same.
	         
-- same request | multiple times | same result --
	         
Idempotent HTTP Methods:
	 
Idempotent Method
GET	        Doesn’t change data
PUT	        Replaces resource — same data, same result
DELETE	    Once deleted, further deletes do nothing
HEAD	    Just fetches headers
OPTIONS	    Just checks allowed methods
	 
*/
		
/**
* Not Idempotent Methods:
*
POST	Creates a new resource each time — multiple posts = duplicates
PATCH	Not always idempotent — it partially updates, so effect may change every time
*/
		
/**
* Web Services
*
* Widely used webservies:
*
* 1. Rest webservices / Restful webservices - 60%  - stateless (no session memory on server)
* 2. Soap webservices                       - 20%  - stateful (session memory on server)
*/
		
/**
* All webservices are API
* but All API are not webservices
*/
		
/**
REST is an architectural style that uses the HTTP protocol to build web services, called RESTful web services.
SOAP is a protocol (not an architectural style) used to build web services, called SOAP web services.
*/


/*  
Feature			REST								SOAP
Type			Architectural Style					Protocol
Data Format		JSON, XML, HTML, plain text			Only XML
Protocol Used	Uses HTTP (mostly)					Can use HTTP, SMTP, TCP, etc.
Methods	Uses 	standard HTTP methods: 				Uses its own methods via XML (SOAP envelope)
				GET, POST, PUT, DELETE	
Lightweight?	Yes – less bandwidth, faster		No – heavier, more complex
Security	HTTPS, OAuth, etc. (customizable)		Built-in WS-Security (stronger security model)
Standard Rules	Flexible, no strict rules			Strictly defined standards (WSDL, XSD)
Testing Ease	Easier to test w/tools like Postman	Needs SOAP-specific tools (e.g., SOAP UI)
Mobile Friendly	Yes – lightweight & fast			Not ideal for mobile
Stateless?	Yes (by default)						Not necessarily (can maintain session)
 
 	
		

HTTP Method Used in SOAP Web Services:
SOAP typically uses the POST method to send requests.
	 
Why POST?
SOAP messages are sent in an XML format inside the body of the HTTP request.
	 
POST is the most suitable method for sending data in the body, especially when the request is complex
(like SOAP envelopes).
	 
Even for reading data (like a GET in REST), SOAP will still use POST, because the request body carries 
the XML.

		
		
/**
* Key Points:
Method: Always POST
	 
Content-Type: text/xml
	 
Payload: SOAP XML envelope
*/
		
	/*	
src/main/java
	├── utilities          // Reusable utility classes (ConfigReader, Logger, APIUtils)
	├── listeners          // TestNG Listeners, RetryAnalyzer
	├── builders           // Request Payload builders and response payloads
	├── managers           // APIManager, DriverManager
	├── tests                 // Actual Test Classes organized by modules (e.g., UserTests, ProductTests)
    ├── dataProviders         // DataProviders for parameterized testing
    └── base                  // Base Test Class (for setting up and tearing down common configurations)
	└── reports
    	├── extent         // ExtentReport setup
    	└── logs           // Log files

src/main/resources
    ├── properties            // Config files (e.g., application.properties: Base URL, API Keys, Timeout settings)
    └── yaml                  // Test Data (Environments, User Roles, or other structured test data)

src/test/java
    ├── runners               // TestNG XML Runners (e.g., groups like smoke, regression)
    

src/test/resources
    ├── schemas               // JSON Schema files for response validation
    ├── payloads              // Sample Request Payloads (if you want to store external payloads)
    └── testData              // External test data files (CSV, Excel, JSON)

	*/	

}
