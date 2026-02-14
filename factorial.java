package recursion;

import java.sql.SQLOutput;
import java.util.Scanner;

public class factorial {
    public static int fact(int n){
        if(n==1) return 1;
        return n*fact(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = fact(n);
        System.out.println(res);
    }
}
