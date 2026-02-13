package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Example {


        @Test
        public void takeExample() throws IOException {

            WebDriver driver=new ChromeDriver();
           /// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.get("https://www.google.com/");


            WebElement search=driver.findElement(By.id("APjFqb"));
            search.sendKeys("Cognizant");
            TakesScreenshot ts=(TakesScreenshot)driver;
            File src=ts.getScreenshotAs(OutputType.FILE);
            File des=new File(System.getProperty("user.dir")+"/Screemshot/"+"name"+".jpeg");
            FileUtils.copyFile(src,des);



        }
}