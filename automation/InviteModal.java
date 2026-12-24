import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InviteModal {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By sendWithoutNote = By.xpath("//button[normalize-space()='Send without a note']");
    private final By sendButton = By.xpath("//button[normalize-space()='Send']");
    private final By addNoteButton = By.xpath("//button[normalize-space()='Add a note']");
    private final By noteBox = By.id("custom-message");

    public InviteModal(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void sendWithoutNote() {
        wait.until(ExpectedConditions.elementToBeClickable(sendWithoutNote)).click();
    }

    public void sendWithNote(String message) {
        wait.until(ExpectedConditions.elementToBeClickable(addNoteButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(noteBox)).sendKeys(message);
        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }
}
