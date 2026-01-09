package String;
import java.util.Scanner;

public class Indexof {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        String text1 = sc.nextLine();
        int index = text.indexOf(text1);
        if(index == -1){
            System.out.print("string not found");
        }
        else{
            System.out.println(index+1);
        }
        sc.close();
    }
}
