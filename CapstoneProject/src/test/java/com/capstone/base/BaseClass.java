package com.capstone.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;

    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://wordpress.org/");
        driver.manage().window().maximize();
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("WordPress.org"));
    }

    public void tearDown() {
        driver.quit();
    }
}