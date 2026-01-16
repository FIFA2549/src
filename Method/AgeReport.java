package Method;

import java.util.Scanner;

public class AgeReport {
    static void myReport(int N , int[] IDs, int[]ages,int ages_selct1,int ages_selct2){
        int count_s = 0;
        for (int i = 0; i < N; i++) {
            boolean min_age = ages[i] >= ages_selct1;
            boolean max_age = ages[i] <= ages_selct2;
            if(min_age && max_age){
                System.out.println(IDs[i]);
                count_s++;
            }
        }
        System.out.println("There are "+count_s+" persons in age range of "+ ages_selct1 + " to "+ ages_selct2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int N = sc.nextInt();
        int[] IDs = new int[N];
        int[] ages = new int[N];
        for (int i = 0; i < N; i++) {
            IDs[i] = sc.nextInt();
            ages[i] = sc.nextInt();
        }
        int ages_selct1 = sc.nextInt();
        int ages_selct2 = sc.nextInt();
        myReport(N, IDs, ages, ages_selct1, ages_selct2);
        sc.close();
    }
}
