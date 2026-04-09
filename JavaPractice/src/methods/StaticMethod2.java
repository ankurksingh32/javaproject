package methods;

public class StaticMethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          add();
          mul();
	}
	
	public static void add() //User defined static method || 
	// If i have created a non parameterized method than i do not have to pass the arguments in method while calling from the main method 
	{		
		   int a=1;
		   int b=2;
		   int c=a+b;
		System.out.println("Addition of two numbers is " +c);
	
		
	}
	public static int mul()
	{
		int a=3;
		int b=4;
		int c=a*b;
		System.out.println("Multiplication of number is " +c);
		return c;
	}
	

}
