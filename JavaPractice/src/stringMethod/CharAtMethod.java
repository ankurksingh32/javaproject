package stringMethod;

public class CharAtMethod {

	public static void main(String[] args) {
          String str = "Ankur";
          char result = str.charAt(2); //returns the value at specific index
         // IndexOutOfBoundsException - if index is negative or not in range of the specified string
          System.out.println(result);


	}

}
