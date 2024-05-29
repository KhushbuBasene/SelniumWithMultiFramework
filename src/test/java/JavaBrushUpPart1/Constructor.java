package JavaBrushUpPart1;

public class Constructor {

	public static void main(String[] args) {
		
		//Constructor: It executes a block of code whenever a object is created.
		//so constructor gets invoked when we create an Object
		
		//it is same as Method, but doen't have return type
		//constructor name should be same as class name
		//A Java constructor cannot be abstract, static, final, and synchronized
		
		//when we define constructor explicitly, then it gets executed after object creation.
		//otherwise it will call default constructor, implicitly.
		
		
		Constructor cons=new Constructor();
		cons.methodMe();
		
	}
	
	public Constructor()
	{
		System.out.println("I am in constructor");
	}
	
	public void methodMe()
	{
		System.out.println("I am inside method");
	}

}

class DefaultConstructor {

	public static void main(String[] args) {
		
		DefaultConstructor cons=new DefaultConstructor(); //default constructor getting called,as we have not define explicit constructor.
		cons.method1();
		cons.method2();
		
	}
	public int a;
	public String name;
	public boolean flag; public float f;
	
	public void method2()
	{
		System.out.println("I am inside method2");
		System.out.println("value of int withod declaration using default constructor is: " +a);
		System.out.println("value of String withod declaration using default constructor is: " +name);
		System.out.println("value of boolean withod declaration using default constructor is: " +flag);
		System.out.println("value of float withod declaration using default constructor is: " +f);
	}
	
	public void method1()
	{
		System.out.println("I am inside method1");
	}

}

class ParameterizedConstructor {

	public static void main(String[] args) {
		
		ParameterizedConstructor cons=new ParameterizedConstructor(5,10,0);
		
		//we can't call non parameter constructor post creating parameterized constructor, we have to create non-param const. in this case
	//	ParameterizedConstructor cons1=new ParameterizedConstructor();
		cons.method1();
		cons.method2();
		cons.method3();
		
	}
	public int a;
	public String name;
	public boolean flag; public float f;
	
	int ab; int b;int c;
	
	public ParameterizedConstructor(int ab, int b, int c)
	{
		this.ab=ab;
		this.b=b;
		this.c=c;// this is very imp
		System.out.println("In ParameterizedConstructor");
		c=ab+b;
		System.out.println("value of c is: "+c);
	}
	
/*	public ParameterizedConstructor()
	{
		System.out.println("i am in explicit defcult constructor");
	}*/
	public void method2()
	{
		System.out.println("I am inside method2");
		System.out.println("value of int withod declaration using default constructor is: " +a);
		System.out.println("value of String withod declaration using default constructor is: " +name);
		System.out.println("value of boolean withod declaration using default constructor is: " +flag);
		System.out.println("value of float withod declaration using default constructor is: " +f);
	}
	
	public void method1()
	{
		System.out.println("I am inside method1");
		int c1=ab+b;
		System.out.println("value of c is: "+c);
		System.out.println("value of c1 is: "+c1);
		System.out.println("value of ab is: "+ab);
		System.out.println("value of c is: "+b);
	}
	
	public void method3()
	{
		System.out.println(ab +b);
	}

}

//constructor chaining can be achieved using this and super keyword. Refer this and super class.

//parent class or base class  
class Demo {
//base class default constructor  
	Demo() {
		this(80, 90);
		System.out.println("Base class default constructor called");
	}

//base class parameterized constructor  
	Demo(int x, int y) {
		System.out.println("Base class parameterized constructor called");
	}
}

//derived class or child class  
class Prototype extends Demo {
//derived class default constructor  
	Prototype() {
		this("Java", "Python");
		System.out.println("Derived class default constructor called");
	}

//derived class parameterized constructor  
	Prototype(String str1, String str2) {
		super();
		System.out.println("Derived class parameterized constructor called");
	}
}

class ConstructorChaining {
//main method  
	public static void main(String args[]) {
//initializes the instance of example class  
		Prototype my_example = new Prototype();
	}
}

//Base class parameterized constructor called
//Base class default constructor called
//Derived class parameterized constructor called
//Derived class default constructor called