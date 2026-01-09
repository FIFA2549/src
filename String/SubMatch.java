package String;

import java.util.Scanner;

public class SubMatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String check = sc.nextLine();
        for (int i = 0; i < check.length()-2; i++) {
            String sub_check = check.substring(i,i+3);
            int index = text.indexOf(sub_check);
            if (index == -1){
                System.out.println("No"); 
            }else{
                System.out.println(index+1); 
            }         
        }
        sc.close();
    }
}
