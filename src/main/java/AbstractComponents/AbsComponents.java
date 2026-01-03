package AbstractComponents;

import objects.CartPage;
import objects.OrdersPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AbsComponents {
    WebDriver driver;
    public AbsComponents(WebDriver driver) {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(css="[routerlink*='cart']")
    WebElement cartHeader;
    public void waitForElement(By findBy){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

    }
    @FindBy(css="[routerlink*='myorders']")
    WebElement orderHeader;
    public void waitForElementDissapear(WebElement ele){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));


    }

    public void waitForWebElementtoAppear(WebElement w1){
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(w1));

    }
    public CartPage goToCartPage(){
        cartHeader.click();
        CartPage cPage= new CartPage(driver);
        return cPage;
    }
    public OrdersPage goToOrdersPage(){
        orderHeader.click();
        OrdersPage op=new OrdersPage(driver);
        return op;
    }
}
