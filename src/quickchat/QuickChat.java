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
        // TODO code application logic here
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter username");
    String username = scan.nextLine();
    
    System.out.println("Enter password");
    String password = scan.nextLine();
    
    System.out.println("Enter cellphonenumber");
    String cellphonenumber = scan.nextLine();
    
    System.out.println("Enter firstname");
    String firstname = scan.nextLine();
    
    System.out.println("Enter lastname");
    String lastname = scan.nextLine();
    
   Registration reg = new Registration(username, password, cellphonenumber, firstname, lastname);
    
   System.out.println(reg.registerUser());
   
   System.out.println("Enter login username");
   String loginUsername = scan.nextLine();
   
   System.out.println("Enter login password");
   String loginPassword = scan.nextLine();
           
   Login login = new Login(reg, loginUsername, loginPassword);
   
   System.out.println(login.returnLoginStatus());
  
    }
    
}
