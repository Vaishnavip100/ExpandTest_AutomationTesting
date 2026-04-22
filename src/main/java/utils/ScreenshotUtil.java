package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String testName) {

        try {
            String screenshotDir=System.getProperty("user.dir") + "/screenshot/";
            Files.createDirectories(Paths.get(screenshotDir));

            File src=((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String path=screenshotDir + testName + ".png";
            Files.copy(src.toPath(), new File(path).toPath());

            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}