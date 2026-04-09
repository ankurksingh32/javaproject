package NumberQuestions;

public class FactorialOfNumber {
	int n;
	public static void factorial(int n)
	{
		//factorial of 4=4*3*2*1
		int fact=1;
		for (int i=n;i>=1;i--)
		{
			fact=fact*i;//4
		}
		System.out.println("Factorial of numbers is : "+fact);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        factorial(5);

	}
}
