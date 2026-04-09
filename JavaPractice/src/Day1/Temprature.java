package Day1;

public class Temprature {
	

	public static void main(String[] args)
   {
		// TODO Auto-generated method stub
		convertfahrenheit(59);
		
		Temprature convert = new Temprature();
	    convert.convertcelsius(15f);
		//System.out.println("onverted temperature in fahrenheit is " +value);
   
	}
	
	public static void convertfahrenheit(float f)
	{
		//float f=59;
		float c;
		c=(f-32)*5/9;
		System.out.println("Converted temperature in celsius is c= " +c);
		
	}
	
	
	public void convertcelsius(float c)
	{
		//float c=15;
		float f;
        f=(c*9/5)+32;
		
		System.out.println("Converted temperature in celsius is " +f);
		
	}

}   
