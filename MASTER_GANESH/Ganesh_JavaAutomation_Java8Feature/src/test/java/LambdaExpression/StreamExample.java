package LambdaExpression;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class StreamExample {
	
	@Test
	private void method() {
		
		List<Integer> li = new ArrayList();		
		
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(5);
		li.add(6);
		
		List<Integer> collect = li.stream().filter(a->a%2==0).collect(Collectors.toList());
		
//		collect.stream().forEach(System.out::println);
		
		Stream<Integer> filter = collect.stream().filter(p->p==2);
		
		System.out.println(filter.toString());
	}
	
	

}
