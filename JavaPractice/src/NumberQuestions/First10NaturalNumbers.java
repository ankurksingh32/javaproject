package NumberQuestions;

public class First10NaturalNumbers {
	
	public void printNaturalNumbers() {
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Natural Numbers: 1,2,3,....10
		First10NaturalNumbers obj =new First10NaturalNumbers();
		System.out.println("First 10 natural numbers is ");
		obj.printNaturalNumbers();
				

	}

}
