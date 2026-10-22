package LamdaExpression;

public class Customer {
	
private void method() {

	JanaBank jana = ()->{
		System.out.println("lamda");
	};
	jana.manager();
}

JanaBank jana =()->{
	System.out.println("lamda expression");
};

JanaBank jan =()->{
	System.out.println("jan");
};
	
public static void main(String[] args) {
	Customer c = new Customer();
	c.jana.manager();
	c.method();
	c.jan.manager();
}
	
}
