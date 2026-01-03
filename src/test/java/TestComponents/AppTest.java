package TestComponents;

import PageObjects.NewObject;
import objects.*;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.*;
import java.util.HashMap;
import java.util.List;

class AppTest extends NewObject {
    @Test(dataProvider = "getData",groups={"Purchase"})
    public void submitOrderTest(HashMap<String,String>input) throws IOException {
        String productName="ZARA COAT 3";
        productCatalog pc = lp.loginApplication(input.get("email"),input.get("password"));
        List<WebElement>products = pc.getProductsList();
        pc.addToCart(input.get("product"));
        CartPage cPage=pc.goToCartPage();


        Boolean match = cPage.VerifyProductDisplay(input.get("product"));
        cPage.goToCheckout();
        
        Assert.assertTrue(match);
        //driver.findElement(By.cssSelector(".totalRow button")).click();
        Actions a = new Actions(driver);
        CheckoutPage check = new CheckoutPage(driver);
        check.selectCountry("India");
        ConfirmationPage confirm = check.submitOrder();
        String cofirmMessage = confirm.verfifyConfirm();
        Assert.assertTrue(cofirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));

    }
    @DataProvider
    public Object[][] getData() throws IOException {
        /*HashMap<String,String> map=new HashMap<String,String>();
        map.put("email","Anshika@gmail.com");
        map.put("password","Practice@12345");
        map.put("product","ZARA COAT 3");
        HashMap<String,String> map1=new HashMap<String,String>();
        map1.put("email","Raju1@gmail.com");
        map1.put("password","twin@12345");
        map1.put("product","ADIDAS ORIGINAL");*/
        List<HashMap<String,String>>data=getJsonDatatoMap("src/test/java/JSONextract/PurchaseOrder.json");
        return new Object[][] {{data.get(0)},{data.get(1)}};

    }


}

