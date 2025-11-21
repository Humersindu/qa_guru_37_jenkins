package tests;

import com.codeborne.selenide.Configuration;
import helpers.Attachment1;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.Map;


public class BaseTest {

    @BeforeAll
    public static void setUp() {
        Configuration.headless = false;
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
        Configuration.timeout = 9000;
        Configuration.holdBrowserOpen = true;
        //Configuration.remote = "https://user1:1234@Selenoid.autotest.cloud/wd/hub";

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("selenoid:options", Map.<String, Object>of(
                "enableVNC", true,
                "enableVideo", true
        ));
        Configuration.browserCapabilities = capabilities;
    }

    @AfterEach
    void addAttachment() {
        Attachment1.screenshotAs("Last screenshot");
        Attachment1.pageSource();
        Attachment1.browserConsoleLogs();
    }
}
