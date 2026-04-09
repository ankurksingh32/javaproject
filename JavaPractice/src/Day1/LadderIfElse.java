package Day1;

public class LadderIfElse {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		//>9= a+
		//>=75 a
		//>=60 b
		//>=50 c
		// <50 f
		
		int marks=85;
		//System.out.println("PLEASE ENTER YOUR MARKS", + marks);
		if(marks>=90)
		{
			System.out.println("Your grade is A+");
			
		}
		else if(marks>=75)
		{
			System.out.println("Your grade is A");
		}else if(marks>=60)
		{
			System.out.println("Your grade is B");
		}else if(marks>=50)
		{
			System.out.println("Your grade is C");
		}else
		{
			System.out.println("Your grade is F");
		}

	}

}
