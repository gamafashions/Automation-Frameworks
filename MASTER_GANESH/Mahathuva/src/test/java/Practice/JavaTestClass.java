package Practice;

import org.testng.annotations.Test;

public class JavaTestClass extends JavaPractice {

	@Override
	public void m4() {
		int a=1;
		int b=2;
		int c=a+b;
System.out.println("This is a overriden method from JavaPractice : "+c);
	}
	@Test
	public void controlState() {
		int [] num= {5,6,-9,8,0};
		for(int i=0; i<num.length;i++) {
			System.out.println("For Loop ++ : "+num[i]);
		}
		for(int i=num.length-1;i>=0;i--) {
			System.out.println("For Loop -- : "+num[i]);
		}
		for(int each:num){
			System.out.println("For each : "+each);
		}
		int count=5;
		while(count<5) {
			if(count==4) {
				System.out.println("While loop if condition : ");
			}
			else {
			System.out.println("else block: ");
			}
		}
		count ++;
		
		do {
			System.out.println("do while : "+count);
		}
		while(count<5); {
			
		}
		
		count++;
	}
	
	public static void main (String [] args) {
//		JavaTestClass jtc=new JavaTestClass();
//		jtc.m1();
//		jtc.m2();
//		jtc.m3();
//		jtc.m4();
		
		
		JavaPractice jp = new JavaTestClass();
		jp.m1();
		jp.m2();
		jp.m3();
		jp.m4();
	}

}
