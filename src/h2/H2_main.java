package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 299;
        int digits = 0;
        int[] a = new int[9];

        if (n == 0) {
            digits = 1;
        } else {
            int temp = n;
            while (temp > 0) {
                digits++;
                temp /= 10;
            }
        }
        int index = 8;
        int number = n;

        if (number == 0) {
            a[index] = 0;
        } else {
            while (number > 0) {
                a[index] = number % 10;
                number /= 10;
                index--;
            }
        }
        System.out.println("digits = " + digits);
        System.out.print("a = ");
        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}
