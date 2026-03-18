package base;

import java.lang.reflect.Method;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.CartPage;
import page.CheckoutPage;
import page.LoginPage;
import page.ProductPage;

public class BaseClass {

    public static WebDriver driver;
    public ExtentSparkReporter reporter = new ExtentSparkReporter("./Reports/MyReport.html");
    public ExtentReports extent = new ExtentReports();
    public ExtentTest test;

    public ProductPage pp;
    public CartPage cp;
    public CheckoutPage cop;
    public LoginPage lp;

    @BeforeTest
    public void setupReport() {

        reporter.config().setReportName("Automation Test Report");
        reporter.config().setDocumentTitle("Functional Test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Hostname", "localhost");
        extent.setSystemInfo("OS", "Windows 11");
        extent.setSystemInfo("Tester", "Manjusha");
        extent.setSystemInfo("Browser", "Chrome");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @BeforeMethod
    public void befremthd(Method method) {

        lp = new LoginPage(driver);
        pp = new ProductPage(driver);
        cp = new CartPage(driver);
        cop = new CheckoutPage(driver);

        test = extent.createTest(method.getName());
    }

    @AfterMethod
    public void aftermthd(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test case failed: " + result.getName());
            test.log(Status.FAIL, result.getThrowable());
        } 
        else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test case skipped: " + result.getName());
        } 
        else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test case passed: " + result.getName());
        }
    }

    @AfterTest
    public void tearDown() {
        //driver.quit();
        extent.flush();
    }
}