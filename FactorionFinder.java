public class FactorionFinder {

    // Function to calculate factorial of a digit
    private int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Function to check if a number is Factorion
    public boolean isFactorion(int num) {
        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == num;
    }

    // Count how many factorions exist within a range
    public int countFactorions(int start, int end) {
        int count = 0;
        System.out.println("Factorion Numbers in range:");
        for (int i = start; i <= end; i++) {
            if (isFactorion(i)) {
                System.out.println(i);
                count++;
            }
        }
        return count;
    }
}
