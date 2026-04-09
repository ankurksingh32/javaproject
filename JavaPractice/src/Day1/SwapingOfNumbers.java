package Day1;

public class SwapingOfNumbers {

	public static void main(String[] args) 
	{
		
		
		 swap(12,65);
	
			

	}
	public static void swap(int a, int b)
	{
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a);
		System.out.println(b);
	}
	

}