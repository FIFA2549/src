import java.util.Scanner;

public class ReversePrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Arr[] = new int[N];
        for(int i = 0; i < N; i++) {
            Arr[i] = sc.nextInt();

        }
        for(int i = N-1 ; i >= 0 ; i--){
            System.out.printf("%d ",Arr[i]);
        }
        sc.close();
    }
}
