package stringMethod;

public class CodePointAtMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "ankur";
		int result = str.codePointAt(0);
		System.out.println(result);
		int r1= str.codePointBefore(2);
		System.out.println(r1);

	}

}
