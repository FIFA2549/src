package String;

import java.util.Scanner;

public class GeneticCode_Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        int pos = 0;
        while (pos < text.length()) {
            int st = text.indexOf('<',pos);
            // if not foud < stop
            if(st == -1){break;}

            int ed = text.indexOf('>', st);

             // if not foud > stop
            if (ed == -1){break;}

            String result = text.substring(st,ed+1);
            // เปลี่ยนรหัสพันธุกรรม
            if(result.equals("<UAA>")){
                text = text.replace(result, "ochre");
            }
            else if (result.equals("<UAG>")){
                text =text.replace(result, "amber");
            }
            else if (result.equals("<UGA>")){
                text = text.replace(result, "opal");
            }
            else {
                text = text.replace(result, "unknown");
            }
            // check value otherwise
            pos = ed +1;
        }
        System.out.print(text);
        sc.close();
    }
    
}
