package JavaBrushUpPart1;

public class static_sequence {

		static int i;
		static int j;

	static {

		i = 10;
		j = 90;
		System.out.println("inside static block");

	}

	static int k = 100;
	static String name = "khushbu";

	static void add() {
		int l = i + k;
		System.out.println("value of l is: " + l);
		System.out.println("inside static method");
	}

	static void add(int o) {
		int l = i + o;
		System.out.println("value of l is: " + l);
		System.out.println("inside static method");
	}

	public static void main(String[] args) {

		add();
		add(50);
		System.out.println(static_sequence.i);

	}

	// from java 1.7 onwards, we need main method to run static block
	// sequence is: static block, main method, static method, static variable
	// static method can not be final and Super ==need to check

	/*
	 * can we override static method: static methods, means common to all (class),
	 * and overriding means update in child class
	 * 
	 * if we want to update, which will reflect in all class, can be done in parent
	 * class. if we update it in child class, we can't say it is common, it becomes
	 * specific hence static method can't be override but can be access commonly.
	 * 
	 */

}

class child extends static_sequence {
	static void add() {
		int l = i + k;
		System.out.println("value of l is: " + l);
		System.out.println("inside static method of child class");
	}
	static void sum()
	{
		int a=0; int b=0;;
		int i=a+ b;
		//show();
	}
	void show()
	{
		System.out.println("inside show");
	}
	public static void main(String[] args) {

		add();
		// System.out.println(static_sequence.i);

	}
	
}

//we can call static and non-static variables inside non-static method
//but static method will allow only static variable

//how to call non-static variables inside static method: using Object reference as below

class classObject {

	int i;
	String name;
	static int j;
	
	public void add()
	{
		System.out.println(i+" "+j+" "+name);		
	}

	static void sum(classObject clss)
	{
		System.out.println(clss.i+" "+j+" "+clss.name);	
	}
	
	public static void main(String[] args)
	{
		classObject clss=new classObject();
		clss.i=10;
		clss.name="Pravik";
		clss.j=100;
		
		clss.add();
		sum(clss);
	}

}
