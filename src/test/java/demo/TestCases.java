package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {

        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform?pli=1");
        WebElement name = driver
                .findElement(By.xpath("//div[@class='AgroKb']//div[contains(@class, 'rFrNMe')]//input[@type='text']"));
        name.sendKeys("Preethi Kishore");
        WebElement answer = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
        answer.sendKeys("I want to be the best QA Engineer! 1710572021");
        //comments

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement experience = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='i22']//div[@class='AB7Lab Id5V1']")));
        experience.click();

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement Java = wait1
                .until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='uHMk6b fsHoPb'])[1]")));
        Java.click();

        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement selenium = wait2
                .until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='uHMk6b fsHoPb'])[2]")));
        selenium.click();

        WebElement titlesDropDown = driver.findElement(By.xpath("//span[contains(text(),'Choose')]"));
        titlesDropDown.click();

        WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
       
        WebElement titleOption = wait3
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']//span[@class='vRMGwf oJeWuf'][normalize-space()='Mrs']")));
        titleOption.click();

        WebElement datePicker = driver.findElement(By.xpath("//input[@type='date']"));
        datePicker.clear();

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        today = today.minusDays(7);
        String formattedDate = today.format(formatter);
        datePicker.sendKeys(formattedDate);

        WebElement hour = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        hour.sendKeys("07");
        WebElement minute = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        minute.sendKeys("30");
        WebElement submitButton = driver.findElement(By.xpath("//span[contains(text(),'Submit')]"));
        submitButton.click();

        WebElement confirmationMessage = driver
                .findElement(By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]"));
        System.out.println("Confirmation Message: " + confirmationMessage.getText());
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}