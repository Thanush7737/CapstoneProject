package com.capstone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommunityPage {

    WebDriver driver;

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }


    By photoDirectory = By.xpath("//span[normalize-space()='Photo Directory']");
    By searchBox = By.xpath("//input[@id='wp-block-search__input-8']");
    By searchButton = By.xpath("//form[@class='wp-block-search__button-inside wp-block-search__icon-button is-style-secondary-search-control wp-block-search']//button[@aria-label='Search']");
    By imagesList = By.xpath("//img");


    public void clickPhotoDirectory() {
        driver.findElement(photoDirectory).click();
    }

    public void searchPhoto(String name) {
        driver.findElement(searchBox).sendKeys(name);
        driver.findElement(searchButton).click();
    }

    public boolean areImagesDisplayed() {
        return driver.findElements(imagesList).size() > 0;
    }
}