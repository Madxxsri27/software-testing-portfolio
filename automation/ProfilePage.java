import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class ProfilePage {
    private final WebDriver driver;
    private final By connectButtons = By.xpath("//button[normalize-space()='Connect']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean clickFirstConnect() {
        List<WebElement> buttons = driver.findElements(connectButtons);
        for (WebElement button : buttons) {
            if (button.isDisplayed() && button.isEnabled()) {
                button.click();
                return true;
            }
        }
        return false;
    }
}
