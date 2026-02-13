package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class FileUpload {

        @Test
        public  void uploadFile(){

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            WebDriver driver = new ChromeDriver(options);
            driver.get("https://demoqa.com/");
            driver.manage().window().maximize();

            WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element=wait.until(

                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='Elements']"))
            );
            JavascriptExecutor js=(JavascriptExecutor)driver;
            js.executeScript(
                    "arguments[0].scrollIntoView(true);",element
            );
            element.click();

            WebElement uploadClick=wait.until(

                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Upload and Download']"))
            );

            js.executeScript(
                    "arguments[0].scrollIntoView(true);",uploadClick
            );
            uploadClick.click();

            WebElement uploadButton=wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='file']"))
            );

            String path="C:\\Users\\2464139\\OneDrive - Cognizant\\Desktop\\Java\\TestNgExample\\target\\Upload.txt";
            uploadButton.sendKeys(path);
        }
}
