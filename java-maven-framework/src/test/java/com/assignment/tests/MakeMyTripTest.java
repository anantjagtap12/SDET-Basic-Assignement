
package com.assignment.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class MakeMyTripTest {

    WebDriver driver;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
    }

    @Test
    public void verifyFlightsAndOneWay(){

        driver.findElement(By.xpath("//span[text()='Flights']")).click();
        driver.findElement(By.xpath("//li[text()='OneWay']")).click();

        driver.findElement(By.xpath("//label[@for='fromCity']")).click();
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("Delhi");

        driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("Mumbai");
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
