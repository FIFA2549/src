import java.util.Scanner;

public class Partition2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int N2 = 0;
        int Arr[] = new int[N];
        int Arr2[] = new int[N];
        for(int i = 0; i<N;i++){
            Arr[i] = sc.nextInt();
        }
        for(int i = 0; i<N;i++){
            if(Arr[N/2]>= Arr[i]){
                Arr2[N2] = Arr[i];
                N2++;
            }
            
        }
        for(int i = 0; i<N2;i++){
            if(Arr2[N2/2]>= Arr2[i]){
                System.out.print(Arr2[i]+" ");
            }
        }
        System.out.printf("\n");
        for(int i = 0; i<N2;i++){
            if(Arr2[N2/2]< Arr2[i]){
                System.out.print(Arr2[i]+" ");
            }
        }
    }
}
