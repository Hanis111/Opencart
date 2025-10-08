package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClass.base;

public class AccountRegisteration extends base{

public AccountRegisteration(WebDriver driver) {
PageFactory.initElements(driver, this);
}
@FindBy(xpath="//input[@id='input-firstname']")
WebElement txt_FirstName;

@FindBy(xpath="//input[@id='input-lastname']")
WebElement txt_LastName;
 
@FindBy(xpath="//input[@id='input-email']")
WebElement txt_Email;

@FindBy(xpath="//input[@id='input-telephone']")
WebElement txt_Telephone;

@FindBy(xpath="//input[@id='input-password']")
WebElement txt_Password;

@FindBy(xpath="//input[@id='input-confirm']")
WebElement txt_ConfirmPassword;

@FindBy(xpath="//input[@value='0']")
WebElement btn_suscribe;

@FindBy(xpath="//input[@name='agree']")
WebElement btn_Agree;

@FindBy(xpath="//input[@value='Continue']")
WebElement Click_Continue;

public void SetFirstName (String fname) {
	txt_FirstName.sendKeys(fname);
}

public void SetLastName (String lname) {
	txt_LastName.sendKeys(lname);
}

public void SetEmail (String email) {
	txt_Email.sendKeys(email);
}

public void SetTelephone (String tel) {
	txt_Telephone.sendKeys(tel);
}

public void SetPassword (String pass) {
	txt_Password.sendKeys(pass);
}

public void SetCnfPassword (String cpass) {
	txt_ConfirmPassword.sendKeys(cpass);
}

public void SetSuscribe (){
	btn_suscribe.click();
}

public void SetAgree () {
	btn_Agree.click();;
}

public void ClickContinue () {
	Click_Continue.click();
}



}
