package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SeleniumHomePage extends BasePage {

    @FindBy(css = "a.navbar-brand")
    private WebElement logo;

    @FindBy(css = "a[href='/documentation']")
    private WebElement documentationLink;

    public SeleniumHomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }

    public void clickDocumentation() {
        click(documentationLink);
    }
}
