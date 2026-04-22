package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.NotesPage;
import pages.RegisterPage;

public class FormValidationsTest extends BaseTest{
	
	//Submit create note with empty title
	@Test
	public void verifyEmptyTitleValidation() {
		HomePage hp=new HomePage(getDriver());
        hp.goToNotes();
        
        NotesPage notes=new NotesPage(getDriver());
        notes.clickLoginBtn();
        notes.login("vaishnaviperumalla@gmail.com", "Password123");

	    notes.createNote("", "Hello Everyone!", "Personal");

	    Assert.assertTrue(notes.getTitleError().contains("required"),"Validation message not displayed for empty title");
	}
	
	//Submit registration with a password below the minimum length
	@Test
	public void verifyPasswordValidation() {
	    HomePage hp=new HomePage(getDriver());
	    hp.goToRegister();

	    RegisterPage register=new RegisterPage(getDriver());
	    register.enterUsername("testuser");
	    register.enterPassword("123");
	    register.enterConfirmPassword("123");
	    register.clickRegister();

	    Assert.assertTrue(register.getPasswordError().contains("Password must be"),"Password validation not working");
	}
	
	//Submit login with invalid email
	@Test
	public void verifyInvalidEmailValidation() {
	    HomePage hp=new HomePage(getDriver());
	    hp.goToLoginPage();

	    LoginPage login=new LoginPage(getDriver());
	    login.login("invalid","Password123");
	    
	    Assert.assertTrue(login.getErrorMessage().contains("username is invalid"),"Validation message mismatch");
	}
}
