package JavaBrushUpPart1;

public class this_Keyword {

	// this keyword is used to refer current class (parent class)
	// instance variable
	// methods
	// constructor

	int a = 10;

	public void instance() {
		int a = 20;
		System.out.println("local value of a is: " + a);
		System.out.println("instance value of a is: " + this.a);
	}

	public static void main(String[] args) {
		this_Keyword key = new this_Keyword();
		key.instance();
	}

}

class method {

	// methods

	int a = 10;

	public int add() {
		int a = 20;
		int b = 30;
		int c = a + b;
		System.out.println("value of c is: " + c);
		return c;

	}

	public void multi() {
		int i = 10;
		System.out.println("local value of a is: " + i);
		int j = this.add();
		int k = i * j;
		System.out.println("multi value is: " + k);

	}

	public static void main(String[] args) {
		method key = new method();
		key.multi();
	}

}

class constructorThis {

	constructorThis()
	{
		this(10,20);
		System.out.println("inside 1st const");
	}
	constructorThis(int i,int j)
	{
		int k=i+j;
		System.out.println("value of k is: "+k);
	}
	
	public static void main(String[] args)
	{
		constructorThis con=new constructorThis();
	
	}
	
}
