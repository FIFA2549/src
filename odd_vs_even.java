import java.util.Scanner;

public class odd_vs_even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd = 0;
        int even = 0;
        for(int i = 0; i < 8; i++){
            int a = sc.nextInt();
            if (a%2 ==0){
                even += a;
            }
            else{
                odd += a;
            }
        }
        if(odd>even){
            System.out.printf("odd\n");
            System.out.printf("%d\n",even);
            System.out.printf("%d",odd);
        }
       else if(odd<even){
            System.out.printf("even\n");
            System.out.printf("%d\n",even);
            System.out.printf("%d",odd);
        }
       else{
            System.out.printf("equal\n");
            System.out.printf("%d\n",even);
            System.out.printf("%d",odd);
        }
    }
    
}
