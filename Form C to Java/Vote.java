import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int Arr[] = new int[101];
        int temp = 0;
        int Max = 0;
        for(int i = 1; i<=K;i++){
            int vote = sc.nextInt();
            Arr[vote] += 1;
            if(Arr[vote] > Max){
                Max = Arr[vote];
                temp = vote;
            }
        }
        System.out.println(temp);
        System.out.println(Max);
    }
}
