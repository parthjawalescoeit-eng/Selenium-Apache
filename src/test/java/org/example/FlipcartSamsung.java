package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class FlipcartSamsung {

    @Test
    public  void getMobieles() throws InterruptedException {


        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox=wait.until(

                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='q']"))
        );
        searchBox.sendKeys("Samsung Mobiles");
        Thread.sleep(3000);
        Actions actions=new Actions(driver);
        actions.sendKeys(Keys.ENTER).perform();

        List<WebElement> mobileList=driver.findElements(By.className("RG5Slk"));

        for(WebElement e:mobileList){

            System.out.println(e.getText());
        }


    }
}


