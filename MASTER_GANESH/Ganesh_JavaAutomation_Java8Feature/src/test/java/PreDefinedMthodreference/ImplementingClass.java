package PreDefinedMthodreference;

import java.util.function.Function;

public class ImplementingClass {
	
public static void main(String[] args) {
	
	/*
	 * Type -01
	 * Using lamda expression we can achieve thi answer
	 */
	
	Function<String,String> upper = value->value.toUpperCase();
	String result =upper.apply("ganesh");
	System.out.println("result "+result);
	
	/*
	 * Type -02
	 * Using Function Interface and Pre defined method reference ,we can call directly
	 * Using apply method we can pass input value 
	 * here first String is represents given value("ganesh")
	 * second string is represents expected vale (return type value)
	 */
	
	Function<String,String> toUpper = String::toUpperCase;
	
	String apply = toUpper.apply("ganesh");
	
	System.out.println(apply);
	
	/*
	 * Type -03
	 * using andThen method , we can pass our expected function
	 * using apply method we can pass input value
	 * 
	 */
	Function<String,String> ans= value->value==null?"given values is null":value;	
	
	String apply2 = ans.andThen(toUpper).apply("ganesh");
	System.out.println("apply2 "+apply2);
}

}
