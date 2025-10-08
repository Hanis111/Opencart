package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseClass.base;

public class Homepage extends base {

	public Homepage(WebDriver driver) {
        //super(driver); // If base class needs driver; else you can remove this
        PageFactory.initElements(driver, this);
    	
	}

@FindBy (xpath ="//span[@class='caret']")
WebElement MyAccount_link;

@FindBy (xpath ="//a[normalize-space()='Register']")
WebElement Register_link;

@FindBy (xpath ="//a[normalize-space()='Login']")
WebElement Login_link;

@FindBy (xpath ="//a[@class='list-group-item'][normalize-space()='Logout']")
WebElement Logout_link;
@FindBy (xpath ="//a[normalize-space()='Continue']")
WebElement Logout_cnflink;
	
public void ClickAccount () {
	MyAccount_link.click();
}

public void ClickRegister () {
	Register_link.click();
}

public void ClickLogin () {
	Login_link.click();
}

public void ClickLogout () {
	Logout_link.click();
	Logout_cnflink.click();
}

	
}
