/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package quickchat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author botsh
 */
public class RegistrationTest {
   
@Test
public void testUsernameCorrect() {
  Registration reg = new Registration("kyl_l","Ch&&sec@ke99!", "+27838968976","Kyle","Smith");
  assertTrue(reg.checkUserName());
}

 
@Test
public void testUsernameIncorrect() {
    Registration reg = new Registration ("kyle!!!!!!!!", "Ch&&sec@ke99!" , "+27838968976","Kyle", "Smith");
    assertFalse(reg.checkUserName());
}
@Test
public void testCellPhoneNumberCorrect() {
    Registration reg = new Registration("kyl_l","Ch&&sec@ke99!", "+27838968976", "Kyle","Smith");
    assertTrue(reg.checkCellPhoneNumber());
}

@Test
public void testCellPhoneNumberIncorrect() {
    Registration reg = new Registration("kyl_l", "Ch&&sec@ke99!","08966553","Kyle", "Smith");
    assertFalse(reg.checkCellPhoneNumber());
    
}
@Test
public void testLoginSuccessful() {
    Registration reg = new Registration("kyl_l","Ch&&sec@ke99!","+27838968976","Kyle","Smith");
    Login login = new Login (reg, "kyl_l","Ch&&sec@ke99!");
    assertTrue(login.loginUser());
}
@Test
public void testLoginFailed() {
    Registration reg = new Registration("kyl_l","Ch&&sec@ke99!", "+27838968976","Kyle", "Smith");
    Login login = new Login(reg,"wrong","wrong");
    assertFalse(login.loginUser());
    
}
   
}

    

