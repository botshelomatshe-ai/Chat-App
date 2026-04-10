/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quickchat;
/**
 *
 * @author botsh
 */
public class Registration {
   public String username;
   public String password;
   public String cellphonenumber;
   public String firstname;
   public String lastname;
   
   
public Registration (String username,
                     String password,
                     String cellphonenumber,
                     String firstname,
                     String lastname) {
     this.username = username;
     this.password = password;
     this.cellphonenumber = cellphonenumber;
     this.firstname = firstname;
     this.lastname = lastname;         
}
public boolean checkUserName(){
    if (username.contains("_") && username.length() <= 5) {
        return true;
    }else{
        return false;
    }
}
public boolean checkPasswordComplexity() {
    boolean hasCapital = false;
    boolean hasNumber = false;
    boolean hasSpecial = false;
    boolean hasLength = password.length() >= 8;
     
    for (int i =0; i < password.length(); i++) {
        char c = password.charAt(i);
        if(Character.isUpperCase(c)) {
            hasCapital = true;   
        }
        if (Character.isDigit(c)) {
            hasNumber = true;
        }
        if (!Character.isLetterOrDigit(c))
            hasSpecial = true;
    }
  return hasLength && hasCapital && hasNumber && hasSpecial;
}
public boolean checkCellPhoneNumber() {
      if (cellphonenumber.startsWith("+27") && cellphonenumber.length() ==12) {
          return true;
      }else{
          return false;
      }
      
}
public String registerUser() {
    if (!checkUserName()) {
        return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
    }else if (!checkPasswordComplexity()) {
        return"Password is not correctly formatted, please ensure that password contains at least eight characters, a capital letter, a number, and a special character";
        
    }else if (!checkCellPhoneNumber()) {
        return "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again";
    }else{
        return "Username succesfully captured,Password successfully captured, Cell number successfully captured";
        
        
    
        
      }
    
    
}
}
