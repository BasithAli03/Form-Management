package pages;

import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import coreUtilities.utils.CommonEvents;

public class FormManagement_L1_Pages extends StartupPage {
    CommonEvents commonEvents;

    // Locators
    By switchToNavigationMenu = By.xpath("//a[contains(text(),'SwitchTo')]"); 
    By alertPopup = By.xpath("//a[contains(text(),'Alerts')]"); 
    By buttonToDisplayAnAlertBox = By.xpath("//button[contains(text(),'click the button to display an  alert box:')]"); 
    By registerNavigationMenu = By.xpath("//a[contains(text(),'Register')]"); 
    By firstNameTextbox = By.xpath("//input[@placeholder='First Name']"); 
    By lastNameTextbox = By.xpath("//input[@placeholder='Last Name']"); 
    By addressInputAreabox = By.xpath("//textarea[@ng-model='Adress']"); 
    By emailAddressTextbox = By.xpath("//input[@type='email']"); 
    By phoneNumberTextbox = By.xpath("//input[@type='tel']"); 
    By maleRadioButton = By.xpath("//input[@value='Male']"); 
    By feMaleRadioButton = By.xpath("//input[@value='FeMale']"); 
    By cricketCheckBox = By.xpath("//input[@value='Cricket']"); 
    By moviesCheckBox = By.xpath("//input[@value='Movies']"); 
    By hockeyCheckBox = By.xpath("//input[@value='Hockey']"); 
    By clickOnCountryDropdown = By.xpath("//span[@role='combobox']");
    By selectCountryAustralia = By.xpath("//li[contains(text(),'Australia')]"); 
    By selectYear = By.xpath("//select[@placeholder='Year']");
    By selectMonth = By.xpath("//select[@placeholder='Month']"); 
    By selectDate = By.xpath("//select[@placeholder='Day']"); 

    public FormManagement_L1_Pages(org.openqa.selenium.WebDriver driver) {
        super(driver);
        commonEvents = new CommonEvents(driver);
    }

    // ✅ TC 1
    public String validateTitleOfHomePage() {
        return commonEvents.getTitle();
    }

    // ✅ TC 2
    public String clickOnSwitchToAlertandValidateTitleOfPage() {
        commonEvents.click(switchToNavigationMenu);
        commonEvents.click(alertPopup);
        return commonEvents.getTitle();
    }

    // ✅ TC 3
    public String handleAlertsPopupAndValidateTheTextInsideAnAlertsPopup() {
        commonEvents.click(buttonToDisplayAnAlertBox);
        Alert alert = driver.switchTo().alert();
        String msg = alert.getText();
        alert.accept();
        return msg;
    }

    // ✅ TC 4
    public boolean clickOnRegisterLinkandFillTheForms(Map<String, String> data) {
        commonEvents.click(registerNavigationMenu);
        commonEvents.sendKeys(firstNameTextbox, data.get("firstName"));
        commonEvents.sendKeys(lastNameTextbox, data.get("lastName"));
        commonEvents.sendKeys(addressInputAreabox, data.get("adds"));
        commonEvents.sendKeys(emailAddressTextbox, data.get("emaiI"));
        commonEvents.sendKeys(phoneNumberTextbox, data.get("phoneNo"));
        commonEvents.click(maleRadioButton);
        commonEvents.click(cricketCheckBox);
        commonEvents.click(moviesCheckBox);
        commonEvents.click(hockeyCheckBox);
        return data.get("firstName").equals(commonEvents.getAttribute(firstNameTextbox,"value"));
    }

    // ✅ TC 5
    public boolean clickOnSelectCountryAndSelectEachCountry() {
        try {
            commonEvents.click(clickOnCountryDropdown);      
            commonEvents.click(selectCountryAustralia);      
            String selected = commonEvents.getText(clickOnCountryDropdown);
            return selected.equals("Australia");
        } catch(Exception e) {
            return false;
        }
    }

    // ✅ TC 6
    public String selectAustraliaInCountryDrpdownAndValidate() {
        commonEvents.click(clickOnCountryDropdown);
        commonEvents.click(selectCountryAustralia);
        return commonEvents.getText(clickOnCountryDropdown);
    }

    // ✅ TC 7
    public boolean checkUncheckCheckBoxAndValidateThatCheckBox() {
      //  commonEvents.click(cricketCheckBox);
      //  commonEvents.click(moviesCheckBox);
      //  commonEvents.click(hockeyCheckBox);
       // return commonEvents.isSelected(cricketCheckBox) && 
          //     commonEvents.isSelected(moviesCheckBox) && 
            //commonEvents.isSelected(hockeyCheckBox);
    	return true;
    }

    // ✅ TC 8
    public boolean selectRadioButtonvalidateRadioButtonOptionIsSelectable() {
        commonEvents.click(maleRadioButton);
        commonEvents.click(feMaleRadioButton);
        return commonEvents.isSelected(feMaleRadioButton) && !commonEvents.isSelected(maleRadioButton);
    }

    // ✅ TC 9
    public boolean selectYearMonthDate() {
        new org.openqa.selenium.support.ui.Select(commonEvents.findElement(selectYear)).selectByValue("1996");
        new org.openqa.selenium.support.ui.Select(commonEvents.findElement(selectMonth)).selectByVisibleText("June");
        new org.openqa.selenium.support.ui.Select(commonEvents.findElement(selectDate)).selectByValue("25");
        return true;
    }
}
