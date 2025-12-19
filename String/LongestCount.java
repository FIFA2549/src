package String;

import java.util.Scanner;

public class LongestCount {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int max = Integer.MIN_VALUE;
         int max_old = 0;
         int count = 0 ;
         while(true){
            String str =  sc.nextLine();
            if (str.length() >= max){
                max = str.length();
                if(max > max_old){
                    count = 0;
                }
                count++;
            }
            max_old = max;
            if(str.length() == 0){
                break;
            }
        }
         System.out.println(max);
         System.out.print(count);
         sc.close();
    }
    
}