package StringQusetions;

public class ReverseOfString {
	
	
	public String reverseString() {
		String str1 ="Ankur Kumar Singh";
		String str2="";
		
		for(int i=str1.length()-1; i>=0; i--)
		{
			str2+=str1.charAt(i);
		}
		System.out.println(str2);
		System.out.println(str2.length());
		return str2;
		
		
		
	}

	public static void main(String[] args) {
		
		/*StringBuilder str =new StringBuilder("Ankur Kumar Singh");
		System.out.println(str.reverse());
		System.out.println(str.length());*/
		
		ReverseOfString revs= new ReverseOfString();
		revs.reverseString();
		//reverseString();
		
		
		

	}

}
