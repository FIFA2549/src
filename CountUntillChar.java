
import java.util.Scanner;

public class CountUntillChar {
    int countUntilChar(String str, char c){
        if(str.length() == 0){
            return str.length();
        }
        char res = str.charAt(str.length()-1);

        
        if(res == c){
            int n = str.indexOf(res);
            return  n;
        }
        int ans = countUntilChar(str.substring(0,str.length()-1), c);
        if(ans == str.length()-1){
            return str.length();
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String c = sc.nextLine();
        char c1 = c.charAt(0);
        CountUntillChar cn = new CountUntillChar();
        int answer = cn.countUntilChar(str, c1);
        System.out.println(answer);
        sc.close();
    }
}
