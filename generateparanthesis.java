package recursion;

import java.util.Scanner;

public class generateparanthesis {
    public static void printt(int open,int close,int n,String s){
        if (s.length()==n*2){
            System.out.println(s);
            return;
        }
        if(open<n)printt(open+1,close,n,s+"(");
       if(close<open) printt(open,close+1,n,s+")");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printt(0,0,n,"");
    }
}
