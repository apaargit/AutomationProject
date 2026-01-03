package objects;

import AbstractComponents.AbsComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OrdersPage extends AbsComponents {
    WebDriver driver;
    @FindBy(css=".totalRow button")
    WebElement checkoutEle;
    @FindBy(css="tr td:nth-child(3)")
    private List<WebElement> productNames;

    public OrdersPage(WebDriver driver) {
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    public Boolean VerifyProductDisplay(String productName){
        Boolean match=productNames.stream().anyMatch(CartProduct->CartProduct.getText().equalsIgnoreCase("ZARA COAT 3"));
        return match;
    }

}
