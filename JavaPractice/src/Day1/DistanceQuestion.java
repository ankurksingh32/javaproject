package Day1;

public class DistanceQuestion {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		// 20 km/hr => m/s =5/18
		//m/s to km/hr =>18/5
		meterPsecTokmPhr(56.7f);
	

	}
	
	public static void meterPsecTokmPhr(float speedInMps)
	{
		float speedInkmph = speedInMps*(18/5);
		System.out.println("The given value "+ speedInMps + " in m/sec after conversion to km/hr is "+ speedInkmph);
	}
	
	public static void KmPhrtoMeterPsec(float speedInKmph)
	{
		float speedInMps = speedInKmph*(5/18);
		System.out.println("The given value "+ speedInKmph + " in m/sec after conversion to km/hr is "+ speedInMps);
	}
	
	
	

}
