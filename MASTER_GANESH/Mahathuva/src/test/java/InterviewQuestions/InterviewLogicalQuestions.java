package InterviewQuestions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class InterviewLogicalQuestions {
	
public void zerosShouldComeFirstFromTheGivenString() {						// 1
String str = "32400121200"; // Output: 00003241212
String result = "";
for (int i = 0; i < str.length(); i++) {
char c = str.charAt(i);
if (c == '0') {
result = c + result;  
} 
else {
result = result + c;  
}
}
System.out.println(result); 
}
//===============================================================================
@Test
public void sortInAscendingOrderOfTheGivenString() {						// 2
String str = "32400121200"; // Output: 00001122234
char[] c=str.toCharArray();
for(int i=0; i<c.length; i++) {
for(int j=i+1; j<c.length; j++) {
if(c[i]>c[j]) {
char temp=c[i];
c[i]=c[j];
c[j]=temp;
}
}
}
System.out.println(new String(c));
}
//===============================================================================
	@Test
public void numbersFirstThenWord() { 						// 3
String str = "3240java0121200"; // Expected Output: 32400121200java
String digits = "";
String letters = "";
for (int i = 0; i < str.length(); i++) {
char c = str.charAt(i);
if (Character.isDigit(c)) {
digits += c; // digits=digits+c;
} 
else {
letters += c; //letters=letters+c;
}
}
String result = digits + letters;
System.out.println(result); 
}
//===============================================================================
	
@Test
private void printTheSpecificWordFromTheGivenString() {						// 4
String given = "BIG BANG BIG BANG BACK SIT"; //output  "BACK SIT"
String[] split = given.split(" ");
Map<String, Integer> map= new LinkedHashMap<>();
for (String s : split) {
if(map.containsKey(s)) {
Integer integer = map.get(s);
map.put(s, integer+1);
}
else {
map.put(s, 1);
}
}
//	      System.out.println(map);
StringBuilder builder = new StringBuilder();
Set<Entry<String, Integer>> entrySet = map.entrySet();
for (Entry<String, Integer> entry : entrySet) {
Integer value = entry.getValue();
if(value==1) {
builder.append(entry.getKey()).append(" ");
}
}
System.out.println("  builder  "+ builder);
}
//===============================================================================	
	
//	input is : [0, -1, 5, 0, 7, 8, 0, 0, 9, 0]
//	Output should be : [-1, 5, 7, 8, 9, 0, 0, 0, 0, 0]
@Test
//public void zerosShouldComesLastFromTheGivenArray() {						// 5 - code need to workout
//int[] a= {0, -1, 5, 0, 7, 8, 0, 0, 9, 0};
//int[] b= new int[a.length];
//int c=0;
//for(int i=0; i<a.length; i++) {
//if(i==0) {	
//c=c+a[i];
//}
//else {
//c=a[i]+c;	
//}
//}
//System.out.println(Arrays.toString(b));
//}
//===============================================================================
/*
String strval = "20Maha546sri"
 
Output :
String strval1 = "Mahasri"
String strval2 = "20546"
*/
public void splitTheNameAndNumbers() {						// 6
String str = "20Maha546sri";
StringBuilder letters = new StringBuilder();
StringBuilder digits = new StringBuilder();

for (int i = 0; i < str.length(); i++) {
char c = str.charAt(i);
if (Character.isDigit(c)) {
digits.append(c);
} else if (Character.isLetter(c)) {
letters.append(c);
}
}

String strval1 = letters.toString();  // Mahasri
String strval2 = digits.toString();   // 20546

System.out.println("String strval1 = " + strval1);
System.out.println("String strval2 = " + strval2);
}

//another method
public void m(){
String strval = "20Maha546sri";
String strval1 = "";
String strval2 = "";
for(int i=0; i<strval.length(); i++){
char c=strval.charAt(i);
if(Character.isDigit(c)){
strval1=strval1+c;
}
else{
strval2=strval2+c;
}
}
System.out.println(strval1);
System.out.println(strval2);
}
//===============================================================================
//String a[]={"7sad9","hgds99","hfd78"}

//Find the sum of the integers?
//o/p: 79+99+78=256
@Test
public void findTheSumOfTheIntegers() {						// 7
String[] a = {"7sad9","hgds99","hfd78"};
int sum=0;
for(int i=0; i<a.length; i++) {
String result="";
for(int j=0; j<a[i].length(); j++) {
char c= a[i].charAt(j);
if(Character.isDigit(c)) {
result = result+c;	
}
}
if(!result.isEmpty()) {
sum=sum+Integer.parseInt(result);
}
}
System.out.println(sum);
}
//===============================================================================
//I want the output as only years.
@Test
public void getOnlyYears() {
String[] num= {"06-2023", "07-2023", "08-2023", "09-2023", "10-2023", "11-2023", "12-2023", "01-2024", "02-2024", "03-2024", "04-2024", "05-2024"};
String result="";
for(int i=0; i<num.length; i++){
String val = String.valueOf(num[i]);  
String year= val.length()>4? val.substring(val.length()-4): val;
result=result+year+", ";
}
System.out.println(result); 	
}
//===============================================================================
//input is = int[] {5,6,7,8,9};
//1st op:{6,7,8,9,5}
//2nd op:{7,8,9,5,6}
@Test
public void leftRotate() {
int[] num= {5,6,7,8,9};	
for(int i=1; i<num.length; i++) {
System.out.print(num[i]+", ");	
}
System.out.println(num[0]);
for(int i=2; i<num.length; i++) {
	System.out.print(num[i]+", ");
}
System.out.println(num[0]+", "+num[1]);
}
//===============================================================================
//Replace the last character of the first name with the first character of the last name
//Replace the first character of the last name with the last character of the first name
//dont hardcode the value
@Test
public void replacethe() {
String name ="Java Selenium";
String[] s =name.split(" ");
String first_name = s[0];
String last_name = s[1];
char lastCharFirstName = first_name.charAt(first_name.length()-1);
char firstCharLastName  = last_name.charAt(0);
String swapFirstName = first_name.substring(0,first_name.length()-1)+firstCharLastName;
String swapLastName = lastCharFirstName+last_name.substring(1);
System.out.println(swapFirstName);
System.out.println(swapLastName);
}
//===============================================================================



































}






