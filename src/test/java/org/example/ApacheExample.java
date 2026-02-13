package org.example;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ApacheExample {

    @Test
    public void addData() throws IOException, InterruptedException {
        Log.info("--- Test Case Started: addData ---");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        List<String> ls = new ArrayList<>();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        Log.info("Started Code");
        FileInputStream file = new FileInputStream("testdata/Book1.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        XSSFSheet sheet = workbook.getSheet("Sheet1");

        int totalRow = sheet.getLastRowNum();
        Log.info("Total rows found in Excel: " + totalRow);

        for (int r = 1; r <= totalRow; r++) {
            XSSFRow row = sheet.getRow(r);
            for (int c = 0; c < row.getLastCellNum(); c++) {
                ls.add(row.getCell(c).toString());
            }
        }
        workbook.close();
        Log.info("Data added to the list" + ls.size());

        driver.get("https://demoqa.com/automation-practice-form");
        Log.info("Navigated to: " + driver.getCurrentUrl());
        driver.findElement(By.id("firstName")).sendKeys(ls.get(0));
        driver.findElement(By.id("lastName")).sendKeys(ls.get(1));
        driver.findElement(By.id("userEmail")).sendKeys(ls.get(2));
        Log.info("Added Name,Last Name and Email");
        WebElement radioMail = driver.findElement(By.id("gender-radio-1"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", radioMail);
        Log.info("Gender Mail Click");
        driver.findElement(By.id("userNumber")).sendKeys("9999999999");
        Log.info("DOB Set");
        driver.findElement(By.id("dateOfBirthInput")).click();
        new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText("August");
        new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("2003");
        driver.findElement(By.xpath("//div[@aria-label='Choose Thursday, August 7th, 2003']")).click();
        WebElement submit = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submit);
        Log.info("Submit button clicked.");
        Thread.sleep(2000);
        WebElement closeButton = driver.findElement(By.id("closeLargeModal"));
        js.executeScript("arguments[0].click();", closeButton);
        driver.quit();
    }
}