package Day1;

public class Constructor1 {
	
	String name;
	int age;
	Constructor1(String name, int age){
		this.name =name;
		this.age = age;
	}
	
	
	Constructor1()
	{
		System.out.println("this is a defaut constructor");
	}
	
	public void displayInfo()
	{
		System.out.println("name is "+ name);
		System.out.println("age is "+ age);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructor1 obj2 =new Constructor1("Ankur",20);
		obj2.displayInfo();
		
		Constructor1 obj3 =new Constructor1("Arun",21);
		obj3.displayInfo();
	}

}
