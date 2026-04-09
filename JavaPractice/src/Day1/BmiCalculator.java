package Day1;

public class BmiCalculator {

	public static void main(String[] args)
	{
		float BMI=30.5f;
		if(BMI<=18.5f)
		{
			System.out.println("UnderWeight");
		}
		else if (BMI<24.9f)
		{
			System.out.println("Normal Weight");
		}
		else if (BMI<29.9f)
		{
			System.out.println("OverWeight");
		}
		else 
		{
			System.out.println("Obese");
		

	}

}
}
