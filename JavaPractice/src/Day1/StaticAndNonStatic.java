package Day1;

public class StaticAndNonStatic {
	static int a=7; //static variable
	int b=8; //Global variable

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int c=10;  //Local variable
		// System.out.println(b);
		System.out.println(a); // 7
	    // b=10;
		
		StaticAndNonStatic sanc =new StaticAndNonStatic(); //Object Creation
		int b=10;
		sanc.b=10;
		sanc.a=80;
		System.out.println(sanc.b);// Non- static variable calling
		System.out.println(b);
		
		StaticAndNonStatic sanc1 =new StaticAndNonStatic();
		sanc1.b=19;
		System.out.println(sanc.b);
		System.out.println(sanc1.b);
		System.out.println(a);
		
		add();
		
	//	add1();
		

	}
	
	public static void add() // Static method
	{
		
	}
	
	public void add1() //non static method
	{
		
	}

}
