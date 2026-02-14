package recursion;
import java.util.*;
public class greatestcommondivisior {
    public static int gcd(int a,int b){
        if(b%a==0) return a;
        return gcd(b%a,a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        gcd(a,b);
    }
}
