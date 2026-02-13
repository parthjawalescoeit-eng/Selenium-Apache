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
import java.util.List;

public class AcademyTable {

        @Test
        public void getTableData(){

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            WebDriver driver = new ChromeDriver(options);
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            driver.manage().window().maximize();

            WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement example=wait.until(

                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//legend[text()='Web Table Example']"))
            );

            JavascriptExecutor js=(JavascriptExecutor)driver;
            js.executeScript(
                    "arguments[0].scrollIntoView(true);",example
            );

            List<WebElement> tableData=wait.until(

                    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//table)[1]/tbody/tr[not(th)]/td"))
            );

            System.out.println("Printing All the Data");

            for (WebElement e:tableData){

                System.out.print(e.getText()+"|");
            }

            List<WebElement> row4Data=wait.until(

                    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//table)[1]/tbody/tr[not(th)][4]"))
            );
            System.out.println();
            System.out.println("Printing 4th row Data");

            for (WebElement e:row4Data){

                System.out.print(e.getText()+"|");
            }
            System.out.println();

            List<WebElement> priceData=wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//table)[1]/tbody/tr[not(th)]/td[3]"))
            );

            System.out.println("Printing Price data");
            for (WebElement e:priceData){
                System.out.print(e.getText()+"|");
            }


        }
}
