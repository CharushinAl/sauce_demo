package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;


import static org.testng.Assert.*;

public class LoginTest extends BaseTest {
    @Test
    public void incorrectLoginInput() {
        loginPage.open();
        loginPage.login();
        String errorText = driver.findElement((By.tagName("h3"))).getText();

        assertTrue(driver.findElement((By.tagName("h3"))).isDisplayed());
        assertEquals(errorText, "Epic sadface: Sorry, this user has been locked out.");
    }
}
