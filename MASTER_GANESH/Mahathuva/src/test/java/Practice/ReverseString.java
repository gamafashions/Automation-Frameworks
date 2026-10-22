package Practice;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

import org.testng.annotations.Test;

public class ReverseString {

//1. reverse the string
@Test	
public void reverseTheString() {
String name = "java";
String result="";
for(int i=name.length()-1; i>=0; i--) {
	char c=name.charAt(i);
	result = result+c;
}
System.out.println("Reverse the String : "+result);
}
//=========================================================================================================
//2. reverse the sentence
@Test
public void reverseTheSentence() {
String name ="Java is a language";
String result="";
for(int i=name.length()-1; i>=0; i--) {
	char c=name.charAt(i);
	result=result+c;
}
System.out.println("Reverse the Sentence : "+result);
}
//=========================================================================================================
//3. reverse the sentence without changing the order
@Test
public void reverseTheStringWithoutChangingTheOrder() {
String name="Java is a language";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length;i++) {
for(int j=s[i].length()-1; j>=0; j--) {
	char c=s[i].charAt(j);
	result = result+c;
}
result = result+" ";
}
System.out.println(result);
}
//=========================================================================================================
//4. reverse the specific word from the given string
@Test
public void reverseTheSpecificWord() {
String name="Java is a programming language";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length;i++) {
if(s[i].equals("programming")) {
for(int j=s[i].length()-1; j>=0; j--) {
char c =s[i].charAt(j);
result=result+c;
}
result=result+" ";
}
else {
result=result+s[i]+" ";	
}
}
System.out.println(result);
}
//=========================================================================================================
//5. reverse the alternative word from given string 
@Test
public void reverseTheAlternativeString() {
String name = "Java is a programming language";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
if(i%2!=0) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);
result=result+c;
}
result = result+" ";
}
else {
result=result+s[i]+" ";	
}
}
System.out.println(result);
}
//=========================================================================================================
//6. reverse the alternative word from given string - even num
@Test
public void reverseTheStringEvenNumber() {
String name = "Java is a programming language";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
if(i%2==0) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);
result=result+c;
}
result=result+" ";
}
else {
result=result+s[i]+" ";	
}
}
System.out.println(result);
}
//=========================================================================================================
//7. occurrence of the each character
@Test
public void findTheOccurenceOfEachCharacter() {
String name = "Selenium";
Map<Character, Integer> map = new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c=name.charAt(i);
if(map.containsKey(c)) {
Integer inte= map.get(c);
map.put(c, inte+1);
}
else {
map.put(c, 1);	
}
}
System.out.println(map);
}
//=========================================================================================================
//8. Swapping the given string
@Test
public void swapTheGivenString() {
String name="Java Selenium";	
String result="";
String[] s=name.split(" ");
for(int i=s.length-1; i>=0; i--) {
result=result+s[i]+" ";
}
System.out.println(result);
}
//=========================================================================================================
//9. get the first occurrence of the character
@Test
public void firstOccurrenceOfTheCharacter() {
String name="selestia";
Map<Character, Integer> map=new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c=name.charAt(i);
if(map.containsKey(c)) {
Integer in = map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
Set<Entry<Character, Integer>> set = map.entrySet();	
for(Entry<Character, Integer> s:set) {
if(s.getValue()==1) {
System.out.println(s.getKey()+" = "+s.getValue());
break;
}
}
}
//=========================================================================================================
//10. max occurrence of the character
@Test
public void maxOccurrenceOfTheCharacter() {
String name = "Malayalam";
Map<Character, Integer> map=new LinkedHashMap<>();
for(int i=0; i<name.length()-1; i++) {
char c =name.charAt(i);	
if(map.containsKey(c)) {
Integer in=map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
Integer values=Collections.max(map.values());
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
Integer val=s.getValue();
if(val==values) {
System.out.println(s.getKey()+" = "+s.getValue());	
}
}
}
//=========================================================================================================
//11. min occurrence of the character
@Test
public void minOccurrenceOfTheCharacter() {
String name="Malayalam";
Map<Character, Integer> map=new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c= name.charAt(i);
if(map.containsKey(c)) {
Integer inte=map.get(c);
map.put(c, inte+1);
}
else {
map.put(c, 1);	
}
}
Integer min=Collections.min(map.values());
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
Integer value=s.getValue();
if(value==min) {
System.out.println(s.getKey()+" = "+s.getValue());
//break;
}
}
}
//=========================================================================================================
//12. sorting an array in an ascending order
@Test
public void sortAscendingOrderofAnArray() {
int[] a= {4,56,-8,0,1};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(Arrays.toString(a));
}
//=========================================================================================================
//13. sorting an array in descending order
@Test
public void sortingAnArrayInDescendingOrder() {
int[] a= {-8, 5, 0, 9, 12};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]<a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(Arrays.toString(a));
}
//=========================================================================================================
//14. find the max number from the given Array
@Test
public void maxNumFromTheGivenArray() {
int[] a={-8, 5, 0, 9, 12};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[a.length-1]);
}
//=========================================================================================================
//15. find the min number of the given Array
@Test
public void minNumOfTheGivenArray() {
int[] a={-8, 5, 0, 9, 12};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[0]);
}
//=========================================================================================================
//16.  find the 4th max num from the given array
@Test
public void findFourthMxNum() {
int[] a={-8, 5, 0, 9, 12};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[a.length-3]);
}
//=========================================================================================================
//17. find the 2nd min num from the given array
@Test
public void findSecondMinNum() {
int[] a= {-8,5,0,9,12};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[1]);
}
//=========================================================================================================
//18. get common values from the given array
@Test
public void getCommonValuesFromAnArray() {
int[] a= {5,8,0,-1,9};
int[] b= {8,89,5,0,7};
for(int i=0; i<a.length; i++) {
for(int j=0; j<b.length; j++) {
if(a[i]==b[j]) {
System.out.println(a[i]);	
}
}
}
}
//=========================================================================================================
//19. get uncommon values from the given array
@Test
public void getUncommonValuesFromGivenArray() {
int[] a= {5,8,0,-1,9};  // -1,9
int[] b= {8,89,5,0,7};  // 89,7
for(int i=0; i<a.length; i++) {
boolean result = false;
for(int j=0; j<b.length; j++) {
if(a[i]==b[j]) {
result=true;
}
}
if(result==false) {
System.out.println(a[i]);
}
}
for(int i=0; i<b.length; i++) {
boolean result = false;
for(int j=0; j<a.length; j++) {
if(b[i]==a[j]) {
result = true;	
}
}
if(result == false) {
System.out.println(b[i]);
}
}
}
//=========================================================================================================
//20. missing value
@Test
public void missingValue() {
int[] a= {5,6,3,8,9};
int max=10;
for(int i=1; i<=max; i++) {
boolean result=false;
for(int j=0; j<a.length; j++) {
if(i==a[j]) {
result=true;	
}
}
if(result==false) {
System.out.println(i);	
}
}
}
//=========================================================================================================
//21. getVowelsFromTheString
@Test
public void getVowelsFromTheGivenString() {
String name = "Hexaware";
Map<Character, Integer> map = new TreeMap<>();
for(int i=0; i<name.length(); i++) {
char c=name.charAt(i);
if(c=='a'||c=='i'||c=='o'||c=='e'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U') {
if(map.containsKey(c)) {
Integer inte=map.get(c);
map.put(c, inte+1);
}
else {
map.put(c, 1);
}
}
}
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
//System.out.println(s.getKey()+" = "+s.getValue());
	System.out.println(s);
}
}
//===================================
@Test
//1. reverse the string
public void reverseTheStringg() {
String name = "selenium";
String result="";
for(int i=name.length()-1; i>=0; i--) {
char c=name.charAt(i);
result=result+c;
}
System.out.println(result);
}

//2. reverse the sentence
@Test
public void reverseTheSentencee() {
String name="Selenium is an automation tool";
String result="";
for(int i=name.length()-1; i>=0; i--) {
char c= name.charAt(i);
result=result+c;
}
System.out.println(result);
}

//3. reverse the sentence without changing the order
@Test
public void reverseTheSentenceWithoutChangingTheirOrder() {
String name="Selenium is an automation tool";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
for(int j=s[i].length()-1; j>=0; j-- ) {
char c= s[i].charAt(j);
result=result+c;
}
result=result+" ";
}
System.out.println(result);
}

//4. reverse the specific word
@Test
public void reverseTheSpecificWordFromTheGivenString() {
String name="Selenium is an automation tool";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
if(s[i].contains("automation")) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);
result = result+c;
}
result= result+" ";
}
else {
	result=result+s[i]+" ";
}
}
System.out.println(result);
}

//5. swapping the word
@Test
public void swapTheWordFromTheGivenString() {
String name= "Java Selenium";
String result="";
String[] s=name.split(" ");
for(int i=s.length-1; i>=0; i--) {
result=result+s[i]+" ";	
}
System.out.println(result);
}

//6. occurrence of the character
@Test
public void occurrenceOfEachCharacterFromTheGivenString() {
String name="Hexaware";
Map<Character,Integer> map=new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c=name.charAt(i);
if(map.containsKey(c)) {
Integer in = map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
System.out.println(map);
}

//7. find The First Occurrence Of the character 
@Test
public void findTheFirstOccurrenceOfTheCharacter() {
String name = "malayalam";
Map<Character, Integer> map=new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c= name.charAt(i);
if(map.containsKey(c)) {
Integer in = map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character,Integer> s:set) {
if(s.getValue()==1) {
System.out.println(s);
break;
}
}
}

//8. find the maximum occurrence of the character
@Test
public void findTheMaximumOccurrenceOfTheCharacter() {
String name = "Malayalam";
Map<Character, Integer> map = new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c= name.charAt(i);
if(map.containsKey(c)) {
Integer in=map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
Integer max= Collections.max(map.values());
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
Integer value = s.getValue();
if(value==max) {
System.out.println(s.getKey()+" = " +value);	
}
}
}

//9. find the minimum occurrence of the character
@Test
public void findTheMinimumOccurrenceOfTheCharacter() {
String name = "malayalam";
Map<Character, Integer> map= new LinkedHashMap<>();
for(int i=0; i<name.length(); i++) {
char c= name.charAt(i);
if(map.containsKey(c)) {
Integer in=map.get(c);	
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
Integer min = Collections.min(map.values());
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
Integer value = s.getValue();
if(value==min) {
System.out.println(s.getKey()+" = "+value);
}
}
}

//10. reverse the alternative word from the given String
@Test
public void reverseTheAlternativeWordFromTheGivenString() {
String name ="Selenium is an automation tool";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
if(i%2!=0) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);
result=result+c;
}
result =result+ " ";
}
else {
result=result+s[i]+" ";	
}
}
System.out.println(result);
}

//11. reverse the even number from the given string
@Test
public void reverseTheEvenNumberFromTheGivenString() {
String name = "Selenium is an automation tool";	
String result="";
String[] s= name.split(" ");
for(int i=0; i<s.length; i++) {
if(i%2==0) {
for(int j=s[i].length()-1; j>=0; j--) {
char c = s[i].charAt(j);
result = result+c;
}
result = result + " ";
}
else {
result=result+s[i]+" ";	
}
}
System.out.println(result);
}

//12. ascending sort order
@Test
public void sortAscendingOrderGivenArray() {
int[] num = {5,6,-1,9,0};	
int temp=0;
for(int i=0; i<num.length; i++) {
for(int j=i+1; j<num.length;j++) {
if(num[i]>num[j]) {
temp=num[i];
num[i]=num[j];
num[j]= temp;
}
}
System.out.println(num[i]);
}
}

//13. descending order of the given array
@Test
public void sortDescendingOrderofTheGivenArray() {
int[] a= {9,-1,0,8,6};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]<a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
System.out.println(a[i]);
}
}

//14. find the maximum number
@Test
public void findTheMaximumNumberFromTheGivenArray() {
int[] a= {5,9,8,56,2};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[a.length-1]);
}

//15. find the minimum number
@Test
public void findTheMinimumNumberFromTheGivenArray() {
int[] a= {5,9,8,56,2};
int temp=0; 
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]= temp;
}
}
}
System.out.println(a[0]);
}

//16. find the 4th max num
@Test
public void findTheFourthMaximumNumberFromTheGivenArray() {
int[] a= {5,9,8,56,2};	
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[a.length-4]);
}

//17. find the 2nd min num
@Test
public void findTheSecondMinimumNumberFromTheGivenArray() {
int[] a= {5,9,8,5,2,0};
int temp=0;
for(int i=0; i<a.length; i++) {
for(int j=i+1; j<a.length; j++) {
if(a[i]>a[j]) {
temp=a[i];
a[i]=a[j];
a[j]=temp;
}
}
}
System.out.println(a[1]);
}

//18. get common values from the given array
@Test
public void getCommonValuesFromTheGivenArray() {
int[] a= {5,6,8,10,9};	
int[] b= {5,9,78,6,0};
for(int i=0; i<a.length; i++) {
for(int j=0; j<b.length; j++) {
if(a[i]==b[j]) {
System.out.println(a[i]);	
}
}
}
}

//19. get uncommon values from the given array
@Test
public void getUncommonValuesFromTheGivenArray() {
int[] a= {5,6,8,10,9};	
int[] b= {5,9,78,6,0};
for(int i=0; i<a.length; i++) {
boolean result=false;	
for(int j=0; j<b.length; j++) {
if(a[i]==b[j]) {
result=true;}
}
if(result==false) {
System.out.println(a[i]);	
}
}
for(int i=0; i<b.length; i++) {
boolean result=false; 
for(int j=0; j<a.length; j++) {
if(b[i]==a[j]) {
result=true;}
}
if(result==false) {
System.out.println(b[i]);
}
}
}

//20.  find the missing value
@Test
public void findTheMissingValue() {
int[] a= {4,6,8,5,2};	
int b=10;
for(int i=1; i<=b; i++) {
boolean result=false;
for(int j=0; j<a.length; j++) {
if(i==a[j]) {
result=true;	
}
}
if(result==false) {
System.out.println(i);
}
}
}

//21. find the vowels from the given string
@Test
public void findVowels() {
String name="Hexaware";
Map<Character, Integer> map= new TreeMap<>();
for(int i=0; i<name.length(); i++) {
char c= name.charAt(i);
if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U') {
if(map.containsKey(c)) {
Integer in = map.get(c);
map.put(c, in+1);
}
else {
map.put(c, 1);	
}
}
}
Set<Entry<Character, Integer>> set=map.entrySet();
for(Entry<Character, Integer> s:set) {
System.out.println(s);	
}
}
//==========================================
//1. reverse the string
@Test
public void reverseTheGivenString() {
String name = "JavaSelenium";
String result="";
for(int i=name.length()-1; i>=0; i--) {
char c=name.charAt(i);
result = result+c;
}
System.out.println(result);
}
//=============================
//2. reverse the sentence
@Test
public void reverseTheGivenSentence() {
String name = "TestNG Cucumber Hybrid Framework";
String result="";
for(int i=name.length()-1; i>=0; i--) {
char c=name.charAt(i);
result=result+c;
}
System.out.println(result);
}
//=============================
//3. reverse the sentence without changing the order
@Test
public void reverseTheGivenSentenceWithoutChangingTheirOrder() {
String name = "TestNG Cucumber Hybrid Framework";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);
result=result+c;
}
result=result+" ";
}
System.out.println(result);
}
//=====================================
//4. reverse the specific word
@Test
public void reverseTheSpecificWordFromTheString() {
String name = "TestNG Cucumber Hybrid Framework";
String result="";
String[] s=name.split(" ");
for(int i=0; i<s.length; i++) {
if(s[i].equals("Hybrid")) {
for(int j=s[i].length()-1; j>=0; j--) {
char c=s[i].charAt(j);	
result= result+c;
}
result=result+" ";
}
else {
	result=result+s[i]+" ";
}
}
System.out.println(result);
}

















}