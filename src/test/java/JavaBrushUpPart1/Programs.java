package JavaBrushUpPart1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Programs {
	
	public static void main(String[] args)
	{
		outPutOfProgram();
		 String s1="foxhole";
	    	String s2="lefoxho";
		ReverseByAppend();
		System.out.println(explainLogic(s1,s2));
		append();
		appendTwo();
		FindEvenOddNumber();
		ArrayHasMultiple2();
		FirstAndLastElementOfArray();
		TotalNoOfElementOfArray();
		SumOfElementOfArray();
		NumberArrayInReverseOrder();
		PrintCharactersOfString();
		ReverseString();	
		printUniqueNoFromArray();
    }
	
	public static void FindEvenOddNumber()
	{
		
	//To find Even/Odd numbers from the Array
		
		int[] number= {1,2,3,4,5,6,7,8,9};
		
		for(int a:number)
		{
			if(a%2==0)
			{
				System.out.println("Even numbers are: " +a);
			}
			/*else
				
			{
				System.out.println("Odd numbers are: " +a);
			}*/
					
		}
	}
	
	public static void ArrayHasMultiple2()
	{
		
	//To check if the Array has a multiple of 2
		
		int[] number1= {1,21,33,41,50,62,77,82,91};
		
		for(int i=0;i<number1.length;i++)
		{
			if(number1[i] %2==0)
			{
				System.out.println(number1[i] + "is a multiple of 2");
				break;
			}
		}
	}
	
	public static void FirstAndLastElementOfArray()
	{
		//Print The first element of the numbers array.
		
        int[] numbers={1,2,3,4,5,8};
        
        System.out.println("The first element of the numbers array is :"+numbers[0]);
        System.out.println("The last element of the numbers array is :" +numbers[numbers.length-1]);
	}
	
	public static void TotalNoOfElementOfArray()
	{
		//Calculate the total number of elements within the numbers array.
		
        int[] numbers={1,2,3,4,5,8};
        
        System.out.println("total number of elements within the numbers array. :"+numbers.length);
	
	}
	
	public static void SumOfElementOfArray()
	{
		 //calculate the sum of Elements 
		
        int[] numbers={1,2,3,4,5,8};
             
        int k=0;
        for(Integer j: numbers)
        {
        	k=k+j;
        	        	
        }
        System.out.println("Sum of Elements within the numbers array. :"+k);
	
	}
	
	public static void NumberArrayInReverseOrder()
	{
		//print the elements of the numbers array in reverse order
		
        int[] numbers={1,2,3,4,5,8};
        
        for(int i=numbers.length-1;i>=0;i--)
        {
            System.out.println(numbers[i]);
        }
	
	}
	
	public static void PrintCharactersOfString()
	{
		String name="Khushbu Pravin Nagpure";
		
		for(int i=0;i<name.length();i++)
		{
			//System.out.println(name.charAt(i));
			System.out.print(name.charAt(i));
		}
		System.out.println();
		
		String[] arr=name.split(" ");
		for(int j=0;j<arr.length;j++)
		{
			System.out.print(arr[j]);
		}
		System.out.println("*************************");
	}
	
	public static void ReverseString()
	{
		
		
		String name="Khushbu Pravin Nagpure";
		
		System.out.print("simple string reverse is: ");
		
		for(int k=name.length()-1;k>=0;k--)
		{
			System.out.print(name.charAt(k));
		}
		
		System.out.println("String index word reverse");
		
		
		String [] arr=name.split(" ");
		
		for(int i=0;i<arr.length;i++)
		{
			String rev=" ";
			for(int j=arr[i].length()-1;j>=0;j--)
			{
				//System.out.println(arr[i].charAt[j]);
				rev=rev+arr[i].charAt(j);
				
			}
			System.out.print(rev);
		//	System.out.println();
		
		}
		
	
		
		
	}
	
	
		  
	    // main() method starts  
	    public static void printUniqueNoFromArray() 
	    {   
	        //create an integer array having some duplicate elements   
	        int arrayWithDuplicates[] = { 10, 3, 5, 3, 9, 22, 4, 3, 1, 5, 6 };  
	              
	        //calculate length of the arrayWithDuplicates   
	        int len = arrayWithDuplicates.length;  
	  
	        // Creates an empty hashset to store distinct elements  
	        HashSet<Integer> hashset = new HashSet<>();   
	    
	        // travers the arrayWithDuplicates array to store elements in the hashset  
	        for (int i = 0; i < len; i++)   
	        {   
	            // check whether the element is present in the hashset or not. If it is not present in the hashset, add in it.   
	            if (!hashset.contains(arrayWithDuplicates[i]))   
	            {   
	                hashset.add(arrayWithDuplicates[i]);   
	            }   
	        }   
	        //print hash set that contains distinct element  
	        System.out.print(hashset);  
	        
	        
	        
	        //method2-using Hashmap's key

	        //create an integer array having some duplicate elements   
	        int arrayWithDuplicates1[] = { 10, 3, 5, 3, 9, 22, 4, 3, 1, 5, 6 };  
	  
	        //create a hashmap having integer type of key-value  
	        HashMap<Integer,Integer> hashmap = new HashMap<Integer,Integer>();   
	          
	        //use for loop to pull the elements of array to hashmap's key  
	        for (int j = 0; j < arrayWithDuplicates1.length; j++) {   
	            hashmap.put(arrayWithDuplicates1[j], j);   
	        }   
	        // use hashmap.keySet() for printing all keys of hashmap using it's keySet() method   
	        System.out.println(hashmap.keySet()); 
	        
	        
	        //method3-nested loop
	        
	        //create an integer array having some duplicate elements   
	        int arrayWithDuplicates11[] = { 10, 3, 5, 3, 9, 22, 4, 3, 1, 5, 6 };  
	          
	        //perform sorting to sort arrayWithDuplicates  
	        Arrays.sort(arrayWithDuplicates11);  
	          
	        //calculate length of the sorted array  
	        int len1 = arrayWithDuplicates11.length;  
	          
	        //create an integer array to store distinct elements   
	        int[] distinctArray = new int[20];  
	          
	        //integer variable to increment array index  
	        int index = 0;  
	  
	          
	        //use for loop to traverse the arrayWithDuplicates  
	        for(int i = 0; i < len1; i++){  
	            //we will skip the index until there are duplicates ahead  
	             while (i < len1 - 1 && arrayWithDuplicates11[i] == arrayWithDuplicates11[i + 1])   
	                i++;  
	              
	            //store element in the distinctArray  
	            distinctArray[index] = arrayWithDuplicates11[i];  
	            index++;  
	        }  
	          
	        //print distinctArray   
	        for(int i = 0; i < index; i++)  
	            System.out.print( distinctArray[i] + " ");   
	    
	        
	       //method4: using Hashing
	        
	        //create an integer array having some duplicate elements   
	        int arrayWithDuplicates111[] = { 10, 3, 5, 3, 9, 22, 4, 3, 1, 5, 6 };  
	              
	        //calculate length of the arrayWithDuplicates   
	        int len11 = arrayWithDuplicates111.length;  
	  
	        // Creates an empty hashset to store distinct elements  
	        HashSet<Integer> hashset1 = new HashSet<>();   
	    
	        // travers the arrayWithDuplicates array to store elements in the hashset  
	        for (int i = 0; i < len11; i++)   
	        {   
	            // check whether the element is present in the hashset or not. If it is not present in the hashset, add in it.   
	            if (!hashset1.contains(arrayWithDuplicates111[i]))   
	            {   
	                hashset1.add(arrayWithDuplicates111[i]);   
	            }   
	        }   
	        //print hash set that contains distinct element  
	        System.out.print(hashset1);   
	    
	    }   
	    
	    public static void ReverseByAppend()
	    {
	    	String input="ABCD"; //o/p: BADC
	        StringBuilder reversed = new StringBuilder();
	        
	        // Append characters in reverse order (BADC)
	        reversed.append(input.charAt(1));  // B
	        reversed.append(input.charAt(0));  // A
	        reversed.append(input.charAt(3));  // D
	        reversed.append(input.charAt(2));  // C
	        
	        System.out.println(reversed);
	    }
	    
	    public static boolean explainLogic(String s1, String s2)
	    {
	      
	    		return s1.contains(s2);//return false
	       	
	    }
	    
	    public static void append()
	    {
	    	String str="ABC5D4";
	    	//op: ABC111115D11114
	    	StringBuffer buff=new StringBuffer();
	    	for(int i=0;i<str.length();i++)
	    	{
	    	 char chart=	str.charAt(i);
	    	 buff.append(chart);
	    		if(chart=='C')
	    		{buff.append("11111");
	    			
	    		}
	    		else if(chart=='D')
	    		{
	    			buff.append("1111");
	    		}
	    		
	    	}
	    	
	    	System.out.println("appended string is: "+buff);
	    	
	    }
	    
	    public static void appendTwo()
	    {
	    	String input="ABC5D4";
	    	//op: ABC11111D1111
	    
	    	 StringBuilder buff = new StringBuilder();
	         
	         for (int i = 0; i < input.length(); i++) {
	             char currentChar = input.charAt(i);
	             
	             // Check if current character is a digit
	             if (Character.isDigit(currentChar)) {
	                 // Get the numeric value of the digit
	                 int num = Character.getNumericValue(currentChar);
	                 
	                 // Append '1' characters based on the numeric value
	                 for (int j = 0; j < num; j++) {
	                	 buff.append('1');
	                 }
	             }
	             else {
	                 // Append non-digit characters directly
	            	 buff.append(currentChar);
	             }
	    }
	         System.out.println("appended string is: "+buff);
	    }
	    
	    public static void outPutOfProgram()
	    {

   	     {  
   	         for(int i=0; i<2; i++)  
   	         {  
   	             System.out.println("Hello");  
   	         }  
   	     }  
   	  
   	     
	    	     try  
	    	     {  
	    	         int i = 1/0;  
	    	         System.out.println("i = "+i);  
	    	     }  
	    	     catch(Exception e)
	    	     {System.out.println(e);}  
	    	/*     catch(ArithmeticException ex)
	    	     {System.out.println(ex);}   */
	    	     
	    	     
	    	 
	    }
	   

	
		
		
	

}
