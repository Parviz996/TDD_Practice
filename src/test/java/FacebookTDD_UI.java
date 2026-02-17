import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class FacebookTDD_UI {

    @Test
    public void Facebook_SignIn_Negativ() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");

        TimeUnit.SECONDS.sleep(5);

        WebElement username = driver.findElement(By.id("email"));
        username.sendKeys("+994123456789");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("Test123");

        WebElement loginBtn = driver.findElement(By.cssSelector("button[data-testid='royal-login-button']"));
        loginBtn.click();

        TimeUnit.SECONDS.sleep(5);

        WebElement errMsj = driver.findElement(By.cssSelector("div[class='_9ay7']"));
        Assert.assertTrue(errMsj.getText().contains("The email address or mobile number you entered isn't connected to an account. "));

        //  driver.quit();

    }

}
