package Array2D;

import java.util.Scanner;

public class StringInjection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int N = sc.nextInt();
        for (int i = 0; i < N; i++) {
            String temp = sc.next();
            String inserString = sc.next();
            int mode = sc.nextInt();

            int p;
            if(Character.isDigit(temp.charAt(0))){
                p = Integer.parseInt(temp);
            }
            else {
                p = text.indexOf(temp);
            }
             String front = text.substring(0,p);

            if (mode == 0) {
                String back = text.substring(p,text.length());
                text = front+inserString+back;
            }
            else{
                if ( p == text.length() - 1){
                    text = front +inserString;
                }
                else{
                    String back = text.substring(p+inserString.length());
                    text =  front +inserString + back;
                }
            }
            
            System.out.println(text);
        }
    }
}
