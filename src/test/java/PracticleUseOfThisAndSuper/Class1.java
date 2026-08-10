package PracticleUseOfThisAndSuper;

public class Class1{

	
	public void test() 
	{
		System.out.println("test method");
	}
	
	
	public static void main(String[] args)
	{
		
		Class2 two=new Class2(10);
		two.add();
		two.multiply();
		
		//in above code we are passing values via construction using this keyword.
		//we can pass the values directy via methods using parameters but we have skipped that way.
		
		//now we have to execute the class3 methods
		//we can create Object of Class3 and cal the methods, but in below way we can use the above class3 object only
		//by making class2 as child class
		
		two.selenium();
		two.Rest();
		
	}
	
}
