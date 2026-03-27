package Basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.fail;

public class OrangeHRMAssignment {

    WebDriver driver;

    @BeforeClass
    public void beforeClass() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @BeforeMethod
    public void beforeMethod() throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(By.name("username")).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(2000);
    }

    @Test(priority = 0)
    public void assignLeave() throws InterruptedException {

        Thread.sleep(2000);

        WebElement assignLeave = driver.findElement(By.xpath("//button[@title='Assign Leave']"));

        if(assignLeave.isEnabled()) {
            assignLeave.click();
        }
        else {
            fail("Assign Leave Button is not enabled !");
        }
    }

    @Test(priority = 1)
    public void leaveList() throws InterruptedException {

        Thread.sleep(2000);

        WebElement leaveList = driver.findElement(By.xpath("//button[@title='Leave List']"));

        if(leaveList.isEnabled()) {
            leaveList.click();
        }
        else {
            fail("Leave List Button is not enabled !");
        }
    }

    @Test(priority = 2)
    public void timeSheets() throws InterruptedException {

        Thread.sleep(2000);

        WebElement timeSheets = driver.findElement(By.xpath("//button[@title='Timesheets']"));

        if(timeSheets.isEnabled()) {
            timeSheets.click();
        }
        else {
            fail("Timesheets Button is not enabled !");
        }
    }

    @Test(priority = 3)
    public void applyLeave() throws InterruptedException {

        Thread.sleep(2000);

        WebElement applyLeave = driver.findElement(By.xpath("//button[@title='Apply Leave']"));

        if(applyLeave.isEnabled()) {
            applyLeave.click();
        }
        else {
            fail("Apply Leave Button is not enabled !");
        }
    }

    @Test(priority = 4)
    public void myLeave() throws InterruptedException {

        Thread.sleep(2000);

        WebElement myLeave = driver.findElement(By.xpath("//button[@title='My Leave']"));

        if(myLeave.isEnabled()) {
            myLeave.click();
        }
        else {
            fail("My Leave Button is not enabled !");
        }
    }

    @Test(priority = 5)
    public void myTimesheet() throws InterruptedException {

        Thread.sleep(2000);

        WebElement myTimesheet = driver.findElement(By.xpath("//button[@title='My Timesheet']"));

        if(myTimesheet.isEnabled()) {
            myTimesheet.click();
        }
        else {
            fail("My Timesheet Button is not enabled !");
        }
    }

    @AfterMethod
    public void afterMethod() throws InterruptedException {

        driver.findElement(By.className("oxd-userdropdown-tab")).click();

        Thread.sleep(2000);

        WebElement logout = driver.findElement(By.xpath("(//a[@class='oxd-userdropdown-link'])[4]"));

        if(logout.isDisplayed()) {
            logout.click();
        }
    }

    @AfterClass
    public void afterClass() {

        driver.quit();
    }
}