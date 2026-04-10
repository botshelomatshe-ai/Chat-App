/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quickchat;
import java.util.Scanner;
/**
 *
 * @author botsh
 */
public class QuickChat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        
        System.out.println("WELCOME TO QUICK CHAT");
        System.out.println("REGISTRATION");
        
        System.out.println("Enter Username");
        String username = scan.nextLine();
        
        System.out.println("Enter Password");
        String password = scan.nextLine();
        
        System.out.println("Enter Cell Phone Number");
        String cellphonenumber = scan.nextLine();
        
        System.out.println("Enter First Name");
        String firstName = scan.nextLine();
        
        System.out.println("Enter Last Name");
        String lastName = scan.nextLine();
        
        
        Registration reg = new Registration(username, password, cellphonenumber ,firstName ,lastName);
        
        System.out.println(reg.registerUser());
        
        System.out.println("LOGIN");
        System.out.println("Enter Username to login");
        String loginUser= scan.nextLine();
        
        System.out.println("Enter Password");
        String loginPass = scan.nextLine();
        
        Login login = new Login(reg, loginUser, loginPass);
        System.out.println(login.returnLoginStatus());
    }
        
        
                
        // TODO code application logic here
    }



