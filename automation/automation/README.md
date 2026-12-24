# Automation

Selenium + TestNG automation scripts.

## Files
- `LinkedinConnect.java` - Main script, reads companies and sends connect requests
- `SearchPage.java` - Page Object for LinkedIn search
- `companies.txt` - List of target companies
- `history.txt` - Companies already contacted
- `pom.xml` - Maven dependencies (Selenium, TestNG, Appium)
- `testng.xml` - TestNG suite

## Run
```bash
mvn clean package
java -jar target/linkedin-connect.jar
