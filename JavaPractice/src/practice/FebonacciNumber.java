package practice;

public class FebonacciNumber {
	public void febonacciSeries()
	{
		 int a=0;
		    int b=1;
		    System.out.print("Febonacci series is "+a+ " "+b);
		    int c;
		    for (int i=1;i<=10;i++)
		    {
		    	c=a+b;
		    	System.out.print( " "+ c);
		    	a=b;
		    	b=c;
		    	
		    }
			
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub  
		FebonacciNumber obj=new FebonacciNumber();
		obj.febonacciSeries();	
		

	}

}
