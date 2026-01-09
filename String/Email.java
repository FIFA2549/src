package String;

import java.util.Scanner;

public class Email {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        while (true){
            int option = sc.nextInt();
            if (option == 0){
                break;
            }
            else if(option == 1){
                System.out.println(text.length());
            }
            else if (option == 2) {
                int check = text.indexOf('@');
                if(check == -1){
                    System.out.println("invald");
                }
                else{
                    System.out.println("@ is "+check);
                }
            }
            else if(option == 3){
                int check = text.indexOf('@');
                if(check == -1){
                    System.out.println("invald");
                }
                else{
                    System.out.println("local is "+text.substring(0,check).length()+", domain length" + text.substring(check,text.length()).length());
                }
            }
            else if (option == 4){
                System.out.println(text.toLowerCase());
            }
            else if(option == 5){
                int m = sc.nextInt();
                int n = sc.nextInt();
                int k = sc.nextInt();
                int check = text.indexOf('@');
                if(check == -1){
                    System.out.println("invald");
                    continue;
                }
                int local_l = text.substring(0, check).length();
                int domain_l = text.substring(check, text.length()).length();
                System.out.println(local_l);
                if(local_l <= m && domain_l <=n && text.length() <= k){
                    System.out.println("pass");
                }
                else {
                    System.out.println("not pass");
                }
            }
        }
    }
}