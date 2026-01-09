package String;
import java.util.Scanner;

public class chartwatch2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read 3 characters to watch
        char s1 = sc.next().charAt(0);
        char s2 = sc.next().charAt(0);
        char s3 = sc.next().charAt(0);
        
        // Read number of strings
        int K = sc.nextInt();
        String[] strings = new String[K];
        for (int i = 0; i < K; i++) {
            strings[i] = sc.next(); // ใช้ next() ก็ได้
        }
        
        // Read number of positions
        int N = sc.nextInt();
        int[] positions = new int[N];
        for (int j = 0; j < N; j++) {
            positions[j] = sc.nextInt(); 
        }
        
        // Count occurrences
        int count_1 = 0;
        int count_2 = 0;
        int count_3 = 0;
        
        // สำหรับแต่ละตำแหน่ง
        for (int j = 0; j < N; j++) {
            int pos = positions[j];
            
            // ถ้าตำแหน่งติดลบ ข้าม
            if (pos <= 0) continue;
            
            // ตรวจสอบตำแหน่งนี้ในทุกสตริง
            for (int i = 0; i < K; i++) {
                // ถ้าตำแหน่งอยู่ในขอบเขตของสตริงนี้
                if (pos <= strings[i].length()) {
                    char ch = strings[i].charAt(pos-1);
                    if (ch == s1) {
                        count_1++;
                    } else if (ch == s2) {
                        count_2++;
                    } else if (ch == s3) {
                        count_3++;
                    }
                }
            }
        }
        
        System.out.println(count_1);
        System.out.println(count_2);
        System.out.println(count_3);
        
        sc.close();
    }
}