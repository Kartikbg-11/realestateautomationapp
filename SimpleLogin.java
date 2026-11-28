package logintwostep;

import java.time.Duration;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SimpleLogin {

    public static void main(String[] args) {

        // Set these values in Eclipse: Run Configurations > Environment.
        String site = System.getenv("ZONEXA_DEV_URL");
        String email = System.getenv("ZONEXA_DEV_ADMIN_EMAIL");
        String password = System.getenv("ZONEXA_DEV_ADMIN_PASSWORD");

        if (site == null || site.isBlank() || email == null || email.isBlank()
                || password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Set ZONEXA_DEV_URL, ZONEXA_DEV_ADMIN_EMAIL and ZONEXA_DEV_ADMIN_PASSWORD.");
        }
        site = site.replaceAll("/+$", "");
        // 1. Open Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        // 2. Open the development website
        driver.get(site);

        // 3. Wait for the email field
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@type='email' or @name='email']")
        ));

        // 4. Enter the email
        driver.findElement(
                By.xpath("//input[@type='email' or @name='email']")
        ).sendKeys(email);

        // 5. Enter the password
        driver.findElement(
                By.xpath("//input[@type='password']")
        ).sendKeys(password);

        // 6. Click Login
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Log in'"
                        + " or normalize-space()='Login'"
                        + " or normalize-space()='Log In'"
                        + " or normalize-space()='Sign in']")
        )).click();

        // 7. Click Verify beside Email ID
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[normalize-space()='Email ID']/..//button")
        )).click();

        // 8. Wait for the email OTP popup
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[1]")
        ));

        // 9. Enter email OTP: 1234
        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[1]")
        ).sendKeys("1");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[2]")
        ).sendKeys("2");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[3]")
        ).sendKeys("3");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[4]")
        ).sendKeys("4");

        // 10. Click Verify inside the email OTP popup
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='dialog']//button[@type='submit']")
        )).click();

        // 11. Wait for the email OTP popup to close
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[@role='dialog']")
        ));

        // 12. Click Verify beside Mobile Number
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[normalize-space()='Mobile Number']/..//button")
        )).click();

        // 13. Wait for the mobile OTP popup
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[1]")
        ));

        // 14. Enter mobile OTP: 1234
        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[1]")
        ).sendKeys("1");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[2]")
        ).sendKeys("2");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[3]")
        ).sendKeys("3");

        driver.findElement(
                By.xpath("(//div[@role='dialog']//input[@maxlength='1'])[4]")
        ).sendKeys("4");

        // 15. Click Verify inside the mobile OTP popup
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='dialog']//button[@type='submit']")
        )).click();

        // 16. Wait for the dashboard
        wait.until(ExpectedConditions.urlMatches(
                Pattern.quote(site) + "/dashboard/?([?#].*)?$"
        ));

        // 17. Confirm that Admin Management is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@href='/dashboard/admin-management']")
        ));

        System.out.println(
                "PASS: Login and both OTP checks completed. Dashboard is visible."
        );
    }
}
