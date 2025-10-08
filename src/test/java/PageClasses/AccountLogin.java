package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountLogin {
	
public AccountLogin(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}

@FindBy(xpath="//input[@id='input-email']")
WebElement txt_Email;

@FindBy(xpath="//input[@id='input-password']")
WebElement txt_Password;

@FindBy(xpath="//input[@value='Login']")
WebElement Click_Login;



public void EnterEmail (String email) {
	txt_Email.sendKeys(email);
}

public void EnterPassword (String password) {
	txt_Password.sendKeys(password);
}

public void ClickLogin () {
	Click_Login.click();
}

}
