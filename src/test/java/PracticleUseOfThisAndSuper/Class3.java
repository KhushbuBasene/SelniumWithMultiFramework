package PracticleUseOfThisAndSuper;

public class Class3 {
	
	int a=0;
	
	Class3(int str)
	{
		this.a=str;
		System.out.println("inside class3 constructor "+str);
	}
	public void selenium()
	{
		System.out.println("inside selenium method parent class : " +a);
	}
	
	public void Rest()
	{
		System.out.println("inside rest method parent class: "+a);
	}

}
