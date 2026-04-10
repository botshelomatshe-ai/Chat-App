/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;

/**
 *
 * @author botsh
 */
public class Login {
    public Registration registeredUser;
    public String loginUsername;
    public String loginPassword;
    
 public Login(Registration registeredUser,
              String loginUsername, String loginPassword){
     this.registeredUser = registeredUser;
     this.loginUsername = loginUsername;
     this.loginPassword = loginPassword;
 }
 public boolean loginUser() {
     if (loginUsername.equals(registeredUser.username) && loginPassword.equals(registeredUser.password)) {
         return true;
 }else{
        return false;
}
             
 }
 public String returnLoginStatus() {
     if (loginUser()) {
         return "Welcome" + registeredUser.firstname + "," + registeredUser.lastname + "it is great to see you.";
     }else{
         return "Username or password incorrect, please try again.";
     }
 }
}

     
     


 
