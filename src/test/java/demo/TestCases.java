package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Collections;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public void testCase01() throws InterruptedException{
        // Navigate to flipkart page
        driver.get("http://www.flipkart.com/");
        Thread.sleep(3000);
        System.out.println("wait 1");
        WebElement closeLoginalert = driver.findElement(By.xpath("//span[@class='b3wTlE']"));
        //Click to close the login pop up window
        Wrappers.clickOnElement(driver, closeLoginalert);
        Thread.sleep(3000);
        System.out.println("wait 2");
        WebElement searchInputBox = driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]"));
        //Type Washing Machine in the Search field
        Wrappers.enterText(searchInputBox, "Washing Machine");
        Wrappers.pressEnterKey(driver);
        Thread.sleep(3000);
        System.out.println("wait 3");
        WebElement popularityElement = driver.findElement(By.xpath("//div[text()='Popularity']"));
        //Click on the Popularity to sort the results with Popularity 
        Wrappers.clickOnElement(driver, popularityElement);
        Thread.sleep(3000);
        System.out.println("wait 4");
        //Retrieve the list of results 
        List<WebElement> ratingElements = driver.findElements(By.xpath("//div[@class='QSCKDh eRsYMo']//div[@class='MKiFS6']"));
        int count=0;
        for (WebElement ratingElement: ratingElements){
            Double rating = Double.parseDouble(ratingElement.getText().trim());
            //System.out.println(rating);
                if(rating <= 4){
                    count++;
                }
            }
        //print the count of the washing machines which have ratings equal or less than 4    
        System.out.println("Number of Washing Machines which have rating less than or equal to 4 are : "+count);
    }

    @Test
    public void testCase02() throws InterruptedException{
        // Navigate to flipkart page
        driver.get("http://www.flipkart.com/");
        Thread.sleep(3000);
        System.out.println("wait 1");
        //WebElement closeLoginalert = driver.findElement(By.xpath("//span[@class='b3wTlE']"));
        //Click to close the login pop up window
        //Wrappers.clickOnElement(driver, closeLoginalert);
        //Thread.sleep(3000);
        //System.out.println("wait 2");
        WebElement searchInputBox = driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]"));
        //Type Washing Machine in the Search field
        Wrappers.enterText(searchInputBox, "iPhone");
        Wrappers.pressEnterKey(driver);
        Thread.sleep(3000);
        System.out.println("wait 2");
        //List<WebElement> titles = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
        List<WebElement> discounts = driver.findElements(By.xpath("//div[@class='HQe8jr']"));

        for (WebElement discount:discounts) {


            String discountValue = discount.getText().replace("% off", "").trim();

            int discountInteger = Integer.parseInt(discountValue);

            if (discountInteger > 17) {
                String title = discount.findElement(By.xpath(".//ancestor::div[@class='ZFwe0M row']//div[@class='RG5Slk']")).getText();
                System.out.println(title + " - " + discountInteger + "% off");
            }
        } 
    }

    @Test
    public void testCase03() throws InterruptedException{
        // Navigate to flipkart page
        driver.get("http://www.flipkart.com/");
        Thread.sleep(3000);
        System.out.println("wait 1");
        WebElement searchInputBox = driver.findElement(By.xpath("(//input[@class='nw1UBF v1zwn25'])[1]"));
        //Type Washing Machine in the Search field
        Wrappers.enterText(searchInputBox, "Coffee Mug");
        Wrappers.pressEnterKey(driver);
        Thread.sleep(3000);
        System.out.println("wait 2");
        Wrappers.checkBox(driver);
        Thread.sleep(3000);
        System.out.println("wait 2");
        List<WebElement> reviews = driver.findElements(By.xpath("//span[@class='PvbNMB']"));
        List<WebElement> titles = driver.findElements(By.xpath("//a[@class='pIpigb']"));
        List<WebElement> imageURL = driver.findElements(By.xpath("//img[@class='UCc1lI']"));

        Map<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());

        for (int i = 0; i < reviews.size(); i++) {

            int review = Integer.parseInt(reviews.get(i).getText().replace("(", "").replace(")","").replace(",", "").trim());

            map.put(review, i);

        } 

        int count = 0;
        for (Integer review : map.keySet()) {
            if(count == 5){
                break;
            }

            int index = map.get(review);

            System.out.println("Title: " + titles.get(index).getText());
            System.out.println("Image URL: " + imageURL.get(index).getAttribute("src"));
            System.out.println("Reviews: " + review);

            count++;
        }
    }
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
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

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}