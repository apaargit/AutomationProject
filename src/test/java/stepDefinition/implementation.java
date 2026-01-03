package stepDefinition;

import PageObjects.NewObject;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import objects.*;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import java.io.IOException;
import java.util.List;

public class implementation extends NewObject {
    public landingPage lp;
    public productCatalog pc;
    public ConfirmationPage confirm;
    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() throws IOException {
        lp=launchBrowser();
    }
    @Given("^Logged in with username (.+) and password (.+)$")
    public void logged_in_username_and_password(String username,String password){
        pc = lp.loginApplication(username,password);
    }
    @When("^I add product (.+) to cart$")
    public void I_added_product(String productName){
        List<WebElement> products = pc.getProductsList();
        pc.addToCart(productName);

    }
    @When("^Checkout (.+) and submit the order$")
    public void Checkout_and_submit_order(String productName){

        CartPage cPage=pc.goToCartPage();


        Boolean match = cPage.VerifyProductDisplay(productName);
        cPage.goToCheckout();

        Assert.assertTrue(match);
        //driver.findElement(By.cssSelector(".totalRow button")).click();
        Actions a = new Actions(driver);
        CheckoutPage check = new CheckoutPage(driver);
        check.selectCountry("India");
        confirm = check.submitOrder();

    }
    @Then("{string} message is displayed on ConfirmationPage")
    public void ConfirmMessage(String string){
        String cofirmMessage = confirm.verfifyConfirm();
        Assert.assertTrue(cofirmMessage.equalsIgnoreCase(string));


    }
    @Then("{string} message is displayed")
    public void error_message_is_displayed(String expectedMessage) {
        Assert.assertEquals(expectedMessage,lp.getErrorMessage());
        driver.close();
    }

}
