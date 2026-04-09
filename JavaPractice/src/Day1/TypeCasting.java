package Day1;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Widening Casting
		int a=10;   //10ml
		double b=a;  //1000ml
		System.out.println(a);
		System.out.println(b);
		
		//Narrowing Casting : Manually/ Explicit type casting
		double c=20.899;  //1000ml
		int d=(int)c;      //10ml
		System.out.println(d); //it doesn't round off,it takes the integer part
		System.out.println(c);
		
		
		//special case this case has to be avoided
		int a2=257;  //In case you have exceed the range of the datatype 257%256
		byte b2=(byte)a2;  //257%256   256 is the range of the byte
		System.out.println(b2);

	}

}
