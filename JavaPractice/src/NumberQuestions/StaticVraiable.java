package NumberQuestions;

public class StaticVraiable {
	
	    static int count = 1; // Static/Class variable 
	    int instanceCount = 1; // Instance variable

	    public StaticVraiable() {
	        count++;//2,3
	        instanceCount++;//2
	    }
	  

	    public static void main(String[] args) {
	    	StaticVraiable obj1 = new StaticVraiable();
	    	StaticVraiable obj2 = new StaticVraiable();

	        System.out.println(count); 
	        System.out.println("Instance count (obj1): " + obj1.instanceCount); //2
	        System.out.println("Instance count (obj2): " + obj2.instanceCount); //2
	    }

		

}
