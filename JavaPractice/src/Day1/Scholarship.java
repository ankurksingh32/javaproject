package Day1;

public class Scholarship {

	public static void main(String[] args) 
	{
		int marks=65;
		boolean ruralbackgroud =true;
		
		if(marks>=90) 
	
			{
				System.out.println("Student will get full Scholarship");
			}
			
		if(marks>=75 && marks<=89) 
		{
			if(ruralbackgroud==true)
			{
				System.out.println("Student will get 50% Scholarship and additional 10% scholarship ");
			}
			
		else //If Student is from Urban
			{
				System.out.println("Student will get only 50% Scholarship");
			}}
			
		if(marks>=60 && marks<=74 ) 
			{
				if(ruralbackgroud==true)
				{
					System.out.println("Student will get 25% Scholarship and additional 10% scholarship ");
				}
				
			else //If Student is from Urban
				{
					System.out.println("Student will get only 25% Scholarship");
				}
			}
	}
}
	
//		if(ruralbackgroud==true)
//		{
//		if(marks>=90)
//		{
//			System.out.println("Student will get full Scholarship ");
//		}
//		else if(marks>=75)
//		{
//			System.out.println("Student will get 50% Scholarship and additional 10% scholarship");
//		}
//		else if(marks>=60)
//		{
//			System.out.println("Student will get 25% Scholarship and additional 10% scholarship");
//		}
//		}
//		else 
//		{
//			System.out.println("Student will get No Scholarship");
//		}
		
	
		


