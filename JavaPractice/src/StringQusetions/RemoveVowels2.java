package StringQusetions;

public class RemoveVowels2 {
	static String str="Ankur Kumar Singh";
    static String rem="";
	
    public static void main(String[] args) {
		// TODO Auto-generated method stub
    	
    	removeVowel2(str);

		
	}

        public static void removeVowel2(String str)
	{
		for(int i=0; i<str.length();i++)	
		{
			char c =str.charAt(i);
			if(c !='a'&& c !='e'&& c !='i'&& c !='o'&& c !='u' && c!='A' )
			{
				 rem=rem+c;		
			}
		}
		System.out.println(rem);

	}
}
