package stringBuilderBuffer;

public class StringBuilder12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       // StringBuffer and StringBuilder are both used to create mutable sequences of characters 
		//Mutable means:  they allow modifications to the character sequence without creating new objects
		//String is immutable class
		//	Methods in String Builder/Buffer class
		//Append ,reverse, substring, replace, insert, delete, charAt, Length, IndexOf
		
		StringBuilder str = new StringBuilder("Ankur");
		str.append(" Singh");
		System.out.println(str);
		
		 // Converting StringBuilder to String
        String str1 = str.toString();
        System.out.println(str1);
        
        //Reverse the string
        System.out.println(str.reverse());
        //length of stringBuilder object
        System.out.println(str.length());
        
        //Replace string
        StringBuilder replace =str.replace(6, 11, "Kumar");
        System.out.println(replace);
		
		

		
		
		
		
		
	}

}
