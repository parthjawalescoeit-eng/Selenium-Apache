package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.List;

public class SamsungDescription{

    @Test
    public void mobiles() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        driver.navigate().to("https://www.flipkart.com/");
        driver.manage().window().maximize();


        WebElement searchBox=driver.findElement(By.xpath("//input[@type='text']"));
        searchBox.sendKeys("Samsung Mobiles"+ Keys.ENTER);
        Thread.sleep(2000);

        WebElement ram4=driver.findElement(By.xpath("//div[@class='buvtMR' and text()='4 GB']"));
        ram4.click();
        Thread.sleep(2000);

        WebElement ram6=driver.findElement(By.xpath("//div[@class='buvtMR' and text()='6 GB']"));
        ram6.click();
        Thread.sleep(2000);

        WebElement pageNo=driver.findElement(By.linkText("10"));
        pageNo.click();
        Thread.sleep(2000);

        List<WebElement> mobileList=driver.findElements(By.className("RG5Slk"));


        for (int i = 0; i < mobileList.size(); i++) {
            String name = driver.findElements(By.className("RG5Slk")).get(i).getText().trim();
            String ram  = driver.findElements(By.xpath(".//li[contains(text(),'RAM')]")).get(i).getText().trim();
            String RamOnly[]= ram.split(" ");
            String ramInfo=RamOnly[0];
            System.out.println(name + " : " +ramInfo+"GB Ram");
        }

        driver.quit();
    }
}