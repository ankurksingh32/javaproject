package StringQusetions;

public class TotalWordsInString {
	static int count=1;
	static String str="I love my country";
	public static void wordsInString(String str)
	{
		for(int i=0;i<str.length()-1;i++)
		{
			if((str.charAt(i)==' ') && (str.charAt(i+1)!=' '))
			{
				count++;
			}
		}
		System.out.println("No of words in string :" +count);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		wordsInString(str);

	}

}
