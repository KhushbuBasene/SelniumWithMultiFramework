package JavaBrushUpPart1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Prog {
	
	
	
	public static void main(String[] args)
	{
		
		int[] it= {1,2,3,4,5};
		
		int k=0;
		for(int i=0;i<it.length;i++)
		{
			k=k+it[i];
			
		}
		System.out.println(k);
		
		String nu=String.valueOf(k);
		String [] st=nu.split("");
		int a=Integer.valueOf(st[0]);
		int b=Integer.valueOf(st[1]);
		System.out.println(a+b);
		
		//Reverse String
		
		String name="Khushbu Nagpure";
		
		for(int i=name.length()-1;i>=0;i--)
		{
			
			System.out.print(name.charAt(i));
		}
		
		String[] arr1=name.split(" ");
		for(int i=0;i<arr1.length;i++)
		{
			String rev = " ";
			for(int j=arr1[i].length()-1;j>=0;j--)
			{
				rev=rev+arr1[i].charAt(j);
			}
			System.out.print(rev);
		}
		
		
		
		
		///find Duplicate
		
		
		
/*		HashSet<Object> set=new HashSet<Object>();
		char[] ch=name.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
		if(set.add(ch[i])==false);
		{
		System.out.println(ch[i]);
		}
		}*/
		
	HashSet<Object> set=new HashSet<Object>();
		
	//	ArrayList<Object> list=new ArrayList<Object>();
		char[] ch=name.toCharArray();
		for(char c:ch)
		{
		
			if(	set.add(c)==false)
				{
				System.out.println("Duplicate using HashSet is: "+c);
		//	list.add(i);
				}
	}
		
		
		
		
		HashMap<Character,Integer> map=new HashMap<Character,Integer>();
		for(char i:ch)
		{
			if(map.containsKey(i))
			{
			int j	=map.get(i);
			map.put(i, j+1);
			}
			else
			{
				map.put(i, 1);
			}
		}
		System.out.println("map: " +map);
		//
		int []nums = {1,1,0,1,1,1};
		int temp=0;//1
		for(int i=0;i<nums.length;i++)
		{
		for(int j=i+1;j<nums.length;j++)
		{

		if(nums[i]==nums[j])
		{
			temp++;
		}

		else
		{
		if(nums[i]!=nums[j])
		{
		temp=0;

		}
		}

		}

		}
		System.out.println(temp);

	}}
