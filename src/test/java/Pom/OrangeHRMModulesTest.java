package Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.pom.AdminPage;
import com.crm.pom.DashboardPage;
import com.crm.pom.LeavePage;
import com.crm.pom.LoginPage;
import com.crm.pom.PimPage;

public class OrangeHRMModulesTest {

    @Test
    public void modulesTest() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        LoginPage lp = new LoginPage(driver);
        lp.username.sendKeys("Admin");
        lp.password.sendKeys("admin123");
        lp.loginButton.click();

        Thread.sleep(2000);

        // Dashboard
        DashboardPage dp = new DashboardPage(driver);
        System.out.println("Dashboard page displayed: " + dp.dashboardText.isDisplayed());

        // Admin
        AdminPage ap = new AdminPage(driver);
        ap.adminMenu.click();
        Thread.sleep(2000);
        System.out.println("Admin page displayed: " + ap.adminText.isDisplayed());

        // PIM
        PimPage pp = new PimPage(driver);
        pp.pimMenu.click();
        Thread.sleep(2000);
        System.out.println("PIM page displayed: " + pp.pimText.isDisplayed());

        // Leave
        LeavePage lp1 = new LeavePage(driver);
        lp1.leaveMenu.click();
        Thread.sleep(2000);
        System.out.println("Leave page displayed: " + lp1.leaveText.isDisplayed());

        driver.quit();
    }
}