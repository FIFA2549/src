import java.util.Scanner;

public class slot_reservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int P = sc.nextInt();
        int count = 0;
        int Arr[] = new int[N];
        int Arr2[] = new int[N];
        for(int i = 0; i<P;i++){
            int num = sc.nextInt();
            if(Arr[num-1] < K){
                Arr[num-1] += 1;
                System.out.println(1);
            }
            else{
                System.out.println(2);
                Arr2[num-1] += 1; 
            }
            
        }
        for(int i = 0; i<N;i++){
            System.out.print(Arr[i]+" ");
        }
        System.out.println();
        for(int i = 0; i<N;i++){
            System.out.print(Arr2[i]+" ");
        }
        sc.close();
    }
    
}
