package JavaBrushUpPart1;

public class Variables {
	
	/*int age=33;
	String name="khushbu";
	double hight=152.2;
	boolean married=true;
	
	System.out.println(age);
	
	cannot write any methods outside the main method
	*/  
	
	String son="pravik";
	
	public static void main(String[] args)
	{
		int age=33;
		String name="khushbu";
		double hight=152.2;
		boolean married=true;
	
	System.out.println(age);
	//System.out.println(son); 
	//can not call non-static method inside static block.
	
	System.out.println("Her hright is: " +hight);
	
	//to separate String and other variable, we use + sign as concatenation
	}
			

}

class LocalVariables
{
	
	public void localVariables()
	{
	String name="khushbu";
	String address="Dynasty";
	int age=34;
	
	System.out.println("Name is : "+name);
	System.out.println("address is : "+address);
	System.out.println("age is : "+age);
	}
	
	public static void main(String[] args)
	{
		LocalVariables localV=new LocalVariables();
		localV.localVariables();
	}

}

class InstanceVariable
{
	String name;
	static String address;
	int age;
	
	public InstanceVariable(String name, String address, int age)
	{
		this.name=name;
		this.address=address;
		this.age=age;
	}
	
	public void display()
	{
		System.out.println(name);
	}
	
	public static void show()
	{
		System.out.println(address);
		//System.out.println(int);
	}
	public static void main(String[] args)
	{
	
	InstanceVariable InstanceV= new InstanceVariable("khushbu","Dynasty",34);
	//InstanceV.name;
	System.out.println(InstanceV.name);
	InstanceV.display();
	show();
	
	}

}

class StaticVariables
{
	String name;
	static String address="Dynasty";
	int age;
	
	public StaticVariables(String name, int age)
	{
		System.out.println("name is : "+name +" and age is " +age);
	}
	
	public void display(String name)
	{
		System.out.println("name is : "+name +" address is : " +address);
	}
	
	public static void main(String[] args)
	{
	
		StaticVariables StaticV= new StaticVariables("khushbu",34);
		StaticV.display("Pravin");
		
	}
	

}


class StaticBlock
{
   static String name;
 
	static
	{
		name="khushbu";
		System.out.println("inside static block");
	}
	
	{
		int i;	
		System.out.println("name is via instance method is khushbu ");
	}

	public static void display()
	{
		System.out.println("name is via static method is : " +name);
	}
	
	public static void main(String []args)
	{
		StaticBlock StaticBlock=new StaticBlock();
		display();
		System.out.println("static variable is : "+name);
	}
}
