import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class LinkedinConnect {
    public static void main(String[] args) throws Exception {
        List<String> companies = Files.readAllLines(Path.of("companies.txt"));
        Set<String> done = new HashSet<>();
        Path history = Path.of("history.csv");
        if (Files.exists(history)) {
            for (String line : Files.readAllLines(history)) {
                done.add(line.split(",")[0].trim().toLowerCase());
            }
        }

        WebDriver driver = new ChromeDriver();
        try {
            driver.get("https://www.linkedin.com/login");
            System.out.println("Login pannitu Enter adinga...");
            new Scanner(System.in).nextLine();

            SearchPage search = new SearchPage(driver);
            ProfilePage profile = new ProfilePage(driver);
            InviteModal invite = new InviteModal(driver);

            for (String company : companies) {
                company = company.trim();
                if (company.isEmpty() || done.contains(company.toLowerCase())) continue;

                search.searchCompany(company);
                Thread.sleep(3000);
                search.openPeopleResults();
                Thread.sleep(3000);

                int sent = 0;
                while (sent < 5 && profile.clickFirstConnect()) {
                    Thread.sleep(2000);
                    invite.sendWithoutNote();
                    sent++;
                    Thread.sleep(2000);
                }

                try (BufferedWriter w = Files.newBufferedWriter(history,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                    w.write(company + "," + LocalDate.now() + "," + sent + ",done");
                    w.newLine();
                }
                System.out.println(company + " done: " + sent);
            }
        } finally {
            driver.quit();
        }
    }
}
