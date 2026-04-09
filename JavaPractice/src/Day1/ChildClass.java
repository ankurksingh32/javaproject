package Day1;

public class ChildClass extends ParentClass {
	
	String name="Ankur";
	String address ="Varanasi";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildClass obj1 = new ChildClass();
		System.out.println(obj1.age);
		//System.out.println(age);// Static variable of the parent class
		//parentClassAdd(34,45); //static method
		obj1.parentClassAdd(34, 45);

	}

}
