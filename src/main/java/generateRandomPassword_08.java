import java.util.Random;

public class generateRandomPassword_08 {
    /*
    8. Generate a random password with the following rules:

    Must be 8 characters long
    Must include at least:
        One uppercase letter
        One lowercase letter
        One numeric digit
        One special character
    ✅ Example Output: A9@hjs7K
    */
    public static void main(String[] args) {
        String passWord = generateRndmPassword(8);
        System.out.println(passWord);
    }

    public static String generateRndmPassword(int len) {
        String upperChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerChars = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "1234567890";
        String specialChars = "!@#$%&";
        String allChar = upperChars + lowerChars + numbers + specialChars;
        
        Random rnd = new Random();
        StringBuilder password = new StringBuilder(len);
        password.append(upperChars.charAt(rnd.nextInt(upperChars.length())));
        password.append(lowerChars.charAt(rnd.nextInt(lowerChars.length())));
        password.append(numbers.charAt(rnd.nextInt(numbers.length())));
        password.append(specialChars.charAt(rnd.nextInt(specialChars.length())));

        for (int i = 0; i < len - 4; i++) {
            password.append(allChar.charAt(rnd.nextInt(allChar.length())));
        }

        return password.toString();
    }

}
