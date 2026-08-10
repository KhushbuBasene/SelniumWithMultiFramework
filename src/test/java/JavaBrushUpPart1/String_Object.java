package JavaBrushUpPart1;

public class String_Object {

	public static void main(java.lang.String[] args)
	{
		
		//String is an Object which represent sequence of character
		//String is a final class
		
		//String Literal
		//will not create object if the values are same
		//in below example, 1 object will get created
		
		String name="Khushbu Nagpure";
		String s1="Khushbu Nagpure";
		
		String s2="Khushbu Basene"; //2 object, s1 and s2
		
		//using new keyword
		//using new keyword, object will get created separately, 2object will get created in below e.g.
		String s3=new String("Pravin Nagpure");
		String s4=new String("Pravin Nagpure");
	
		//Common String methods
		
		String s5="Pravik Pravin Nagpure";
		//to remove whitespace: note this method will not change the original String, it
		//will remove the whitespace from both ends
		
		System.out.println("name is: "+s5.trim());
		
		//to split and store values
		
		String [] arr=s5.split("Pravin");
		

		System.out.println("First name is: " +arr[0]);
		System.out.println("last name is: " +arr[1]);
		
		System.out.println("First name is: " +arr[0].trim());
		System.out.println("last name is: " +arr[1].trim());
		
		//.equals: compare the variable value
		//==: compare the object reference
		
		System.out.println(name.equals(s1));
		System.out.println(name==s1);
		System.out.println(name.equals(s2));
		System.out.println(name==s2);
		System.out.println(s3.equals(s4));
		System.out.println(s3==s4);
		
		//String is Immutable: It comes from final class and if 2 string are there with same variable name so 
		//they will not created separate object, instead they will share the variable, so if we chnage in 
		//1 variable it will reflect/changes in another string
		
		String h1="new";
		h1.concat("home");
		System.out.println(h1);
		String h2=h1.concat("home");
		System.out.println(h2);
		
		//StringBuffer and StringBuilder are Mutable
		
		StringBuffer buf=new StringBuffer(h2);
			
		System.out.println(buf.append("new"));
		
		System.out.println(buf.insert(0, "pravik"));
		
		System.out.println(buf.reverse());
		
		//StringBuffer: Thread safe, synchronized, slow
		//StringBuilder: not Thread safe, non-synchronized, fast
		
		
		//to get 500 from below string
		
		String str="Showing 1 of 20 of 8511 (500 pages)";
		
		int i=str.indexOf("("); ///+1 as index starts from 0
		int j=str.indexOf("pages"); //-1
		System.out.println(i +" " +j);
		System.out.println(str.substring(i+1,j-1));
		
		/*Employee e1 = new Employee(101, "John");
		Employee e2 = new Employee(101, "John");

		System.out.println(e1.equals(e2));   --->false
		Because the default equals() method from Object compares memory addresses, not object data.
		
		Can == compare Strings?

		Yes, but it compares references, not the text.
		String s1 = new String("ABC");
		String s2 = new String("ABC");

		System.out.println(s1 == s2);   ---->false
		
		equals-->compares Text
		
		System.out.println(s1.equals(s2)); ----->true */
		
	}

}
