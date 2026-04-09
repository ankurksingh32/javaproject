package Day1;

public class LogicalOperator {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		//boolean a= true; //1
		// false :0
		int a=10;
		int b=5;
		int c=20;
		
		System.out.println(a);
		
		// AND checks 2 conditions && : It dosen't check the second condition if first condition is false
		
		// T  T => T
		// T  F => F
		// F  T => F
		// F  F => F
		
		// OR checks 2 conditions ||
		
				// T  T => T
				// T  F => T
				// F  T => T
				// F  F => F
		
		// bitwise & : it always checks both conditions

         System.out.println(a<b && a<c);
         System.out.println(a<b || a<c);
         System.out.println(a>b && a<c);
	}

}
