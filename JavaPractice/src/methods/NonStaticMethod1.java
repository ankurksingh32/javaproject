package methods;

public class NonStaticMethod1 {
	public static void main(String[] args) {
		NonStaticMethod1 ref  = new NonStaticMethod1();
	
		ref.add();
		ref.mul();		

	}
	
	public  void add()
	// If i have created a non parameterized method than i do not have to pass the arguments in method while calling from the main method 
	{
		int a=1;
		int b=2;
		int c=a+b;
		System.out.println("Addition of two numbers " +c);
		
	}
	public  int mul()
	{
		int a=3;
		int b=4;
		int c=a*b;
		System.out.println("Multiplication of number is " +c);
		return c;
	}

}
