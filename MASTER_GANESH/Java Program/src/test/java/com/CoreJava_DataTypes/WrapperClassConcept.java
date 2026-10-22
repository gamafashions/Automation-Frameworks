package com.CoreJava_DataTypes;

public class WrapperClassConcept {
	private static WrapperClassConcept wc;
	private WrapperClassConcept() {
		
	}
	public static WrapperClassConcept getInstance() {
		if (wc==null) {
			wc = new WrapperClassConcept();
		}
	return wc;
	}
public void wrapperTest () {
	String name ="43567";
	String alpha = "abcd";
	float kill = 12.08f;
	int nomos = 5454;
	
	String valueOf = String.valueOf(nomos);
	System.out.println("int value   "  + valueOf);
	
	String yes = Float.toString(kill);
	//System.out.println(yes);

	int int1 = Integer.parseInt(name);
//System.out.println(int1);


double double1 = Double.parseDouble(name);

//System.out.println("value of double   " + double1);

float float1 = Float.parseFloat(name);
//System.out.println(float1);
String high = Double.toString(double1);
//System.out.println("value of high   " + high);

}

public void test() {
	byte b = 10;
	short s = 20;
	int i = 500;
	long l = 1000;
	float f = 10.5f;
	double d = 10.568;
	char c = 'b';
	boolean boo = false;

	System.out.println("Byte to String : "+Byte.toString(b));
	System.out.println("Short to String : "+Short.toString(s));
	System.out.println("Integer to String : "+Integer.toString(i));
	System.out.println("Long to String : "+Long.toString(l));
	System.out.println("Float to String : "+Float.toString(f));
	System.out.println("Double to String : "+Double.toString(d));
	System.out.println("Character to String : "+Character.toString(c));
	System.out.println("Boolean to String : "+Boolean.toString(boo));
	
	String byt = "12";
	String shot = "hghgj";
	String inte = "hg";
	String longg = "gh";
	String flot = "56.889";
	String doble = "5956";
	String boolin = "265";
	
	
	
	System.out.println("String to byte : "+Byte.parseByte(byt));
	System.out.println("String to short : "+Short.parseShort(shot));
	System.out.println("String to int : "+Integer.parseInt(inte));
	System.out.println("String to long : "+Long.parseLong(longg));
	System.out.println("String to float : "+Float.parseFloat(flot));
	System.out.println("String to double : "+Double.parseDouble(doble));
	System.out.println("String to boolean : "+Boolean.parseBoolean(boolin));
	
	
}

public static void main(String[] args) {
	WrapperClassConcept sept = new WrapperClassConcept();
	
//	sept.wrapperTest();
	sept.test();

}
}






