package com.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }


    By extendMenu = By.xpath("//span[normalize-space()='Extend']");
    By getWordPress = By.xpath("//a[@class='global-header__desktop-get-wordpress global-header__get-wordpress']");
    By middleText = By.xpath("//h1[normalize-space()='Get WordPress']");
    By communityMenu = By.xpath("//span[normalize-space()='Community']");


    public void mouseHoverOnExtend() throws InterruptedException {
        Actions act = new Actions(driver);
        WebElement element = driver.findElement(extendMenu);
        act.moveToElement(element).perform();
        element.click();
        Thread.sleep(3000);
    }

    public void clickGetWordPress() {
        driver.findElement(getWordPress).click();
    }

    public String getMiddlePageText() {
        return driver.findElement(middleText).getText();
    }

    public void clickCommunity() {
        driver.findElement(communityMenu).click();
    }
}