package TestComponents;

import PageObjects.NewObject;
import PageObjects.Retry;
import objects.*;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

public class ErrorValidations extends NewObject {
    String productName="ZARA COAT 3";

    @Test(groups = {"ErrorHandling"},retryAnalyzer = Retry.class)
    public void submitOrderTest() throws IOException {
        //String productName="ZARA COAT 3";
        productCatalog pc = lp.loginApplication("Anshika@gmail.com","Ikkis@12345");
        String e1=lp.getErrorMessage();
        Assert.assertEquals("Incorrect email or password.",lp.getErrorMessage());

    }
    @Test
    public void productDisplayError(){
        //String productName="ZARA COAT 3";
        productCatalog pc = lp.loginApplication("Anshika@gmail.com","Practice@12345");
        List<WebElement>products = pc.getProductsList();
        pc.addToCart(productName);
        CartPage cPage=pc.goToCartPage();


        Boolean match = cPage.VerifyProductDisplay("ZARA COAT 33");
        Assert.assertFalse(match);
    }
    //To verify Zara Coat 3 is displayed in orders page only
    //To run test only if test above it passes
    //@Test(dependsonMethods={"submitOrder"})
    @Test(dependsOnMethods = {"submitOrderTest"})
    public void orderHistoryTest(){
        productCatalog pc = lp.loginApplication("Anshika@gmail.com","Practice@12345");
        //driver.findElement(By.xpath("//button[@class='btn btn-custom']")).click();
        OrdersPage op = pc.goToOrdersPage();
        Assert.assertTrue(op.VerifyProductDisplay(productName));
    }


}
