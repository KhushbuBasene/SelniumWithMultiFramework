package SeleniumBasics.Practicle_useOf_this_super;

public class this_super {

	public static void main(String[] args) {
		
	//method 1
	/*	TestClass2 testT=new TestClass2();
		testT.addition();
		testT.substraction(); */
		
	//method 2
		TestClass2 test=new TestClass2(1);
		test.addition();
		test.substraction();
		
	//calling TestClass3 method, approach 1
	/*	TestClass3 test1=new TestClass3();
		test1.multi();
		test1.div(); */
		
	//approach 2
		TestClass3 test1=new TestClass3(2);
		test1.multi();
		test1.div();
		
	//approach 3: without creating object of TestClass3
		test.multi();
		test.div();
		
	}

}
