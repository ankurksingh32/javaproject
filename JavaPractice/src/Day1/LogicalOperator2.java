package Day1;

public class LogicalOperator2 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int a=10;
		int b=5;
		int c=20;
		
		// Logical AND
		 System.out.println(a<b && a++<c); //false
		 System.out.println(a); //10

		 //Bitwise
		 System.out.println(a<b && a++<c); //false
		 System.out.println(a); //11
	}

}
