package recursion;
import java.util.*;
public class binarystring {
    public static void printstring(String s,int n){
        int len = s.length();
        if(len==n){
            System.out.print(s);
            return;
        }
        if(len==0 || s.charAt(len-1)=='0'){ // Agr string empty hua ya string ke last mai 0 huaa tho 1 ya 0 mai se khuch bhi addd ho skta hai
            printstring(s+'0',n);
            printstring(s+'1',n);
        }
        else{
            printstring(s+0,n);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printstring("",n);
    }
}
