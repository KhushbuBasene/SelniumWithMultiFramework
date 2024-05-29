package JavaBrushUpPart1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayList_Array {

	public static void main(String[] args) {
	
		//ArrayList
		//collection of diff. data types
		//Dynamic in size
		
		ArrayList<String> ar=new ArrayList<String>();
		
		ar.add("khushbu");
		ar.add("pravin");
		ar.add("pravik");
		
		System.out.println(ar.contains("pravik"));
		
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
		

	}

}
