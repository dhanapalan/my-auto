package com.automation.main;

import com.automation.pages.SeleniumHomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://selenium.dev");
            SeleniumHomePage homePage = new SeleniumHomePage(driver);
            System.out.println("Page title: " + homePage.getTitle());
            System.out.println("Logo displayed: " + homePage.isLogoDisplayed());
        } finally {
            driver.quit();
        }
    }
}
