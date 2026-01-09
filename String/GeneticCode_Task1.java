package String;

import java.util.Scanner;

public class GeneticCode_Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int cnt = 0 ;
        for (int i = 0; i < text.length(); i++) {
            char t = text.charAt(i);
            if(t == '<' || t == '>'){
                System.out.print(i +" ");
                cnt++;
                if(cnt % 2 == 0){
                    System.out.println();
                }
            }
        }
    }
}
