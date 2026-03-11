import java.util.Scanner;

public class checkIfBinary_11 {
    /*
    11. Check if a given string is a valid binary number (only contains 0 and 1).

    Example 1: "1001" → ✅ true
    Example 2: "2001" → ❌ false
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: "); // Like "1001" or "2001"
        String userInput = sc.nextLine();
        System.out.println(isBinary(userInput));
    }

    public static boolean isBinary(String str) {
        for (char c : str.toCharArray()) {
            if (c != '0' &&  c != '1') {
                return false;
            }
        }
        return true;
    }
}
