package Class_s;

import java.util.Scanner;

public class Busstop {
    //field
    String[] nameStation;
    int[] distanceStation;
    /*
    name_station python -> snake_case (naming convention)
    nameStation java */
    //constructor
    public Busstop(String[] nameStrings, int[] distanceStation){
        this.nameStation = nameStrings; //this is call itself
        this.distanceStation = distanceStation;
        distanceStation[0] = 0;
    }
    //structure of a method
    /*
    keyword static(optional) return type name(arguement/parameter)
    keyword -> public default private
    void -> no return value
    */
    void getStopInfo(int stationNumber){
        stationNumber -= 1;
        if(stationNumber < 0 || stationNumber >= nameStation.length){
            System.out.println("invalid number");
        }
        else{
            System.out.println(nameStation[stationNumber]+" "+distanceStation[stationNumber]);
        }
    }
    void summarizeRoute(){
        int countDistan = 0;
        System.out.print(nameStation[0]+" "+nameStation[nameStation.length-1]);
        for (int i = 0; i < distanceStation.length; i++) {
            countDistan += distanceStation[i];
        }
        System.out.println(" "+countDistan);
    }
    void getTripInfo(int firstNumber,int lastNumber){
        firstNumber -= 1;
        lastNumber -= 1;
        if(firstNumber < 0 || firstNumber >= nameStation.length || lastNumber <0 || lastNumber >= nameStation.length || firstNumber >= lastNumber){
            System.out.println("invalid number");
        }
        else{
            System.out.print(nameStation[firstNumber]+" "+nameStation[lastNumber]);
            int countDistan = 0;
            for (int i = firstNumber + 1; i <= lastNumber ; i++) {
                countDistan += distanceStation[i];
            }
            System.out.println(" " + countDistan);
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        final int N = scan.nextInt();
        String[] names = new String[N];
        int[] distance = new int[N];
        for (int i = 0; i < N; i++) {
            names[i] = scan.next();
            distance[i] = scan.nextInt();
        }
        /*
        Class -> Object
        int -> primitive
        Integer -> Wrapper class -> Object */
        Busstop bs = new Busstop(names, distance);
        final int K = scan.nextInt();
        for (int i = 0; i < K; i++) {
            int frist = scan.nextInt();
            int last = scan.nextInt();
            bs.getTripInfo(frist, last);
        }
        scan.close();
    }
}
/*
vocab      |     what i think it means  | what it actually means
inadequate     to increase                 not suitable -> ไม่เหมาะสม อินแอดเดเควต
this method of thinking is quite inadequate for your level
read + listen
documentary
podcast
game streaming
board game
indicates in-di-cate | รวม | การบ่งชี้, บ่งบอกให้เห็น
which indicates that the method should not return a value.
*/