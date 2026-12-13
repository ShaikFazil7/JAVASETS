public class Q04_ArmstrongNumber {
    static boolean isArmstrong(int n) {
        int digits = 0;
        int temp = n;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        int sum = 0;
        temp = n;
        while (temp > 0) {
            int d = temp % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) power = power * d;
            sum = sum + power;
            temp = temp / 10;
        }
        return sum == n;
    }
    public static void main(String[] args) {
        int[] tests = {153, 370, 123};
        for (int i = 0; i < tests.length; i++) {
            if (isArmstrong(tests[i]))
                System.out.println(tests[i] + " -> Armstrong");
            else
                System.out.println(tests[i] + " -> Not Armstrong");
        }
    }
}
