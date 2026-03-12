package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.SeleniumHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SeleniumHomePageTest extends BaseTest {

    @Test
    public void testPageTitle() {
        driver.get(config.getProperty("base.url"));
        SeleniumHomePage homePage = new SeleniumHomePage(driver);
        String title = homePage.getTitle();
        Assert.assertTrue(title.contains("Selenium"), "Page title should contain 'Selenium'");
    }

    @Test
    public void testLogoIsDisplayed() {
        driver.get(config.getProperty("base.url"));
        SeleniumHomePage homePage = new SeleniumHomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be visible");
    }
}
