package StringQusetions;

public class RemoveVowels 
{
	
	public static void main(String[] args) {

		String str = "Ankur Kumar Singh";
        str = str.replaceAll("[aeiou]", ""); 
        System.out.println("String after removing vowel : "+str);	

				

	}
	
	public static String remVowel1(String str)
	{
				return str.replaceAll("[aeiouAEIOU]", "");
	
	
}
	}


	


