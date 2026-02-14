package recursion;

import java.util.Scanner;

public class power {
    public static int  pow(int a,int b){
        if(b==0) return 1;
        return a*pow(a,b-1);

    }
    public static int  pow2(int a,int b){
        if(b==0) return 1;
        int ans = pow2(a,b/2)*pow2(a,b/2);
        if(b%2==0) return ans*ans;
        else return ans*ans*a;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt(); // base
        int p = sc.nextInt();  // power
        System.out.println(pow2(b,p));
    }
}
