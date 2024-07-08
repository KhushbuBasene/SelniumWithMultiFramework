package JavaBrushUpPart1;

public class Arrays_ForLoop {
	
	
	public static void main(String[] args)
	{
		
		//Arrays: collection of same data type variables
		
		//1st way to declare array
		int [] arr=new int[5];
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		arr[4]=5;
		
		//2nd way to declare array
		int[] arr2= {6,7,8,9};
		
		System.out.println("Index 2 of array is: " +arr2[1]);
		
		//Iterate Array
		//Index start from 0, Length starts from 1
		
		for(int i=0;i<arr2.length;i++)
		{
			System.out.println("The value of Array at index" +i+ "is: " +arr2[i]);	
		}
		
		//ArrayIndexOutOfBoundsException
		
		/*for(int i=0;i<=arr2.length;i++)
		{
			System.out.println("The value of Array at index" +i+ "is: " +arr2[i]);	
		}*/
		
		String [] arr3= {"khushbu","pravin","pravik"};
		for(int j=0;j<arr3.length;j++)
		{
			System.out.println(arr3[j]);
		}
		
		//Enhanced For loop
		
		String[] city= {"pune","mumbai","gondia","canada","us"};
		
		for(String a: city)
		{
			System.out.println("City name via enhanced for loop is: "+a);
		}
		
	}

}


class arrayConfusion
{

public static void main(String[] args)
{
	int iArr[] = { 100, 200, 300, 400, 500 };

	for (int i = 0; i < 5; i++)
	{
		System.out.print(iArr[i]);
	}
	
	System.out.println();
	
	//or
	
	for (int i = 0; i <=4; i++)
	{
		System.out.print(iArr[i]);
	}

	System.out.println();
	
	//or
	
	for (int i = 0; i <=iArr.length-1; i++)
	{
		System.out.print(iArr[i]);
	}

	System.out.println();
	
	//or
	
	for (int i = 0; i <iArr.length; i++)
	{
		System.out.print(iArr[i]);
	}

	System.out.println();
}

}
