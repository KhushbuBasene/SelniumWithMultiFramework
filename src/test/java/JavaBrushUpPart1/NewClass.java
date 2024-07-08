package JavaBrushUpPart1;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class NewClass {

	public static void main(String args[]) {
		NewClass m = new NewClass();
		System.out.println(m.fun());
		num();

		//to fetch the Vowels from String and its occurance
		String n = "A common question that I've seen people asking in QA interviews is this - Find all the vowels in a string.";
		System.out.println(n.replaceAll("[^aeiouAEIOU]", ""));

		String v = n.replaceAll("[^aeiouAEIOU]", "");
		char[] ch = v.toCharArray();
		Map<Character,Integer> map=new HashMap<Character,Integer>();
		for(char i:ch)
		{
			if(map.containsKey(i))
			{
				int no=map.get(i);
				map.put(i, no+1);
			}
			else
			{
				map.put(i, 1);
			}
		}
		System.out.println("Duplicates from String is: "+map);

		String str = "This is a Naveen Automation Labs string";
		String vowels = str.chars().filter(c -> "aeiouAEIOU".indexOf(c) >= 0).mapToObj(c -> String.valueOf((char) c))
				.collect(Collectors.joining());
		System.out.println(vowels);
		
		//to get current date 
		
		Calendar calender= Calendar.getInstance();
		int date=calender.get(Calendar.DAY_OF_MONTH);
		System.out.println("curent date is: "+date);
		
		Date dat=new Date();
		System.out.println("current date is: "+dat.getDate());
		
		 System.out.println(java.time.LocalDateTime.now()); 
		 
		  // creating a new object of the class Date  
		    java.util.Date date1 = new java.util.Date();    
		    System.out.println(date1);

	}

	int fun() {
		return 20;
	}

	static void num() {
		int[] nums = { 1, 1, 0, 1, 1, 1 };
		int temp = 0;// 1
		for (int i = 0; i < nums.length; i++) {
			for (int j = i + 1; j < nums.length; j++) {

				if (nums[i] == nums[j])
					temp++;

				else {
					if (nums[i] != nums[j]) {
						temp = 0;

					}
				}
			}

		}
		System.out.println(temp);
	}

}