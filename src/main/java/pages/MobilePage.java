package pages;

import base.Base;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class MobilePage extends Base {


   //object Repository for Mobile Page
    @FindBy(xpath ="(//select[@title='Sort By'])[1]")
    public WebElement sortByDropdown;

    @FindBy (xpath = "//h2[@class='product-name']/a")
    public List<WebElement> productNames;

    public MobilePage(){
        PageFactory.initElements(driver, this);
    }

    public String getMobilePageTitle(){
        return driver.getTitle();
    }


    public void SelectSortBy(String option){
            Select select = new Select(sortByDropdown);
            select.selectByVisibleText(option);
        }


        public boolean areProductSorted(){
           List<String> actualProductName= new ArrayList<>();
           for(WebElement product: productNames){
               actualProductName.add( product.getText().trim());
           }

           List<String>sortedProductNames = new ArrayList<>(actualProductName);
              sortedProductNames.sort(String::compareToIgnoreCase);
              return actualProductName.equals(sortedProductNames);

        }
}
