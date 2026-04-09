package NumberQuestions;

public class TableOfNumber {
	int a; 
	public static void table(int a)
	{
		
	//4 = 10*1,10*2
		for(int i=1;i<=10;i++)
			
		{
			System.out.println(i*a);
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Table of numbers is :");
		table(5);

	}

}
