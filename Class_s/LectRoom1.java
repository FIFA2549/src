package Class_s;

import java.util.ArrayList;
import java.util.Scanner;

class LectRoom{
    //infiled
    int classCode;
    String name;
    int capacity;
    int currentSeats = 0;
    public LectRoom(int classCode, String name, int capacity) {
        this.classCode = classCode;
        this.name = name;
        this.capacity = capacity;
    }

    boolean reserveSeats(int current){
        if(currentSeats+current <= this.capacity){
            currentSeats += current;
            return true;
        }
        else{
            return false;
        }
    }
}

public class LectRoom1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int K = sc.nextInt();
        ArrayList<LectRoom> rooms = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            int classcode = sc.nextInt();
            String name = sc.next();
            int capacity = sc.nextInt();
            rooms.add(new LectRoom(classcode, name, capacity));
        }
        int N = sc.nextInt();
        
        for (int i = 0; i < N; i++) {
            int classCode = sc.nextInt();
            int Seat = sc.nextInt();
            boolean hasRoom = false;
            for (int j = 0; j < K; j++) {
                LectRoom room = rooms.get(j);
                if (classCode == room.classCode && !hasRoom) {
                    if(room.reserveSeats(Seat) == true) {
                        System.out.println(room.name);
                        hasRoom = true;
                        // break;
                    }
                }
            }
            if(!hasRoom) System.out.println("sorry");
        }
    }
}
