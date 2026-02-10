package String;

import java.util.Scanner;

public class TogeInumaki {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        
        int colon = text.indexOf(":");

        String first = text.substring(0,colon+1);
        String back = text.substring(colon + 1).trim();

        String result = "";
        int pos = 0;

        while (pos < back.length()){
            int space = back.indexOf(" ",pos);

            String word;
            if(space == -1){
                word = back.substring(pos);
                pos = back.length();
            }else{
                word = back.substring(pos,space);
                pos = space + 1;
            }

            String w = word.toLowerCase();

            if(w.equals("shake")){
                result += "Yes ";
            }
            else if (w.equals("okaka")){
                result += "No ";
            }
            else if (w.equals("konbu")){
                result += "Hi ";
            }
            else if(w.equals("takana")){
                result += "Are you okay ? ";
            }
            else if(w.equals("tuna")){
                result += "Focus ";
            }
            else if(w.equals("tunamayo")){
                result += "Serious matter ";
            }
            else if(w.equals("sujiko")){
                result += "Mmm ";
            }
            else if(w.equals("mentaiko")){
                result += "Combat ";
            }
        }
        System.out.println(first + " "+result.trim());

    }
}
