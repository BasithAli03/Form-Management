package coreUtilities.utils;

import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommonEvents {
    WebDriver driver;

    public CommonEvents(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement findElement(By loc) {
        return driver.findElement(loc);
    }

    public List<WebElement> getWebElements(By loc) {
        return driver.findElements(loc);
    }

    public void click(By loc) {
        driver.findElement(loc).click();
    }

    public void sendKeys(By loc, String val) {
        driver.findElement(loc).sendKeys(val);
    }

    public String getText(By loc) {
        return driver.findElement(loc).getText();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isDisplayed(By loc) {
        try {
            return driver.findElement(loc).isDisplayed();
        } catch(Exception e) {
            return false;
        }
    }

    public boolean isSelected(By loc) {
        try {
            return driver.findElement(loc).isSelected();
        } catch(Exception e) {
            return false;
        }
    }

    public String getAttribute(By loc, String attribute) {
        return driver.findElement(loc).getAttribute(attribute);
    }

    public boolean waitForElementClickable(By loc, int sec) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(sec))
                .until(ExpectedConditions.elementToBeClickable(loc));
            return true;
        } catch(Exception e) {
            return false;
        }
    }

	public void navigateTo(String url) {
		// TODO Auto-generated method stub
		driver.get(url);
	}
}
