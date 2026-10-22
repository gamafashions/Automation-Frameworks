package GaneshPakage;

import java.nio.file.attribute.UserPrincipalNotFoundException;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserProjectAuditLog {
	@Test
	public void getUser() {
	RequestSpecification rs = RestAssured.given();
	Response res =rs.get();
	RootUser root = res.as(RootUser.class);
	User users = root.getUsers();
	Projects proj = root.getProj();
	AuditLog audit = root.getAudit();
	
	if(users.getRoles().equals("tester")) {
		System.out.println("Role is Tester");
	}
	
	
	
	}
	
	@Test
	private void userJunk() {
		
		RootUser rootUser = new RootUser();
		
		if(rootUser.getUsers().getId()==10293) {
			String timeZon = rootUser.getUsers().getProfile().getPref().getTimeZon();
			System.out.println("Timezone for 10293 : "+timeZon);
		}
		

	}

}
