import java.util.Scanner;

public class BaseConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int decimal = sc.nextInt();
        int base = sc.nextInt();
        if (decimal == 0){
            System.out.print("0");
        }
        else{
            String ans = "";
            while(decimal > 0){
                ans = (decimal % base) + ans;
                decimal = decimal / base;
            }
            System.out.print(ans);
        }
        sc.close();
    }
}
