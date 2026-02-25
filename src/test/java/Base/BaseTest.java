package Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ExtentManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method){
        extent=ExtentManager.getInstance();
        test=extent.createTest(method.getName());
        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
        page=browser.newPage();
    }
    @AfterMethod
    public void tearDown(ITestResult result){
        if(result.getStatus()==ITestResult.FAILURE){
            test.fail(result.getThrowable());
            String screenshotPath= ScreenshotUtil.takeScreenshot(page,result.getName());
            System.out.println("Screenshot saved at: "+screenshotPath);
            String ProjectPath=System.getProperty("user.dir");
            System.out.println("Project Path: "+ProjectPath);

            String absoluteScreenshotPath=ProjectPath+"/"+screenshotPath;
            System.out.println("Absolute Screenshot Path: "+absoluteScreenshotPath);
            test.addScreenCaptureFromPath(absoluteScreenshotPath,"screenshot");
        }else if(result.getStatus()==ITestResult.SUCCESS){
            test.pass("Test passed");
        }else if(result.getStatus()==ITestResult.SKIP){
            test.skip("Test skipped");
        }
        extent.flush();
      if(browser!=null){
          browser.close();
      }
        if(playwright!=null){
            playwright.close();
        }
    }
}

