import java.util.Scanner;

public class Partition1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Arr[] = new int[N];
        for(int i = 0; i<N;i++){
            Arr[i] = sc.nextInt();
        }
        for(int i = 0; i<N;i++){
            if (Arr[((N+1)/2)-1] >= Arr[i]){
                System.out.print(Arr[i]+" ");
            }  
        }
        System.out.printf("\n");
        for(int i = 0; i<N;i++){
            if (Arr[((N+1)/2)-1] < Arr[i]){
                System.out.print(Arr[i]+" ");
            }  
        }
    }
}
