package objects;

import AbstractComponents.AbsComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends AbsComponents {
    WebDriver driver;
    @FindBy(css=".totalRow button")
    WebElement checkoutEle;
    @FindBy(css=".cartSection h3")
    private List<WebElement> productTitles;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    public Boolean VerifyProductDisplay(String productName){
        Boolean match=productTitles.stream().anyMatch(CartProduct->CartProduct.getText().equalsIgnoreCase("ZARA COAT 3"));
        return match;
    }
    public void goToCheckout(){
        checkoutEle.click();
    }

}
