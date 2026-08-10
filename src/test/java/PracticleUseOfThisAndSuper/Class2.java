package PracticleUseOfThisAndSuper;

public class Class2 extends Class3{
	
	int a;
	
	public Class2(int a)
	{	super(a);
		this.a=a;
	}
	
	public void add()
	{
		a=a+1;
		System.out.println("a add value is: "+a);
	}
	
	public void multiply()
	{
		a=a*2;
		System.out.println("a multi vaue is: "+a);
	}

}
