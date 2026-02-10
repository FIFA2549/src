package Class_s;

import java.util.Scanner;

class ContactBook {
    //infiled
    String[] ArrayName;
    String[] ArrayPhone;
    //constructor
    public ContactBook(String[] ArrayName, String[] ArrayPhone){
        this.ArrayName = ArrayName;
        this.ArrayPhone = ArrayPhone;
    }
    void getAllContact(){
        for (int i = 0; i < ArrayName.length; i++) {
           System.out.println(this.ArrayName[i]+" " +this.ArrayPhone[i]);
        }
    }
    void getContact(String text){
        boolean c = false;
        int d = -1;
        for (int i = 0; i < ArrayName.length; i++) {
           if(text.equals(ArrayName[i])){
                c = true;
                d = i;
           }
        }
        if(c == false){
            System.out.println("Invalid contact");
        }
        else{
            System.out.println(ArrayPhone[d]);
        }
    }
    static boolean onlyDigits(String newPhone){
        for (int i = 0; i < newPhone.length(); i++) {
            if(Character.isDigit(newPhone.charAt(i)) == false){
                return false;
            } 
        }
         return true;
    } 
    void editNumber(String Name,String newPhone){
        boolean c = false;
        int d = -1;
        for (int i = 0; i < ArrayName.length; i++) {
            if(Name.equals(ArrayName[i])){
                d = i;
                c = true;
            }
        }
        if(c == false){
            System.out.println("Invalid contact");
            return;
        }
        
        
        if(onlyDigits(newPhone) && newPhone.charAt(0) == '0' &&(newPhone.length() == 9 || newPhone.length() == 10) ){
            System.out.println(ArrayName[d] + " new number is " + newPhone);
            ArrayPhone[d] = newPhone;
        }
        else{
            System.out.println("Invalid number");
        }
    }
}

public class ContactManager {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int CountContact = sc.nextInt();
        String[] ArrayName = new String[CountContact];
        String[] ArrayPhone = new String[CountContact];
        for (int i = 0; i < CountContact; i++) {
            ArrayName[i] = sc.next();  
            ArrayPhone[i] = sc.next();  
        } 
        ContactBook Cb = new ContactBook(ArrayName, ArrayPhone);
        int CountCommand = sc.nextInt();
        for (int i = 0; i < CountCommand; i++) {
            int cmd =sc.nextInt();
            if(cmd == 1){
                String text = sc.next();
                Cb.getContact(text);
            } 
            else if (cmd == 2){
                String Name = sc.next();
                 String newPhone = sc.next();
                 Cb.editNumber(Name, newPhone);
            }  
            else if (cmd == 3){
                Cb.getAllContact();
            }
            else{
                System.out.println("Invalid command");
            }
        }
        
    }
}
