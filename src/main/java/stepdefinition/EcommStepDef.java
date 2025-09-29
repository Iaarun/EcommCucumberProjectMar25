package stepdefinition;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;
import pages.MobilePage;

public class EcommStepDef {
           HomePage homePage;
           MobilePage mobilePage;
    @Given("User navigates to the application HomePage")
    public void user_navigates_to_the_application_home_page() {
        Base.initializeDriver();
        homePage = new HomePage();
    }

    @Then("Validate the HomePage Title {string}")
    public void validate_the_home_page_title(String expectedTitle) {
      String actualTitle=   homePage.getHomePageTitle();
        Assert.assertEquals("HomePage title is different",expectedTitle, actualTitle);
    }

    @When("User click on Mobile Menu")
    public void user_click_on_mobile_menu() {
        homePage.clickOnMobileMenuLink();
        mobilePage = new MobilePage();

    }

    @Then("Verify the Mobile Page Title {string}")
    public void verify_the_mobile_page_title(String expectedTitle) {
        String actualTitle = mobilePage.getMobilePageTitle();
        Assert.assertEquals("Mobile Page title is different", expectedTitle, actualTitle);

    }

    @When("In the list of all Mobile Select SORT By dropdown as {string}")
    public void in_the_list_of_all_mobile_select_sort_by_dropdown_as(String option) {
        mobilePage.SelectSortBy(option);
    }

    @Then("Verify all the products are sorted by Name")
    public void verify_all_the_products_are_sorted_by_name() {
         Assert.assertTrue("Products are not sorted by name", mobilePage.areProductSorted());
    }

}
