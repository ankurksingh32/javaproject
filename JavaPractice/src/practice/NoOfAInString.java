package practice;

public class NoOfAInString {

	public static class CountA {

	    public static void main(String[] args) {
	        String str = "This is a sample string with a and A.";
	        int count = countOccurrences(str, 'a');
	        count += countOccurrences(str, 'A');
	        System.out.println("The character 'a' or 'A' appears " + count + " times in the string.");
	    }

	    public static int countOccurrences(String str, char target) {
	        int count = 0;
	        for (int i = 0; i < str.length(); i++) {
	            if (str.charAt(i) == target) {
	                count++;
	            }
	        }
	        return count;
	    }
	}
}
