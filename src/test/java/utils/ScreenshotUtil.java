package utils;

import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static void capture(WebDriver driver, String name, String saveDir) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dir = new File(saveDir);
            if (!dir.exists()) dir.mkdirs();

            String fullPath = saveDir + File.separator + name + ".png";
            FileUtils.copyFile(src, new File(fullPath));
            System.out.println("Saved: " + fullPath);

            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, new ByteArrayInputStream(bytes));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

