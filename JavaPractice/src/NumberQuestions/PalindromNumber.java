package NumberQuestions;

public class PalindromNumber {
	static int num=121;
	public static void PalindromNum()
	{
	
		int rev=0;
		int rem;
		int orignalnum=num;
		 while(num!=0)
		 {
		rem=num%10;
		rev=rev*10+rem;       
		num=num/10;
		 }
		 
		 if(orignalnum==rev)
		 {
			 System.out.println("palindrom");
		 }
		 else
		 {
			 System.out.println("Not Palindrom");
		 }
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		PalindromNum();
	}

}
