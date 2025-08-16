
public class StringRepitation {


	  public static void main(String[] args) {
	        String input = "aaabbccbbb";
	        int count = 1; // Start count at 1 for the first character
	        String result = ""; // Variable to store the final result

	        for (int i = 0; i < input.length() - 1; i++) {
	            if (input.charAt(i) == input.charAt(i + 1)) {
	                count++; // Increment count if consecutive characters are the same
	            } else {
	                result += input.charAt(i) + String.valueOf(count); // Append the character and its count
	                count = 1; // Reset count for the next sequence
	            }
	        }

	        // Append the last character and its count
	        result += input.charAt(input.length() - 1) + String.valueOf(count);

	        System.out.println(result); // Output the final result
	    }
	  
}
