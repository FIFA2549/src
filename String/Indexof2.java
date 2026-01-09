package String;

import java.util.Scanner;

public class Indexof2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String check = sc.nextLine();
        int index = 0 ;
        int cnt = 0;
        while (index !=-1){
            index = text.indexOf(check,index);

            if(index != -1){
                System.out.print(index+1+" ");
                index++;
                cnt++;
            }
        }
        if(cnt == 0){
            System.out.print("string not found");
        } 
        sc.close();
    }
}
