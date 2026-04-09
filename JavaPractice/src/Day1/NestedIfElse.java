package Day1;

public class NestedIfElse {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int age =20;
		int weight =40;
		//outer if condition
		if (age>=20)
		{
			//Inner if condition
			if(weight>=55)
			{
				System.out.println("You are eligible for trip");
				//inner else
			}
			else {
				System.out.println("You are not eleigible for trip because weight is less than 55");
			}
			//outer else
		}else{
			System.out.println("You are not eleigible for trip because weight is less than 20");
		}

	}

}
