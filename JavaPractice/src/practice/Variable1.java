package practice;

public class Variable1 {
	static int a=10; 	//20
	int b=11;
	
	public void add() {
		
		int c=a+b;
		   
		System.out.println(c);
	
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Variable1 obj =new Variable1();
		obj.a=20;
		obj.b=12;
		System.out.println(obj.b);
		
		
		obj.add();
		Variable1 obj1 =new Variable1();
		obj.b=10;   
		System.out.println(obj.b);
		obj.add();
	
	}

}
