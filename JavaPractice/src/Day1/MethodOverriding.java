package Day1;

public class MethodOverriding extends MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(5,6);

	}
	
	public static void add(int a,int b)
	{
		int c=a+b;
		System.out.println("addition of numbers in child class= " +c);  
	}

}

