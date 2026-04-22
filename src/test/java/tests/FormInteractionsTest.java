package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.InputsPage;
import pages.RadioPage;

public class FormInteractionsTest extends BaseTest {
    private InputsPage inputs;

    @BeforeMethod
    public void setup() {
        HomePage home=new HomePage(getDriver());
        home.goToInputsPage();

        inputs=new InputsPage(getDriver());
    }

    //Text Input
    @Test
    public void verifyTextInputs() {
        inputs.enterNumber("123");
        inputs.enterText("Vaishnavi");
        inputs.enterPassword("Password123");
        inputs.enterDate("19-04-2026");

        Assert.assertEquals(inputs.getTextValue(),"Vaishnavi","Text input not working");
    }

    //Dropdown
    @Test
    public void verifyDropdown() {
    	HomePage hp=new HomePage(getDriver());
        hp.goToDropdown();

        InputsPage page=new InputsPage(getDriver());
        page.selectDropdown("Option 1");

        Assert.assertEquals(page.getSelectedOption(),"Option 1","Dropdown selection failed");
        
    }

    //Checkbox
    @Test
    public void verifyCheckboxes() {
        HomePage hp=new HomePage(getDriver());
        hp.goToCheckboxes();

        InputsPage page=new InputsPage(getDriver());

        page.toggleCheckbox("Checkbox 1");
        Assert.assertTrue(page.isCheckboxSelected("Checkbox 1"));

        page.toggleCheckbox("Checkbox 1");
        Assert.assertFalse(page.isCheckboxSelected("Checkbox 1"));

        if (page.isCheckboxSelected("Checkbox 2")) {
            page.toggleCheckbox("Checkbox 2");
        }

        page.toggleCheckbox("Checkbox 2");
        Assert.assertTrue(page.isCheckboxSelected("Checkbox 2"));

        page.toggleCheckbox("Checkbox 2");
        Assert.assertFalse(page.isCheckboxSelected("Checkbox 2"));
    }

    //Radio Button
    @Test
    public void verifyRadioButtons() {
        HomePage hp=new HomePage(getDriver());
        hp.goToRadio();

        RadioPage rp=new RadioPage(getDriver());
        rp.closeAdIfPresent();

        rp.selectColor("Yellow");
        Assert.assertTrue(rp.isColorSelected("Yellow"));

        rp.selectColor("Red");
        Assert.assertTrue(rp.isColorSelected("Red"));
        Assert.assertFalse(rp.isColorSelected("Yellow"));
        Assert.assertFalse(rp.isColorSelected("Blue"));
        Assert.assertFalse(rp.isColorSelected("Black"));
    }
}