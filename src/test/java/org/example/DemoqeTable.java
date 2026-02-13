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
import java.util.ArrayList;
import java.util.List;

public class DemoqeTable {

            @Test
            public  void getData(){

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications");
                WebDriver driver = new ChromeDriver(options);
                driver.get("https://demoqa.com/");
                driver.manage().window().maximize();


                WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement books=wait.until(

                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text()='Book Store Application']"))
                );

                JavascriptExecutor js=(JavascriptExecutor)driver;
                js.executeScript(
                        "arguments[0].scrollIntoView(true);",books
                );
                books.click();
                By classLocator=By.className("rt-td");
                List<WebElement> allInfo=wait.until(

                        ExpectedConditions.visibilityOfAllElementsLocatedBy(classLocator)
                );

                List<String> bookInfo=new ArrayList<>();

                for(WebElement e:allInfo){

                        String text=e.getText().trim();
                        if(!text.isEmpty()){
                            bookInfo.add(text);
                        }
                }

                for (String s:bookInfo){
                    System.out.print(s+"|");
                }
            }
}
