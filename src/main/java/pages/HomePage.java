package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;

public class HomePage extends BasePage {
    private By homeHeader=By.xpath("//h1[contains(text(),'Dashboard')]");
    private By loginTryBtn=By.xpath("//a[normalize-space()='Test Login Page']");
    
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    public void goToLoginPage() {
    	click(loginTryBtn);
    }

    public boolean isHomePageLoaded() {
        return waitForElement(homeHeader).isDisplayed();
    }

    
    private By notesMenu=By.xpath("//a[contains(text(),'Notes')]");

    public void goToNotes() {
        click(notesMenu);
    }
    
    
    private By webInputsCard=By.xpath("//a[normalize-space()='Web inputs']");
    public void goToInputsPage() {
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(webInputsCard));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        element.click();
    }
    
    
    private By radioBtn=By.xpath("//a[normalize-space()='Radio Buttons']");

    public void goToRadio() {
        click(radioBtn);
    }
    
    
    private By checkBoxesBtn=By.xpath("//a[normalize-space()='Check Boxes']");

    public void goToCheckboxes() {
        click(checkBoxesBtn);
    }
    
    
    private By dropDownList=By.xpath("//a[normalize-space()='Dropdown List']");

    public void goToDropdown() {
        click(dropDownList);
    }
    
    
    private By jsDialogsLink=By.xpath("//a[@href='/js-dialogs']");

    public void goToJsAlerts() {
        click(jsDialogsLink);
    }
    
    
    private By registerLink=By.xpath("//a[normalize-space()='Test Register Page']");

    public void goToRegister() {
        click(registerLink);
    }
}