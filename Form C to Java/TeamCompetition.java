import java.util.Scanner;

public class TeamCompetition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int team1[] = new int[N];
        int team2 [] = new int[N];
        int score_tem1 = 0;
        int score_tem2 = 0;
        for (int i = 0; i<N;i++){
            team1[i] = sc.nextInt();
        }
        for (int i = 0; i<N;i++){
            team2[i] = sc.nextInt();
        }
        for (int i = 0; i<N;i++){
            if(team1[i] > team2[i]){
                score_tem1 += 2;
            }
            else if (team2[i] > team1[i]){
                score_tem2 += 2;
            }
            else if (team1[i] == team2[i]){
                score_tem1 += 1;
                score_tem2 += 1;
            }
        }
        if (score_tem1 > score_tem2){
            System.out.println("Team"+" "+ 1 +" "+"wins");
            System.out.println("Score"+" "+ score_tem1 + " to"+" "+ score_tem2);
        }
        else if (score_tem2 > score_tem1){
            System.out.println("Team"+" "+ 2 +" "+"wins");
            System.out.println("Score"+" "+ score_tem2 + " to"+" "+ score_tem1);
        }
        else if (score_tem2 == score_tem1){
            System.out.println("Draw game");
            System.out.println("Score"+" "+ score_tem2 + " to"+" "+ score_tem1);
        }

    }
}
