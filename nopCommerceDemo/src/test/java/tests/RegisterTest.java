package tests;

import org.testng.annotations.Test;
import base.BaseTest;
import pages.OrderPage;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {
    @Test(priority=1)
      public void testValidRegister() {
    	RegisterPage register = new RegisterPage(driver);
//    	register.Register_Account("Shi","Bhatt","testing.user.shiva@gmail.com","Test@123","Test@123");
    	register.Login_account("testing.user.shiva@gmail.com","Test@123");
    } 
      @Test(priority=2)
      public void testOrder() {
    	  OrderPage order = new OrderPage(driver);
//    	  order.OrderItem();
    	  order.SearchByitem("Apple iCam");
//    	  order.select_dropdown();
//    	  order.printLinkTexts();	  
      } 
   
}
