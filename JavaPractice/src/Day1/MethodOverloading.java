package Day1;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(1,2);
		add(1,2,3);
		add(1.2f,3);

	}
	public static void add(int a,int b)
	{
		int c=a+b;
		System.out.println("addition of numbers= " +c);
	}
	//method is different in terms of number of parameters
	public static void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println("addition of numbers= " +d);
	}
	//method is different in terms of data type of parameters
	public static void add(float a,int b)
	{
		float c=a+b;
		System.out.println("addition of numbers= " +c);
	}
	

}
