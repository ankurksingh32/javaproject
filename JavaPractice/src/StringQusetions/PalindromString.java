package StringQusetions;

public class PalindromString {
	String str="madam";
	String rev="";
	public void checkPalindrom()
	//1235
	{
		//checkPalindrom : madam
		
		for (int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("Reverse of string is : "+rev);
		
	
		if(str.equals(rev))
		{
			System.out.println("Palindrom String");
		}
		else
		{
			System.out.println("Not Palindrom");
		}
	}

	public static void main(String[] args) 
	{
		PalindromString palindrom = new PalindromString();
		palindrom.checkPalindrom();
		
	}

}
