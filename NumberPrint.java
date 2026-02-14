package recursion;
import java.util.*;

public class NumberPrint {
    public static void printt(int n){
        if(n==0) return;
        printt(n-1);
        System.out.print(n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printt(n);
    }
}
