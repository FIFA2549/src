import java.util.Scanner;

public class reserve_3_vans {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count= sc.nextInt();
        int day1=0 ,day2=0, day3=0;
        for(int i = 0; i<count;i++){
            int a = sc.nextInt();
            if(day1 <= day2 && day1 <= day3){
                day1 += a;
                System.out.println("A");
            }
            else if(day2 <= day1 && day2 <= day3){
                day2 += a;
                System.out.println("B");
            }
            else if(day3 <= day1 && day3 <= day2){
                day3 += a;
                System.out.println("C");
            }
        }

    }
}
