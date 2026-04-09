package Day1;

public class IncomeTaxCalculator {

	public static void main(String[] args) 
	{
		int Income =2500000;
		int age=50;
		if(age<=60)
		{
			
		    if(Income<=250000)
		{
			System.out.println("User do dot have to pay any tax");
		}
		else if(Income<=500000)
		{
			System.out.println("User have to pay 5% tax");
		}
		else if(Income<=1000000)
		{
			System.out.println("User have to pay 20% tax");
		}
		else if(Income>1000000)
		{
			System.out.println("User have to pay 30% tax");
		}
		}
		else {
			System.out.println("User do not have to pay tax because they are senoir citezen");
		}
		}

}
