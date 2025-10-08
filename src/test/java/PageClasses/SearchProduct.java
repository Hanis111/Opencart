package PageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchProduct {
	
public SearchProduct(WebDriver driver) {
PageFactory.initElements(driver, this);
}

@FindBy(xpath="//input[@placeholder='Search']")
WebElement txt_Search;

@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
WebElement bttn_Search;

public void Enter_Search (String search) {
	txt_Search.click();
	txt_Search.sendKeys(search);	
}

public void Click_Search () {
	bttn_Search.click();
		
}

}
