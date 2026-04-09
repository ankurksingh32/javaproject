package StringQusetions;

public class CountVowels {
	public static void vowelCount(String str)
	{
		
		int count=0;
		for (int i=0;i<str.length();i++)
		{
			char c=str.charAt(i);
			if(c == 'A' || c == 'a'||c =='e'||c =='i'||c =='o'||c =='u' )
			{
				count++;
			}
		}
		System.out.println("No of vowels in String is : " +count);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ankur Kumar Singh";
		System.out.println("Enter the string: " +str);
		vowelCount(str);
	}

}
