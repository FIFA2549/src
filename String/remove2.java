package String;
import java.util.Scanner;
public class remove2{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        String text = scan.next();
        int n = scan.nextInt();

        String front = "";
        String back = "";

        for(int i = 0 ; i < n;i++){
            int op = scan.nextInt();
            String search = scan.next();

            int long_search = search.length();

            if(op == 1){
                int check = text.indexOf(search);

                if(check != -1){
                    front = text.substring(0,check);
                    back = text.substring(check+long_search);
                     text = front + back;

                }
                System.out.println(text);

            }else{
                int check = text.lastIndexOf(search);

                if(check != -1){
                    front = text.substring(0,check);
                    back = text.substring(check+long_search);
                     text = front + back;

                }
                System.out.println(text);


            }


        }

    }
}