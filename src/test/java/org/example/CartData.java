package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartData {

    static int price;

        @Test
        public void validateAmount(){

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-notifications");
            WebDriver driver = new ChromeDriver(options);
            driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
            driver.manage().window().maximize();

            WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement brokoliCart=wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='ADD TO CART'][1]"))
            );
            brokoliCart.click();

            WebElement brokoliPrice=wait.until(

                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div/following-sibling::p[text()='120']"))
            );
            System.out.println("Brokoli Price:"+brokoliPrice.getText());
            int brokPrice=Integer.parseInt(brokoliPrice.getText());


            WebElement flowerCart=wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Cauliflower - 1 Kg']/following::button[text()='ADD TO CART'][1]"))
            );
            flowerCart.click();

            WebElement flowerPrice=wait.until(

                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Cauliflower - 1 Kg']/following::p[text()='60'][1]"))
            );
            System.out.println("Cauliflower Price:"+flowerPrice.getText());
            int cauliPrice=Integer.parseInt(flowerPrice.getText());

            price=brokPrice+cauliPrice;

            WebElement totalPrice=wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[text()='Price']/following::strong[1]"))
            );

            int total=Integer.parseInt(totalPrice.getText());
            System.out.println(total);

            if(price==total){

                System.out.println("Price match");
            }else {
                System.out.println("Price not match");
            }


        }
}
