package com.vtiger.utilities;

import com.vtiger.stepsdefinitions.basesteps;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommonMethods {

    private WebDriver driver;
    private WebDriverWait wait;

    public CommonMethods(WebDriver driver)
    {
        this.driver = driver;
        wait  = new WebDriverWait(driver, Duration.ofSeconds(1));

    }




    public void setInput(WebElement elm, String value, String msg)
    {
        try
        {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.clear();
            elm.sendKeys(value);
            basesteps.logger.pass(msg);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            basesteps.logger.fail("Unable to Input text due to error "+e.getMessage());
        }
    }

    public void clickELement(WebElement elm, String msg)
    {
        try
        {
            wait.until(ExpectedConditions.elementToBeClickable(elm));
            elm.click();
            basesteps.logger.pass(msg);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            basesteps.logger.fail("Unable to click due to error "+e.getMessage());
        }
    }

    public void ElementDisplay(WebElement elm, String msg)
    {
        try
        {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.isDisplayed();
            basesteps.logger.pass(msg);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            basesteps.logger.fail("Element not found due to error "+e.getMessage());
        }
    }

    public void verifyGetText(WebElement elm, String txt, String msg)
    {
        try
        {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.getText().equals(txt);
            basesteps.logger.pass(msg);

        } catch (Exception e) {
            System.out.println(e.getMessage());
            basesteps.logger.fail("Unable to retrive text due to error "+e.getMessage());
        }
    }






}
