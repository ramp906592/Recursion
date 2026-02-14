package recursion;

import java.util.Scanner;

public class sum {
    public static int  sum(int n){
        if(n==0 || n==1) return n;
        return n+sum(n-1);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = sum(n);
        System.out.println(res);
    }
}
