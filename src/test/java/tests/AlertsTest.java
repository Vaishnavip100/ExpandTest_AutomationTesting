package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertsPage;
import pages.HomePage;

public class AlertsTest extends BaseTest {
    private AlertsPage alerts;

    @BeforeMethod
    public void setup() {
        HomePage home=new HomePage(getDriver());
        home.goToJsAlerts();
        alerts=new AlertsPage(getDriver());
    }

    //JS Alert
    @Test
    public void verifyJsAlert() {
        alerts.clickJsAlert();
        alerts.acceptAlert();
        Assert.assertTrue(alerts.getResultText().contains("OK"),"JS Alert validation failed");
    }

    //JS Confirm
    @Test
    public void verifyJsConfirmDismiss() {
        alerts.clickJsConfirm();
        alerts.dismissConfirm();
        Assert.assertTrue(alerts.getResultText().contains("Cancel"),"JS Confirm dismiss failed");
    }

    //JS Prompt
    @Test
    public void verifyJsPrompt() {
        alerts.clickJsPrompt();
        alerts.enterPromptText("Vaishnavi");
        Assert.assertTrue(alerts.getResultText().contains("Vaishnavi"),"JS Prompt validation failed");
    }
}