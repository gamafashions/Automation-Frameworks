package Practice;

public class SingletonClass {
	
	private static volatile SingletonClass sc;
	private SingletonClass() {};
	public static SingletonClass getInstance() {
		if(sc==null) {
			synchronized (SingletonClass.class){
			 sc = new SingletonClass();
		}
		}
		return sc;
	}

}
