package Array2D;

import java.util.Scanner;

public class ShotCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();        
        int C = sc.nextInt();
        int K = sc.nextInt();
        int mistake = 0 ;
        int correct = 0;
        while (K > 0){
            int R1 =sc.nextInt();
            int C1 =sc.nextInt();
            if ((R1 <= 0) || (R1 > R) || (C1 <= 0) || (C1 > C)){
                mistake++;
            }
            else{
                correct++;
            }
            K--;
        }
        System.out.println(correct);
        System.out.print(mistake); 
        sc.close();
    }
}
