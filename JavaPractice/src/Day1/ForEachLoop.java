package Day1;

public class ForEachLoop {

	public static void main(String[] args) 
	{
		int a[]= {1,2,3,4,5,6,7,8,9,10};
		//System.out.println(a[0]);
		//for each has read only access that is it cannot modify the elements of the array
		for(int num: a)
		{                            // num=1/ 2
			System.out.println(num); //1
			                         //2
		}

	}

}
