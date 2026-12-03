// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to homepage");
        String username= "lekhaganesan";
        String password= "lekhang";
        Scanner input=new Scanner(System.in);
        System.out.println("Enter username:");
        String name=input.next();
        System.out.println("Enter password:");
        String pass=input.next();
        if(username.equals(name) && password.equals(pass)){
            System.out.println("Login Successfull");
        }
        else{
            System.out.println("Invalid credentials");
        }
    }
}