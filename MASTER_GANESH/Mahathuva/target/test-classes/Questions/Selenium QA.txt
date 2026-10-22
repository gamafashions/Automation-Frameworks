package Questions;

public class SeleniumQuestions {
/*
	 
1. What are different types of locators in Selenium?
Locators is used to identify the webElement. There are 8 locators.
  1. id
  2. name
  3. className
  4. xpath
  5. cssSelector
  6. linkText
  7. partialLinkText
  8. tagName
  
  xpath:
  1. absolute xpath - root node (from the root of html) 
  2. relative xpath - current node
  
  relative xpath:
  1. normal xpath
  2. xpath axes
  
   
  normal xpath: 10 types
  
  1.  using tagname = //tagname[@attname='attvalue']  
  2.  using* instead of tagname = //*[@attname='attvalue'] //* means all
  3.  contains with text = //tagname[contains(text(),'attvalue')] 
  4.  text without contains = //tagname[text()='attvalue'] 
  5.  add 2 attributes in same tagname = //tagname[@attname1='attvalue1'][@attname2='attvalue2'] 
  6.  or operator = //tagname[@attname1='attvalue1'or@attname2='attvalue2'] 
  7.  and opearator = //tagname[@attname1='attvalue1'and@attname2='attvalue2'] 
  8.  index = (//tagname[contains(@attname,'attvalue')])[index] 
  9.  starts-with = //tagname[starts-with(@attname,'attvalue')] 
  10. ends-with = //tagname[ends-with(@attname,'attvalue')] 
  
  cssSelector: 9 types
  1. id = tagname#idvalue 
  2. classname = tagname.classvalue 
  3. tagname.classvalue.classvalue.classvalue 
  4. tagname[attname='attvalue'] 
  5. contains = tagname[attname*='attvalue'] 
  6. startsWith = tagname[attname^='attvalue'] 
  7. endsWith = tagname[attname$='attvalue'] 
  8. tagname#idvalue[attname='attvalue'] 
  9. tagname.classvalue[attname='attvalue']
  
   vi) add 2 attributes = tagname[attributename,'attributevalue'][attributename,'attributevalue']  
   vii) add 2 attributes with id = tagname#attributevalue[attributename,'attributevalue'] 
   vii) add 2 attributes with class = tagname.attributevalue[attributename,'attributevalue'] 
  
  tagName:
 <table> 
  <thead> 
    <tr> 
      <th> 
  <tbody> 
    <tr> 
      <td>

//=============================================================================================================

2. How do you handle dynamic elements?

//=============================================================================================================
 
3. Difference between findElement and findElements?

findElement - to find a single element, whereas 
findElements to find a multiple elements.

findElement - we can use findElement for multiple locators, but it will fetch the 1st element (only). whereas
findElements - we can use findElements for single element also.

findElement - for invalid locator, it will throws "No Such Element" exception  
findElements - for invalid locator, it will not throw any exception, but will throw an empty list

findElement - return type is webElement 
findElements - return type is List<WebElement>, bcz may be the possibilities for duplication  

//=============================================================================================================

4. Difference between implicit, explicit, and fluent wait?


5. What is StaleElementReferenceException?

6. How to handle JavaScript alert?

7. How to perform mouse hover?

8. How to handle multiple windows?

9. What is Page Object Model?

10. How to take screenshot?

11. How to handle hidden dropdown?

12. How to handle AJAX elements?

13. How to switch to frame?

14. How to scroll to element?

15. How to use headless browser?

16. How to upload a file?

17. How to download a file?

18. What is FluentWait?

19. How to run tests in parallel?

20. Difference between close() and quit()?

21. What is @FindBy?

22. What is PageFactory?

23. How to avoid code duplication?

24. How to handle test dependencies?

25. What is SoftAssert?

26. Selenium WebDriver architecture?

27. Difference between WebDriver and RemoteWebDriver?

28. Navigation commands?

29. Common WebElement methods?

30. How to handle CAPTCHA?

31. Synchronization in cross-browser testing?

32. How to log test steps?

33. How to re-run failed tests?

34. Purpose of ITestListener?

35. What is Selenium Grid?

36. File upload using Robot class?

37. How to simulate keyboard shortcuts?

38. Limitations of Selenium?
Can’t handle CAPTCHA
No built-in reporting
Limited to web apps

39. How to test on different browsers?

40. How to integrate with Jenkins?


	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 */

}
