package PageObjects;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.Test;
import resources.ExtentReporterNG;

import java.io.File;
import java.io.IOException;

public class Listeners extends NewObject implements ITestListener {
    //WebDriver driver;
    ExtentTest test;
    ExtentReports extent=ExtentReporterNG.getReporterObject();
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal();

    @Test
    @Override
    public void onTestStart(ITestResult result){
        test=extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);//Assigns one unique thread ID.
    }
    @Test
    @Override
    public void onTestSuccess(ITestResult result){
        test.log(Status.PASS,"Test Passed");

    }
    @Override
    public void onTestFailure(ITestResult result) {
        extentTest.get().fail(result.getThrowable());

        test.fail(result.getThrowable());

        try {
            driver = (WebDriver) result.getTestClass()
                    .getRealClass()
                    .getField("driver")
                    .get(result.getInstance());

            String screenshotPath = getScreenshot(
                    result.getMethod().getMethodName(),
                    driver
            );

            test.addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result){

    }




}

