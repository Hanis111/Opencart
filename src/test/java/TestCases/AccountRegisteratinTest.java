package TestCases;

import org.testng.annotations.Test;

import BaseClass.base;
import PageClasses.AccountRegisteration;
import PageClasses.Homepage;

public class AccountRegisteratinTest extends base {


base bs = new base();
@Test
public void Registeration() {
	
	logger.info("--------Start Account Registeration-----------");
	try {
	bs.setup();
	Homepage hp = new Homepage(bs.driver);
	hp.ClickAccount();
	logger.info("Clicked on My Account");
	hp.ClickRegister();
	logger.info("Clicked on Register");
	
	AccountRegisteration rej=new AccountRegisteration(bs.driver);
	logger.info("Filling Customer Details");
	rej.SetFirstName("Test");
	rej.SetLastName("User");
	rej.SetEmail("testuser99@gmaoil.com");
	rej.SetTelephone("9874561236");
	rej.SetPassword("user12345");
	rej.SetCnfPassword("user12345");
	rej.SetSuscribe();
	rej.SetAgree();
	rej.ClickContinue();
	logger.info("Detailed Filled ");
	bs.tearDown();

	System.out.println("Registeration Done!!!!!!!");
	}
	catch(Exception e){
		logger.error("Registeration fail");
		logger.info("info Logs");
	}
	
}


}
