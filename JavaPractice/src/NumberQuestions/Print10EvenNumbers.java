package NumberQuestions;

public class Print10EvenNumbers {

	public void print10EvenNumbers() {
		int i;
		for(i=2;i<=20;i++)
		{
			if(i%2==0) {
			System.out.println(i);
		}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Natural Numbers: 1,2,3,....10
		Print10EvenNumbers obj =new Print10EvenNumbers();
		System.out.println("First 10 even numbers are ");
		obj.print10EvenNumbers();
				

	}
}
