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
public class LoginTest {
    
  @Test
  public void testLoginSuccessful() {
     Registration reg = new Registration("kyl_l","Ch&&sec@99!", "+27838968976","Kyle" ,"Smith");
     Login login = new Login(reg, "kyl_l", "Ch&&secke99!");
     assertTrue(login.loginUser());
  }
  @Test
  public  void testLoginFailed() {
      Registration reg = new Registration("kyl_l","Ch&&sec@ke99!", "+278389689786","Kyle", "Smith");
      Login login = new Login(reg, "wrong","wrong");
      assertFalse(login.loginUser());
  }
   
}
    
