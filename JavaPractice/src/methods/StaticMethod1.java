package methods;

public class StaticMethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          add(1,2);
          mul(2,3);
	}
	
	public static void add(int a, int b) //User defined static method || int a ,int b parameters
	// If i have created a parameterized method than i have to pass the arguments in method while calling from the main method 
	{		
		   int c=a+b;
		System.out.println("Addition of two numbers is " +c);
	
		
	}
	public static int mul(int a,int b)
	{
		int c=a*b;
		System.out.println("Multiplication of number is " +c);
		return c;
	}


}
