package TestCases;

import java.io.IOException;

import org.testng.annotations.Test;

import BaseClass.base;
import PageClasses.AccountLogin;
import PageClasses.Homepage;
import PageClasses.SearchProduct;
public class AccountLoginTest {
	
base bs = new base();
@Test
public void Login() throws InterruptedException, IOException {
	
bs.setup();
Homepage hp = new Homepage(bs.driver);
hp.ClickAccount();
hp.ClickLogin();

AccountLogin login = new AccountLogin(bs.driver);

login.EnterEmail("testuser99@gmaoil.com");
login.EnterPassword("user12345");
login.ClickLogin();

//SearchProduct sp = new SearchProduct(bs.driver);
//
//sp.Enter_Search("Iphone");
//sp.Click_Search();

Thread.sleep(5000);

hp.ClickLogout();
Thread.sleep(5000);
bs.tearDown();

System.out.println("Login Done !!!!!!");
} 

}
