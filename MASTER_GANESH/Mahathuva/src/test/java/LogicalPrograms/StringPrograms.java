package LogicalPrograms;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

import org.testng.annotations.Test;

public class StringPrograms {
@Test
public void reverseString() {                // 1
String name = "Mahathuva";
String result = "";
for (int i = name.length() - 1; i >= 0; i--) {
char c = name.charAt(i);
result = result + c;
}
System.out.println(result);
}

//	Output: avuhtahaM
//==============================================

@Test
public void reverseTheStringofSentence() {                // 2
String given = "My Name is Mahathuva";
String result = "";
for (int i = given.length() - 1; i >= 0; i--) {
char c = given.charAt(i);
result = result + c;
}
System.out.println(result);
}
//Output: avuhtahaM si emaN yM
//==============================================
@Test
public void reverseTheStringWithoutChangingTheOrder() {                // 3
String given = "My Name is Mahathuva";
String result = "";
String[] split = given.split(" ");
for (String each : split) {
for (int i = each.length() - 1; i >= 0; i--) {
char c = each.charAt(i);
result = result + c;
}
result = result + " ";
}
System.out.println(result);
}

//	Output: yM emaN si avuhtahaM
//==============================================
@Test
public void reverseTheSpecificWord() {                // 4
String name = "My Nation is India";
String result = "";
String[] s = name.split(" ");
for (int i = 0; i < s.length; i++) {
if (s[i].equals("Nation")) {
for (int j = s[i].length() - 1; j >= 0; j--) {
char c = s[i].charAt(j);
result = result + c;
}
result = result + " ";
}
else {
result = result + s[i] + " ";
}
}
System.out.println(result);
}
//Output: My noitaN is India
//==============================================
@Test
public void reverseAlternateWordFromGivenString() {                // 5
String name = "My Nation is India";
String result = "";
String[] s = name.split(" ");
for (int i = 0; i < s.length; i++) {
if (i % 2 != 0) {
for (int j = s[i].length() - 1; j >= 0; j--) {
char c = s[i].charAt(j);
result = result + c;
}
result = result + " ";
}
else {
result = result + s[i] + " ";
}
}
System.out.println(result);
}
//Output:My noitaN is aidnI
//==============================================
@Test
private void swappingTheGivenString() {                // 6
String given = "Java Selenium";
String result = "";
String[] split = given.split(" ");
for (int i = split.length - 1; i >= 0; i--) {
result = result + split[i] + " ";
}
System.out.println("swappingTheGivenString " + result);
}
//Output: Selenium Java
//==============================================
@Test
public void occurenceOfEachCharacter() {                // 7
String name = "Mahathuvasri";
Map<Character, Integer> map = new LinkedHashMap<>();
for (int i = 0; i < name.length(); i++) {
char c = name.charAt(i);
if (map.containsKey(c)) {
Integer integer = map.get(c);
map.put(c, integer + 1);
} else {
map.put(c, 1);
}
}
System.out.println(map);
}
//Output: {M=1, a=3, h=2, t=1, u=1, v=1, s=1, r=1, i=1}
//==============================================
@Test
public void firstOccurrenceOfCharacter() {                // 8
String name = "Mahathuvasri";
Map<Character, Integer> map = new LinkedHashMap<>();
for (int i = 0; i < name.length(); i++) {
char c = name.charAt(i);
if (map.containsKey(c)) {
Integer integer = map.get(c);
map.put(c, integer + 1);
} else {
map.put(c, 1);
}
}
System.out.println(map);
Set<Entry<Character, Integer>> entrySet = map.entrySet();
for (Entry<Character, Integer> each : entrySet) {
Integer value = each.getValue();
if (value == 1) {
System.out.println(each.getKey() + " " + value);
break;
}
}
}
//Output: M 1
//==============================================
@Test
public void maxOccurenceOfCharacter() {                // 9
String name = "Mahathuvasri";
Map<Character, Integer> map = new LinkedHashMap<>();
for (int i = 0; i < name.length(); i++) {
char c = name.charAt(i);
if (map.containsKey(c)) {
Integer integer = map.get(c);
map.put(c, integer + 1);
} else {
map.put(c, 1);
}
}
System.out.println(map);
Integer max = Collections.max(map.values());
Set<Entry<Character, Integer>> entrySet = map.entrySet();
for (Entry<Character, Integer> each : entrySet) {
Integer value = each.getValue();
if (value == max) {
System.out.println(each.getKey() + " " + value);
}
}
}

//Output: a 3
//==============================================
@Test
public void minOccurenceOfCharacter() {                // 10
String name = "Mahathuvasri";
Map<Character, Integer> map = new LinkedHashMap<>();
for (int i = 0; i < name.length(); i++) {
char c = name.charAt(i);
if (map.containsKey(c)) {
Integer integer = map.get(c);
map.put(c, integer + 1);
} else {
map.put(c, 1);
}
}
System.out.println(map);
Integer min = Collections.min(map.values());
Set<Entry<Character, Integer>> entrySet = map.entrySet();
for (Entry<Character, Integer> each : entrySet) {
Integer value = each.getValue();
if (value == min) {
System.out.println(each.getKey() + " " + value);
}
}
}
//Output: 
//	M 1
//	t 1
//	u 1
//	v 1
//	s 1
//	r 1
//	i 1
//==============================================
//	getVowelsFromTheGivenString
@Test
public void getVowelsFromTheGivenString() {                // 11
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
//==============================================
@Test
public void findThePolindrome() {                // 12
String name = "Malayalam";
String result="";
for(int i=name.length()-1; i>=0; i--) {
char c=name.charAt(i);
result= result+c;
}
if(name.equalsIgnoreCase(result)) {
System.out.println("This is a Polindrome");	
}
else {
System.out.println("This is not a Polindrome");	
}
}
//==============================================
























}
