package NumberQuestions;

public class first10NaturalNumbersinReverseOrder {

	public void printNaturalNumbersinReverseOrder() {
		int i;
		for(i=10;i>=1;i--)
		{
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Natural Numbers: 1,2,3,....10
		first10NaturalNumbersinReverseOrder obj =new first10NaturalNumbersinReverseOrder();
		System.out.println("First 10 natural numbers in reverse order ");
		obj.printNaturalNumbersinReverseOrder();
				

	}
}
