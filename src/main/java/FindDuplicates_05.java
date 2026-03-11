public class FindDuplicates_05 {
    /*
    5. Given an array:

    numbers[] = {1, 2, 3, 4, 4, 5, 6, 6, 7}

    Return only the repetitive elements.

    ✅ Output:4, 6
     */
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 4, 5, 6, 6, 7};
        String duplicateNumbers = "";

        for (int i = 0; i < numbers.length; i++) {

            boolean alreadyCounted = false;
            int num = numbers[i];

            for (int j = 0; j < i; j++) {

                if (numbers[j] == num) {
                    alreadyCounted = true;
                }
            }

            if (alreadyCounted) {
                if (duplicateNumbers.isEmpty()) {
                    duplicateNumbers = String.valueOf(num);
                } else {
                    duplicateNumbers += ", " + num;
                }
            }

        }

        System.out.println(duplicateNumbers);
    }


}
