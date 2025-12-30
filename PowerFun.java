import java.util.*;

public class PowerFun {
    public static void main(String x[]) {
        Scanner sc = new Scanner(System.in);
        int base, index;
        System.out.println("Enter base and index");
        base = sc.nextInt();
        index = sc.nextInt();
        power(base, index);
        sc.close();
    }

    public static void power(int base, int index) {
        int p = 1;
        for (int i = 1; i <= index; i++) {
            p = p * base;
        }
        System.out.printf("Power is %d\n", p);
    }
}
