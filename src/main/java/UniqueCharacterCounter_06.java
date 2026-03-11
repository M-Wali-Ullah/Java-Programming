import java.util.Scanner;

public class UniqueCharacterCounter_06 {
    /*
    6. Input string: "abcaabbcc"
    Print all unique characters and their total count.

    ✅ Output:
    Unique characters: a, b, c
    Total unique characters: 3
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");

        String inputByUser = sc.nextLine();

        String uniqueStrings = "";

        for (int i = 0; i < inputByUser.length(); i++) {
            char ch = inputByUser.charAt(i);
            if (uniqueStrings.indexOf(ch) == -1) {
                uniqueStrings += ch;
            }
        }

        System.out.print("Unique characters: ");
        for (int i = 0; i < uniqueStrings.length(); i++) {
            System.out.print(uniqueStrings.charAt(i));
            if (i < uniqueStrings.length() -1) {
                System.out.print(", ");
            }
        }

        System.out.println("\nTotal unique characters: " + uniqueStrings.length());
    }
}
