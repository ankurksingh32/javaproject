package methods;

public class NonStaticMethod {

	public static void main(String[] args) {
		NonStaticMethod ref  = new NonStaticMethod();
		ref.add(1,2);
		mul(3,4);

	}
	
	public void add(int a,int b)
	// If i have created a parameterized method than i have to pass the arguments in method while calling from the main method 
	{
		int c=a+b;
		System.out.println("Addition of two numbers " +c);
	}
	public static int mul(int a,int b)
	{
	
		int c=a*b;
		System.out.println("Multiplication of number is " +c);
		return c;
	}

}
