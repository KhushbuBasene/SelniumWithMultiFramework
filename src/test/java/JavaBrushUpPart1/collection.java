package JavaBrushUpPart1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.*;

public class collection {

	public static void main(String[] args) {
		ArrayListClass();
		SetClass();
		HashMap();
	}

	public static void ArrayListClass() {

		ArrayList<String> list = new ArrayList<String>();

		list.add("khushbu");
		list.add("pravin");
		list.add("pravik");
		list.add("nagpure");
	    System.out.println(list.addAll(list)); ///adding again the same values
		System.out.println(list.contains("pravik"));
		System.out.println(list.size());
		System.out.println(list.get(0));
		System.out.println(list);
		list.remove("khushbu");
		System.out.println(list);
		list.removeAll(list);
		System.out.println(list);
		System.out.println(list.indexOf(list));
		//System.out.println(list.get(0)); indexOUtOfBoundException
		list.addAll(list);
		
		list.add("khushbu");
		list.add("pravin");
		list.add("pravik");
		list.add("nagpure");
		
		System.out.println(" for loop********************************");
		//how to iterate a list
		
		//using for loop
		
		for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i));
		}
		
		System.out.println(" enhance for loop********************************");
		
		//using enhance for loop
		
		for(String a:list)
		{
			System.out.println(a);
		}
		
		System.out.println("Iterator********************************");
		
		//using Iterator
		
		Iterator<String>a=list.iterator();
		
		while(a.hasNext())
		{
		System.out.println(a.next());
		}
		
		System.out.println("Lambda expression********************************");
		
		//using Lambda Streams
		
		list.forEach(System.out::println);
		
		System.out.println("Lambda Streams********************************");
		
		list.stream().forEach(kh->System.out.println(kh));
	}
	
	public static void SetClass()
	{
		HashSet<String> set =new HashSet<String>();
		
		set.add("khush");
		set.add("bunty");
		set.add("shree");
		set.add("nagpure");

	    System.out.println(set.addAll(set)); ///adding again the same values
		System.out.println(set.contains("shree"));
		System.out.println(set.size());
		//System.out.println(set.get(0)); not available in set
		System.out.println(set);
		set.remove("khush");
		System.out.println(set);
		set.removeAll(set);
		System.out.println(set);
		//System.out.println(set.indexOf(set)); not available in set
		//System.out.println(set.get(0)); indexOUtOfBoundException
		set.addAll(set);
		
		
		set.add("khush");
		set.add("bunty");
		set.add("shree");
		set.add("nagpure");
		
		System.out.println(" for loop********************************");
		//how to iterate a set
		
		//using for loop: can't use
		
	/*	for(int i=0;i<set.size();i++)
		{
			System.out.println(set.get(i));
		}*/
		
		System.out.println(" enhance for loop********************************");
		
		//using enhance for loop
		
		for(String a:set)
		{
			System.out.println(a);
		}
		
		System.out.println("Iterator********************************");
		
		//using Iterator
		
		Iterator<String>a=set.iterator();
		
		while(a.hasNext())
		{
		System.out.println(a.next());
		}
		
		System.out.println("Lambda expression********************************");
		
		//using Lambda Streams
		
		set.forEach(System.out::println);
		
		System.out.println("Lambda Streams********************************");
		
		set.stream().forEach(kh->System.out.println(kh));
		
	}
	
	public static void HashMap()
	{
		HashMap<Integer, String> map=new HashMap<Integer, String>();
		
		map.put(1,"khush");
		map.put(2, "shree");
		map.put(3, "bunty");
		map.put(4, "nagpure");
		
		System.out.println(map.size());
		System.out.println(map.containsKey(1));
		System.out.println(map.isEmpty());
		System.out.println(map.replace(1, "nobody"));
		
		
		//print Key and Value 
		System.out.println(map.entrySet());
		
		//print Only Key
		System.out.println(map.keySet());
		
		//print only Value
		System.out.println(map.values());
		
		//Iterate HashMap using KeySet
		
		Iterator<Integer> it=map.keySet().iterator();
		
		while(it.hasNext())
		{
			int key=it.next();
			String value=map.get(key);
			System.out.println(key);
			System.out.println(value);
		}
		
		//Iterate HashMap using EntrySet
		
		Iterator<Entry<Integer, String>> it1=map.entrySet().iterator();
		
		while(it1.hasNext())
		{
			Entry<Integer,String> en=it1.next();
			
			System.out.println(en.getKey());
			System.out.println(en.getValue());
		}
		
		//Iterate using for Each
		
		map.forEach((k,v)-> System.out.println(k+ v));
		map.forEach((k,v) -> System.out.println("Company: "+ k + ", Net worth: " + v));     
		
		
	}
	
	
}
