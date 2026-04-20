package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest{
    @Test
    public void incorrectLoginInput() {
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.cssSelector("#password")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        String errorText = driver.findElement((By.tagName("h3"))).getText();

        assertTrue(driver.findElement((By.tagName("h3"))).isDisplayed());
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");
    }


}
