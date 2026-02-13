package Class_s;

import java.util.Scanner;

class Precinct{
    //infiled
    String name;
    String[] nameCounty;
    int[] Score;
    int count;
    public Precinct(String name , String[] nameCounty){
        this.name = name;
        this.nameCounty = nameCounty;
    }
    void count(int count){
        for (int i = 0; i < nameCounty.length; i++) {
            if(count == i){
                Score[i] += 1;
                System.out.println(nameCounty[i] + Score[i]);
                return;
            }
            
        }
    }
}

public class KorKorTor2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = scan.next();
        int count = scan.nextInt();

        String[] P = new String[count];
        for (int i = 0; i < P.length; i++) {
            P[i] = scan.next();
        }
        Precinct P1 = new Precinct(name, P);
        P1.count(1);
    }
}
