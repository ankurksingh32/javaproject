package NumberQuestions;

public class AddOfNumbers {

	public int add(int a,int b) {
//	int a=10;
//	int b=20;
	int c=a+b;
	System.out.println("Addition of numbers is " +c);
	return  c;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int a=10;
//		int b=20;
//		int c=a+b;
//		System.out.println("Addition of numbers is " +c);
		AddOfNumbers obj =new AddOfNumbers();
		obj.add(10,20);
				

	}

}
