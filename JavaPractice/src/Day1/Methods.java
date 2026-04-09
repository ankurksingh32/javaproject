package Day1;

public class Methods {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		//add3(6.6f,4); //Static Method Calling || 3,8 are arguments
//		add(23,56);
//		add2(8.9f,8);
		
		int product=mul(4,5);
		System.out.println("Product of two digits is  " +product);
//		System.out.println(8);
//		Methods obj = new Methods();
//		obj.add1();

	}
	
//	public static void add(int a, int b) //User defined static method || int a ,int b parameters
//	{
//		int a=8;
//		int b=9;
//		int c=a+b;
//		System.out.println("Addition of two numbers is " +c);
//		//return a;
//		
//	}
//	
//	
//	public static void add2(float a, int b) //User defined static method || int a ,int b parameters
//	{
////		int a=8;
////		int b=9;
//		float c=a+b;
//		System.out.println("Addition of two numbers is " +c);
//		//return a;
//		
//	}
//	
//	public static void add3(float a, int b) //User defined static method || int a ,int b parameters
//	{
////		int a=8;
////		int b=9;
//		float c=a-b;
//		System.out.println("Substraction of two numbers is " +c);
//		
//		
//	}
//	
	public void add1()
	{
		int a=7;
		int b=5;
		System.out.println(a);
		
	}
	public static int mul(int a, int b) //User defined static method || int a ,int b parameters
	{
//		float a=8;
//		int b=9;
		int c=a*b;
		return c;
		
		
		
	}
	


}
