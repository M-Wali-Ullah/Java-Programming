import java.util.Scanner;

public class RemoveSpecialCharacters_09 {
    /*
    9. Remove all special characters from a string.
    Input: "s@atur!day"
    ✅ Output: saturday
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: "); //like s@atur!day
        String inputByUser = sc.nextLine();
        //Replacing everything except a-z and A-Z
        String processedStr = inputByUser.replaceAll("[^a-zA-Z]", "");
        System.out.println(processedStr);

    }
}
