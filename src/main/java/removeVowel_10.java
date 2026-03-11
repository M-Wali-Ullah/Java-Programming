import java.util.Scanner;

public class removeVowel_10 {
    /*
    10. Remove all vowels from a string.
    Input: "I am a SQA Engineer"
    ✅ Output: m sq ngnr
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: "); // Like "I am a SQA Engineer"
        String userInput = sc.nextLine();
        //Replace vowel
        String inputWithoutVowel = userInput.toLowerCase().replaceAll("[aeiouAEIOU]", "").replaceAll("\\s+", " ").trim();
        System.out.println(inputWithoutVowel);
    }
}
