package InterviewQuestions;

public class IntervewTheoryQuestions {
	/*
1. How did you trigger ci/cd
CI/CD (Continuous Integration/Continuous Delivery) is the process of automatically building, testing, 
and deploying applications using automation tools.

In the context of Selenium automation:
CI (Continuous Integration): Automated test suites are executed every time code is pushed to the repository.
CD (Continuous Delivery): Tests run after code changes, ensuring that only validated code is deployed to 
production.

To trigger CI/CD:

Set up a CI/CD tool (e.g., Jenkins, GitLab CI, GitHub Actions):
Configure the tool to listen for changes in the source repository.
Create pipelines that automatically execute tests on every commit.
Use Webhooks to trigger builds on every push to the version control system.
Automate test execution by linking the CI pipeline to your test scripts.


what type of report you will get from jenkin:  allure 
=============================================================================================================
2. Difference between Scrum, Kanban, and Agile?
Agile is a software development philosophy that emphasizes iterative delivery, customer collaboration, 
and adaptability to change. Scrum and Kanban are two frameworks that follow Agile principles.
Scrum is a structured Agile framework based on time-boxed iterations called sprints (usually 2–4 weeks). 
It defines roles (Scrum Master, Product Owner, Development Team), events (Sprint Planning, Daily Scrum, 
Sprint Review, Sprint Retrospective), and artifacts (Product Backlog, Sprint Backlog, Increment).
Kanban is a visual workflow management method focused on continuous delivery. Work items are visualized 
on a board (To Do → In Progress → Done), and team limits are set using Work In Progress (WIP) limits to 
improve flow and reduce bottlenecks. It doesn’t prescribe roles or time-boxed iterations.

Summary Table:
Aspect			Agile			Scrum						Kanban
Type			Philosophy		Framework under Agile		Method under Agile
Timeboxing		Not required	Uses Sprints				Continuous flow
Roles			Not defined		Defined roles (PO,SM,Dev)	No specific roles
Planning		Iterative		Sprint-based				Continuous, as needed
Visualization	Optional		Burndown charts, boards		Kanban board with WIP limits

=============================================================================================================
3. Burndown chart?

=============================================================================================================
4. What is the difference between declarative and scripted pipelines?
Declarative Pipeline: Structured and easier to read, uses predefined syntax.
Scripted Pipeline: Uses full Groovy scripting and offers more flexibility but is more complex.

=============================================================================================================
5. How to automatically run the failed scenarios in cucumber?
6. What is the difference between Comparable and Comparator in Java 8?
7. git command for merge and replace
8. Bug life cycle?
9. 
=============================================================================================================
CapGemini:
 
1. Where will you use this and super keyword in your project? and why we are using it? and where we using in selenium?
2. Why main method should be public static void?
3. In api i want to pass 10 client id to retrieve the data and validate it and how can you do that?
4. What is framework? and what is the structure should be? 
5. Tell me some methods in exception class in java?
=============================================================================================================
Mphasis 2nd round: 
 
1. How many browsers you used for automation? 
2. How do you automate broken link?
3. Why do we use POM?
4. What you did in api automation?
5. Why do we need api testing when we already doing the ui testing?
then if it fast and better than ui, then why do we need ui?
so whatever the responses you are getting in api, you can get it the same in UI as well. Then why do we
need api?
what are the advantages and disadvantages in UI automation testing?
6. What is the difference btw regression testing and retesting?
7. If you're doing manual testing and a text box has a default value assigned but it's not visible on the UI,
here's how to debug it?
8. what are the different types of testing you performed?
=============================================================================================================
CTS:
 
1. if you planning to release that time one bug found, and what will you?
2. priority - seveority - who woll decide? you or manager?
3. after production release one bug happened? what will you do?   
4. what is bug life cycle? what is phases and assign?
5. test plan ?
6. test strategy?
7. black box ?
8. stlc phases ?
=============================================================================================================
how do you handle conflict in eclipse?

Defect Lifecycle?
Agile project development.?


<suite name="parallel" parallel="methods" threadcount="5">
 <test name="parallel">
  <classes>
   <class name="sample_test"/>
  </classes>
 </test>
</suite>

public class sample_test{
@Test
public void method1(){
}
@Test
public void method2(){
}
@Test
public void method3(){
}
}


public class ClassA {
WebDriver driver = new ChromeDriver();
public void getTextFrom(){
driver.get("url");
WebElement username= driver.findElement(By.xpath(""));
username.sendKeys("");
WebElement password = driver.findElement(By.xpath(""));
password.sendKeys("");
WebElement loginButton= driver.findElement(By.xpath(""));
loginButton.click();
String parent= driver.getWindowHandle();
Set<String> multiple =driver.getWindowHandlws();
for(String single: multiple){
if(!single.equalsTo(parent){
driver.switchTo.window();
String textBox=driver.findElement(By.xpath(""));
System.out.println(textBox.getText());
}
}
}
}



































	 */

}
