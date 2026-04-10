/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
 import org.junit.jupiter.api.Test;
 import static org.junit.jupiter.api.Assertions.assertEquals;
 import quickchat.Registration;


   
public class RegistrationTest {
    
   @Test 
   public void testUsernameCorrectlyFormatted() {
       Registration reg = new Registration ("kyl_1","Ch&&sec@ke99!","+27838968976","Kyle","Smith"); 
       assertEquals ("Username successfully captured. Password successfully captured. Cell Number successfully captured.",
       reg.registerUser());
   } 
   @Test
   public void testUsernameIncorrectlyFormatted() {
       Registration reg = new Registration ("kyle!!!!!!!","Ch&&sec@99!","+227838968976","Kyle","Smith");
       assertEquals ("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.",
       reg.registerUser());
   }
   
   @Test
   public void testPasswordIncorrectlyFormatted() {
       Registration reg = new Registration ("kyl_1","password","+27838968976","Kyle","Smith");
       assertEquals ("Password is incorrectly formatted; please ensure that the password contains at least eight characters, a capital letter, a number and a special character.",
       reg.registerUser());
   }
   @Test
   public void testCellPhoneIncorrectlyformatted() {
       Registration reg = new Registration ("kyl_1","Ch&&@ke99!","0838968976","Kyle","Smith");
       assertEquals ("Cell Number is incorrectly formatted or doesnnot contain international code.",
       reg.registerUser());
   }
   }
       
    
