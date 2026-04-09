package StringQusetions;

public class RemoveSpaces {
	static String str="Ankur Kumar Singh";
	static String rem="";
	public static void spaceRemove(String str)
	{
		for (int i=0;i<str.length();i++)
		{
			char b=str.charAt(i);
			if(str.charAt(i)!=' ')
			{
				rem+=b;//AnkurkumarSing
			
			}
//			else {
//			System.out.println("false");
//			}
		}
		System.out.println("String after space removal : "+rem);
		
	}

	public static void main(String[] args) {
		spaceRemove(str);


	}

}
