import java.util.Scanner;

import javax.sql.rowset.spi.SyncResolver;

public class Ternary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int Leap_year = (n%4==0 || n%100==0)?System.out.println("Its a leap year"):System.out.println("Its not a leap year");
        sc.close();
    }
}
