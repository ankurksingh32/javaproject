package Day1;

public class StringComprasion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=300;
		int b=300;
		if(a!=b)
		{
			System.out.println("A is not equal to B");
		}
		else 
			{
				System.out.println("A is equal to B");
			}
		//1st way
		String p="HELLO";
		String q="hello";
		if(p==q)
		{
			System.out.println("P is equal to Q");
		}
		else 
			{
				System.out.println("P is not equal to Q");
			}

		//2nd way - Case sensitive preferably
		if(p.equals(q))
		{
			System.out.println("P is equal to Q");
		}
		else 
			{
				System.out.println("P is not equal to Q");		
	}
		//3rd way - case insensitive
		if(p.equalsIgnoreCase(q))
		{
			System.out.println("P is equal to Q");
		}
		else 
			{
				System.out.println("P is not equal to Q");
}}}
