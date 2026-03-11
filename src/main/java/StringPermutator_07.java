public class StringPermutator_07 {
    /*
    7. Input string: "cat"
    Print all possible permutations of the string and count them.

    ✅ Output:
    Permutations: cat, cta, act, atc, tac, tca
    Total permutations: 6
     */

    static int count = 0;

    public static void main(String[] args) {

        String input = "cat";
        char[] chars = input.toCharArray();

        System.out.print("Permutations: ");
        permute(chars, 0);

        System.out.println("\nTotal permutations: " + count);
    }

    public static void permute(char[] chars, int index) {

        if (index == chars.length) {
            if (count > 0) {
                System.out.print(", ");
            }

            System.out.print(new String(chars));
            count++;
            return;
        }

        for (int i = index; i < chars.length; i++) {

            // swap
            char temp = chars[index];
            chars[index] = chars[i];
            chars[i] = temp;

            permute(chars, index + 1);

            // swap back (backtracking)
            temp = chars[index];
            chars[index] = chars[i];
            chars[i] = temp;
        }
    }
}
