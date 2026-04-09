package loops;

public class ForEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    // for each loop: traversing through array
		 int arr[]= {1,2,3,4,5,6,7,9,8,10};
		 String arr2[] = {"Ankur","Kumar","Singh"};
		 for(String i1 : arr2)
		 {
			 System.out.print(i1+ "\n");
		 }
		Object arr1[]= {1,'a',"Ankur",4,5,6,'r',9,8,10};
	    for (Object i:arr)
	    {
	    	System.out.println(i);
	    }

	}

}
