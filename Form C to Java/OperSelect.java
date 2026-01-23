import java.util.Scanner;

public class OperSelect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        if(z==1){
            System.out.printf("%d",x+y);
        }
        else if (z==2){
            System.out.printf("%d",x-y);
        }
        else if (z == 3){
            System.out.printf("%d",x*y);
        }
        else if (z == 4){
            if(y == 0){
                System.out.printf("cannot divide by zero");
            }
            else{
                System.out.printf("%d",x/y);
            }
        }
        else if (z == 5){
            if(y == 0){
                System.out.printf("cannot divide by zero");
            }
            else{
                System.out.printf("%d",x%y);
            }
        }
    }
}
