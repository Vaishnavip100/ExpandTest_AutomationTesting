package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import pages.NotesPage;

public class NotesTest extends BaseTest {
    private HomePage hp;
    private NotesPage notes;

    @BeforeMethod
    public void setUpNotes() {
        hp=new HomePage(getDriver());
        hp.goToNotes();
        
        notes=new NotesPage(getDriver());
        notes.clickLoginBtn();
        notes.login("vaishnaviperumalla@gmail.com", "Password123");
        notes.waitForNotesPage();
    }

    //Create Note
    @Test
    public void verifyCreateNote() {
        String title="Note_" + System.currentTimeMillis();
        String desc="Automation Description";

        notes.createNote(title, desc, "Work");

        Assert.assertTrue(notes.isNotePresent(title),"Note was not created successfully");
    }

    //Edit Note
    @Test
    public void verifyEditNote() {
        String title="EditNote_" + System.currentTimeMillis();
        String desc="Initial Desc";
        notes.createNote(title, desc, "Work");

        String updatedTitle=title + "_Updated";
        String updatedDesc="Updated Description";

        notes.editNote(title, updatedTitle, updatedDesc);

        Assert.assertTrue(notes.isNotePresent(updatedTitle),"Note was not updated");
    }

    //Delete Note
    @Test
    public void verifyDeleteNote() {
        String title="DeleteNote_" + System.currentTimeMillis();
        notes.createNote(title, "To be deleted", "Work");
        notes.deleteNote(title);

        Assert.assertFalse(notes.isNotePresent(title),"Note still present after deletion");
    }

    //Filter Notes
    @Test
    public void verifyFilterNotes() {
        String workTitle="WorkNote_" + System.currentTimeMillis();
        String personalTitle="PersonalNote_" + System.currentTimeMillis();

        notes.filterByCategory("All");

        notes.createNote(workTitle, "Desc", "Work");
        notes.waitForNote(workTitle);

        notes.createNote(personalTitle, "Desc", "Personal");
        notes.waitForNote(personalTitle);

        notes.filterByCategory("Work");
        notes.waitForNoteToDisappear(personalTitle);

        Assert.assertFalse(notes.isNotePresent(personalTitle),"Filter failed: Personal note still visible");
    }
}