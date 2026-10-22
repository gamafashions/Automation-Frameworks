package LogicalPrograms;
import java.util.Arrays;
import org.testng.annotations.Test;

public class ArrayPrograms {
@Test
public void sortTheGivenArrayInAscendingOrder() {                // 1
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i]; //56
num[i] = num[j];//85
num[j] = temp;//56
}
}
}
System.out.println("Ascending Order : " + Arrays.toString(num));
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void sortTheGivenArrayInDecendingOrder() {                // 2
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] < num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("Decending Order : " + Arrays.toString(num));
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void findTheMaximumNumberFromTheGivenArray() {                // 3
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("Maximum Number : " + num[num.length - 1]);
} 
catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void findTheMinimumNumberFromTheGivenArray() {                // 4
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("Minimum Number : " + num[0]);
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void findTheFourthMaximumNmberFromTheGivenArray() {                // 5
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("4th Maximum Number : " + num[num.length - 4]);
} catch (Exception e) {
e.printStackTrace();
}
}
//    ==============================================
@Test
public void findTheSecondMinimumNmberFromTheGivenArray() {                // 6
try {
int[] num = { 56, 85, -9, 0, 5, 61, -4, 0, 10, 108 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("2nd Minimum Number : " + num[1]);
} 
catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void getCommonValuesFromGivenTwoArray() {                // 7
try {
int[] arr1 = { 1, 6, 7, 9, 2 };
int[] arr2 = { 5, 4, 6, 108, 8, 2, 1, 0 };
for (int i = 0; i < arr1.length; i++) {
boolean result = false;
for (int j = 0; j < arr2.length; j++) {
if (arr1[i] == arr2[j]) {
result = true;
System.out.println("Common Values :" + arr1[i]);
}
}
}
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void getUnCommonValuesFromGivenTwoArray() {                // 8
try {
int[] arr1 = { 1, 6, 7, 4, 2 };
int[] arr2 = { 5, 9, 6, 9, 8, 2, 1, 0 };
for (int i = 0; i < arr1.length; i++) {
boolean result = false;
for (int j = 0; j < arr2.length; j++) {
if (arr1[i] == arr2[j]) {
result = true;
}
}
if (result == false) {
System.out.println("UnCommon Values from arr1 : " + arr1[i]);
}
}
for (int i = 0; i < arr2.length; i++) {
boolean result = false;
for (int j = 0; j < arr1.length; j++) {
if (arr2[i] == arr1[j]) {
result = true;
}
}
if (result == false) {
System.out.println("UnCommon Values from arr2 : " + arr2[i]);
}
}
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public void misingValue() {                // 9
try {
int[] arr = { 5, 6, 9, 7 };
int max = 10;
for (int i = 1; i <= max; i++) {
boolean result = false;
for (int j = 0; j < arr.length; j++) {
if (i == arr[j]) {
result = true;
}
}
if (result == false) {
System.out.println("Missing Value : " + i);
}
}
} 
catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
@Test
public static void removeDuplicateValuesofChatGptMethod() {                // 10
int[] arr = { 2, 6, 4, 5, 4, 8 }; // 2,4,4,5,6,8
Arrays.sort(arr);
for (int i = 0; i < arr.length; i++) {
// Print first element or print only if it's not equal to the previous one
if (i == 0 || arr[i] != arr[i - 1]) {
System.out.println(arr[i]);
}
}
}
//==============================================
@Test
public static void getDuplicateValuesofChatGptMethod() {               // 11
try {
int[] arr = { 2, 6, 4, 5, 4, 8 }; // sorted will be: 2,4,4,5,6,8
Arrays.sort(arr);
System.out.println("Duplicate values:");
for (int i = 1; i < arr.length; i++) {
if (arr[i] == arr[i - 1]) { // 4
// Only print once for each duplicate
if (i == 1 || arr[i] != arr[i - 2]) { // 6 invalid //4
System.out.println(arr[i]);
}
}
}
}
catch(Exception e) {
e.printStackTrace();
}
}
//==============================================
	
	
	
	
	
	
	
	/**
	 * Description
	 */

/*
 * command
 */

// command
	
	
	
	
	
	
	
	

	
	
	
		
		
	



	
	
	




//==============================================
/*
 //	@Test

public void findMinimumNumberInAnArrayUsingSortArray() {
try {
int[] num = { 5, -10, 8, 1, 6, 0, -18, 56 };
int temp = 0;
for (int i = 0; i < num.length; i++) {
for (int j = i + 1; j < num.length; j++) {
if (num[i] > num[j]) {
temp = num[i];
num[i] = num[j];
num[j] = temp;
}
}
}
System.out.println("Min num : " + num[0]);
} catch (Exception e) {
e.printStackTrace();
}
}
//	==============================================
//	@Test
public void findMinNumInAnArrayWithoutUSingSortArray() {
int[] num = { -9, 5, 10, 0, 2, 7 };
int min = 0;
for (int i = 1; i < num.length; i++) {
if (num[i] < min) {
min = num[i];
}
}
System.out.println("Minimum Number : " + min);
}
// ==============================================
 */

}