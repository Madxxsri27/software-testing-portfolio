import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ProfilePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By connectButtons = By.xpath("//button[normalize-space()='Connect']");
    private final By moreButton = By.xpath("//button[normalize-space()='More']");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public List<WebElement> getConnectButtons() {
        return driver.findElements(connectButtons);
    }

    public boolean clickFirstConnect() {
        List<WebElement> buttons = getConnectButtons();
        if (buttons.isEmpty()) return false;
        wait.until(ExpectedConditions.elementToBeClickable(buttons.get(0))).click();
        return true;
    }
}
