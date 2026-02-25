package com.capstone.stepdefinitions;

import org.testng.Assert;
import com.capstone.base.BaseClass;
import com.capstone.pages.HomePage;
import com.capstone.pages.CommunityPage;
import io.cucumber.java.en.*;

public class WordPressSteps extends BaseClass {

    HomePage home;
    CommunityPage community;

    @Given("User launches WordPress website")
    public void launchWebsite() {
        setup();
        home = new HomePage(driver);
        community = new CommunityPage(driver);
    }

    @When("User mouse hover on Extend and clicks Get WordPress")
    public void hoverAndClick() throws InterruptedException {
        home.mouseHoverOnExtend();
        home.clickGetWordPress();
    }

    @Then("Verify the middle text as {string}")
    public void verifyMiddleText(String expected) {
        String actual = home.getMiddlePageText();
        Assert.assertEquals(actual, expected);   
    }

    @When("User clicks on Community")
    public void clickCommunity() {
        home.clickCommunity();
    }

    @When("User clicks on Photo Directory")
    public void clickPhotoDirectory() {
        community.clickPhotoDirectory();
    }

    @When("User searches photo with name {string}")
    public void searchPhoto(String name) {
        community.searchPhoto(name);
    }

    @Then("Verify images are displayed")
    public void verifyImages() {
        Assert.assertTrue(community.areImagesDisplayed());  
        tearDown();
    }
}