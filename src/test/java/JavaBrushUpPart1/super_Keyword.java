package JavaBrushUpPart1;

public class super_Keyword extends parent{

	// super keyword is used to refer parent class
	// instance variable
	// methods
	// constructor

	int k=90;
	
	public super_Keyword()
	{
		//if we don't define super here, it will implicitly call super() constructor
		System.out.println("inside child constructor");
	}
	public void add() {
		int k=70;
		System.out.println("inside child add method");
		super.add();
		int l=k+this.k+super.k;
		System.out.println("value of k is: "+l);

	}

	public static void main(String[] args) {

		super_Keyword c = new super_Keyword();
		c.add();
	}


}

class parent
{
	int k=80;
	
	public parent()
	{
		System.out.println("inside parent constructor");
	}
	
	public void add() {
		System.out.println("inside parent add method");

	}
}

