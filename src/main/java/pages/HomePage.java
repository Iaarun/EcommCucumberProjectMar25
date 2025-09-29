package pages;

import base.Base;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends Base {
   //Object Repository for Home Page
    @FindBy(xpath = "//a[normalize-space()='Mobile']")
    public WebElement mobileMenuLink;

    public HomePage(){
        PageFactory.initElements(driver, this);
    }

    public void clickOnMobileMenuLink(){
        mobileMenuLink.click();
    }

    public String getHomePageTitle(){
      return   driver.getTitle();
    }
}
