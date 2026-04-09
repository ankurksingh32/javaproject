package Day1;

public class NestedLoop {

	public static void main(String[] args) 
	{
		// 1                         //Nested Loop
		// 1 2                       //for{
		// 1 2 3                     //for{
		// 1 2 3 4
		for(int i=4; i>=1; i--)
		{//outer loop : rows      i=1;
			for(int j=4; j>=i; j--) 
			{//inner loop :column   j=1 
				System.out.print(j);
			}//j++
			System.out.println( );
		}//i++

	}

}
