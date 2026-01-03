package objects;

import AbstractComponents.AbsComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class landingPage extends AbsComponents {
    WebDriver driver;
    public landingPage(WebDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(driver,this);


    }
    //WebElement userEmail = driver.findElement(By.id("userEmail"));
    //Page factory
    @FindBy(id="userEmail")
    WebElement userEmail;

    @FindBy(id="userPassword")
    WebElement password;

    @FindBy(id="login")
    WebElement submit;
    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    public productCatalog loginApplication(String email, String pAssword){

        userEmail.sendKeys(email);
        password.sendKeys(pAssword);
        submit.click();
        productCatalog pc = new productCatalog(driver);
        return pc;
    }
    public void goTo(){
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
    }
    public String getErrorMessage(){
        waitForWebElementtoAppear(errorMessage);
        return errorMessage.getText();

    }



}
