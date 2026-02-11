package packge;


public class methodchaingclsA {


	public static methodchaingclsA a() {
		System.out.println("execute a mtd");
		return new methodchaingclsA();
	}
	public static methodchaingclsA b() {
		System.out.println("execute b mtd");
		return new methodchaingclsA();
	}
	//public A c() {
	
	//trying to return the other class objectTY
	public static B c() {
		System.out.println("execute c mtd");
		return new B();
	}
	

}
