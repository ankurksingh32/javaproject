package Day1;

public class PalindromString {
//	static String  s="Madam";
	int a=10;
	public static boolean palindrom(String s) {
	String s1;
	
	
	 s= s.toLowerCase();
	 String rev ="";
	 for (int i = s.length() - 1; i >= 0; i--) {
         rev = rev + s.charAt(i);
     }
	 return s.equals(rev);
	 }
	public static void main(String[] args) {
	      
    
      // String s = "Madamass";
        boolean res = palindrom("Madamjhjh");

        if (res) {
            System.out.println("\"" + res + "\" is a palindrome.");
        } else {
            System.out.println("\"" + res + "\" is not a palindrome.");
        }
	}
	}
	
			
		
		
	
	

	