package recursion;

import java.util.Scanner;

public class Mazepath {
    public static int maze(int rows, int col, int n,int m ){
        if(rows==n) return 1;
        int rightways = maze(rows,col+1,n,m);
        int downways = maze(rows+1,col,n,m);
        return rightways+downways;

    }
    public static int maze2(int n,int m ){
        if(n==1 || m==1) return 1;
        int rightways = maze2(n,m-1);
        int downways = maze2(n-1,m);
        return rightways+downways;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int res = maze(1,1,n,m);
        int res2 = maze2(n,m);
        System.out.println(res);
    }
}
