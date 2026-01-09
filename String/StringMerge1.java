package String;

import java.util.Scanner;

public class StringMerge1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text1 = sc.nextLine();
        String text2 = sc.nextLine();
        int operselct = sc.nextInt();

        int minlenght = Math.min(text1.length(),text2.length());
        for (int i = 0; i < minlenght; i++) {
            char letter1 = text1.charAt(i);
            char letter2 = text2.charAt(i);
            // System.out.println(Character.isLowerCase(text)); 
            // for (int j = 0; j < text2.length(); j++) {
            // }
            if (Character.isUpperCase(letter1) && Character.isLowerCase(letter2)){
                System.out.print(letter1);
            }
            else if (Character.isUpperCase(letter2) == true && Character.isLowerCase(letter1)== true){
                System.out.print(letter2);
            }
            else{
                if(operselct == 1){
                    System.out.print(letter1);
                }
                else{
                    System.out.print(letter2);
                }
                sc.close();
            }
            
        }
    }
}
