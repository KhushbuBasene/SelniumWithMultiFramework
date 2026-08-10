package JavaBrushUpPart1;

public class Inheritance_ploymorphism extends newParent{
	
	public int a=80;
	public int add()
	{
		int i=30;
		return i;
	}
	public static void main(String[] args) {
		
		Inheritance_ploymorphism it=new Inheritance_ploymorphism();
		System.out.println(it.a);//80
		sum();
		it.test();
		System.out.println(it.add());//30
		
		newParent it1=new Inheritance_ploymorphism();
		System.out.println(it1.a);//90
		sum();
		it1.test();
		System.out.println(it1.add());//30
		
		newParent it2=new newParent();
		System.out.println(it2.a);//90
		sum();
		it1.test();
		System.out.println(it2.add());//50
	}

}

class newParent
{
	public int a=90;
	public int add()
	{
		int i=50;
		return i;
	}
	public void test()
	{
		System.out.println("inside test of parent");
	}
	
	public static void sum()
	{
		System.out.println("inside sum static of parent");
	}


}


class newTest
{
	int i=10;
}

class assessment extends newTest
{
	int i=20;
	
	public static void main(String[] args)
	{
		newTest t=new assessment();
		System.out.println(t.i); //10
		
		assessment t1=new assessment();
		System.out.println(t1.i);//20
		
		newTest t2=new newTest();
		System.out.println(t2.i);//10
	}
}

class parentDemo{
	public void getData(int a) {
		System.out.println(a);
	}

	public void getData(String a, int b) {
		System.out.println(a);
	}

	public void getData(int a, String b) {
		System.out.println("inside 3");
	}
	public static void main(String[] args)
	{ 
		parentDemo d=new parentDemo();
		d.getData(0, "abc");//inside 3
	}
	

}

class childDemo extends parentDemo{
	String name = "QAClickAcademy";

	public void getData(int a, String b) {
		System.out.println("inside 33");
	}
	
	public static void main(String[] args)
	{
	

childDemo cd = new childDemo();
cd.getData(0,"xyz"); //inside 33

parentDemo cd1 = new childDemo();
cd1.getData(0,"xyz"); //inside 33	
	}
}

