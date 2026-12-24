# Automation

Selenium + TestNG automation scripts.

## Files
- `LinkedinConnect.java` - Main script
- `SearchPage.java` - Page Object for search
- `ProfilePage.java` - Page Object for profiles
- `InviteModal.java` - Page Object for invite popup
- `companies.txt` - Target companies
- `history.csv` - Companies already contacted
- `pom.xml` - Maven dependencies
- `testng.xml` - TestNG suite

## Run
```bash
mvn clean package
java -jar target/linkedin-connect.jar
