package StringQusetions;

public class CharacterCount {
	//Count character e
	public static void charCount(String str)
	{
	int count=0;
	for(int i=0; i<str.length();i++)
	{
		if(str.charAt(i)=='e')
		{
			count=count+1;
		}
		
	}
	System.out.println(count);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Determine";
		charCount(str);

	}

}
