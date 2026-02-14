package recursion;
import java.util.*;
public class subset {
    public static void printsubsets(int i,String s,String ans){
        if(i==s.length()){
            System.out.println(ans);
            return;
        }
        char ch = s.charAt(i);
        printsubsets(i+1,s,ans+ch); // iss wale mai ham character ko add kr rhee hai
        printsubsets(i+1,s,ans);   // iss wale mai character ko skip kr rhee hai
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        printsubsets(0,s,"");
    }
}
