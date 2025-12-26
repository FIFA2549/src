package Array1D;
import java.util.Scanner; //ของฉัน

public class Neogun2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int area_size[] = new int[N];
        int area_size2[] = new int[N];

        for (int i = 0; i < area_size.length; i++) {
            int n = sc.nextInt();
            area_size[i] = n;
            area_size2[i] = n;
        }

        int K = sc.nextInt();
        int N_shoot=0;
        int N_continuously=0;
        

        for (int i = 0; i < K; i++) {
            int X = sc.nextInt();
            int Y = sc.nextInt();

            if(X>area_size.length||X<=0){
                System.out.println("Not valid");
            }else if (X<=area_size.length&&X>0) {
                N_shoot++;
                for (int j = X; j > 0; j--) {
                    if(Y<=0){
                        continue;
                    }
                    if(Y-1>0&&j>1){
                        N_continuously++;
                    }
                    area_size[j-1]-=Y;
                    Y--;
                    
                }
            }
        }

        int result = sc.nextInt();
        int win = 0;

        for (int i = 0; i < area_size.length; i++) {
                System.out.print(area_size[i]+" ");
        }
        System.out.println();

        int max_damaged_area[] = new int[N];
        int Max = Integer.MIN_VALUE;

        if(result==1){
            System.out.println(N_shoot);
            System.out.println(N_continuously);
        }else if(result==2){
            for (int i = 0; i < area_size.length; i++) {
                max_damaged_area[i] = (area_size[i]-area_size2[i])*-1;
            }
            
            for (int i = 0; i < max_damaged_area.length; i++) {
                if(max_damaged_area[i]>Max){
                    win = i;
                    Max = max_damaged_area[i];
                }
            }

            System.out.print(win+1);

            for (int i = win+1; i < max_damaged_area.length; i++) {
                if(max_damaged_area[i]>=max_damaged_area[win]){
                    System.out.print(" ");
                    System.out.print(i+1);
                }
            }
        }
        sc.close();
    }
}
