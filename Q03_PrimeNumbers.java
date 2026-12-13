public class Q03_PrimeNumbers {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    static void printPrimes(int a, int b) {
        System.out.print(a + ", " + b + " -> ");
        for (int i = a; i <= b; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        printPrimes(10, 30);
        printPrimes(1, 10);
        printPrimes(20, 40);
    }
}
