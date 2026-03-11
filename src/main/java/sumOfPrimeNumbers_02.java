public class sumOfPrimeNumbers_02 {
    /*
    2. Given an array:
    numbers[] = {11, 15, 2, 7, 6}
    Calculate the sum of all prime numbers in the array.
    ✅ Output: 20
     */
    public static void main(String[] args) {
        int[] numbers = {11, 15, 2, 7, 6};
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {

            int num = numbers[i];
            boolean isPrime = true;

            for (int j = 2; j <= (num / 2); j++) {
                if (num % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                sum += num;
            }
        }

        System.out.println(sum);
    }
}
