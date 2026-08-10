package JavaBrushUpPart1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayList_Array {

	public static void main(String[] args) {
	
		//ArrayList
		//collection of diff. data types
		//Dynamic in size
		
		String a[]= {"khushbu","pravin"};
		//to check if array has Pravik
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i].contains("pravik"))
				System.out.println("true");
			else
				System.out.println("false");
		}
	
		
		ArrayList<String> ar=new ArrayList<String>();
		
		ar.add("khushbu");
		ar.add("pravin");
		ar.add("pravik");
		
		System.out.println(ar.contains("pravik"));
		System.out.println(ar.get(0));
		System.out.println("size of arrayList is: "+ar.size());
		System.out.println(ar.indexOf("khushbu"));
		ar.remove(1);
		
		System.out.println(ar);
		System.out.println(ar.removeAll(ar));
		System.out.println(ar);
		System.out.println(ar.indexOf("pravik"));
		System.out.println("size of arrayList is: "+ar.size());
		ar.add("pravik");
		
		//Note: We can direct access contains method to check the presence of object using Arraylist
		//whereas via Array we have to iterate it using for loop followed by If condition
		
		//to retrive the data
		
		System.out.println("value at index o is: " +ar.get(0));
		
		//To iterate the ArrayList
		
		for(int i=0;i<ar.size();i++)
		{
			System.out.println(ar.get(i));
		}
		
		
		//Array dont have contains method, add, remove dynamicaly
		
		//to convert Array into ArrayList
		
		String[] arr= {"gondia", "us"};
		
		List<String> lit=Arrays.asList(arr);
		
		System.out.println(lit);
		System.out.println(lit.contains("us"));
		
		//OR
		
		for (String k:arr)
		{
			if(k.equals("us"))
				System.out.println("true");
			
		}
		
		//Array: length
		//ArrayList: size()
	}

}
