package String;

import java.util.Scanner;

public class GeneticCode_Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        
        int pos = 0; // ตำแหน่งเริ่มต้นค้นหา
        
        while (pos < text.length()) {
            int st = text.indexOf("<", pos);
            
            // ถ้าไม่เจอ < ให้หยุด
            if (st == -1) break;
            
            int ed = text.indexOf(">", st);
            
            // ถ้าไม่เจอ > ให้หยุด
            if (ed == -1) break;
            
            // ดึงข้อความระหว่าง < และ >
            String result = text.substring(st + 1, ed);
            System.out.println(result);
            
            // เลื่อนตำแหน่งไปหลัง >
            pos = ed + 1;
        }
        
        sc.close();
    }
}