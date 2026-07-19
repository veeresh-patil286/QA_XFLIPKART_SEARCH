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

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test (description = "TC01 - Washing Machine")
    public void testCase01() throws IOException, InterruptedException{
        Wrappers flipkart = new Wrappers(driver);
        flipkart.navigation("https://www.flipkart.com/");
        System.out.println("Close popup manually and press ENTER...");
        Thread.sleep(3000);
        System.in.read();
        flipkart.searchProduct("Washing Machine", By.xpath("(//input[@name='q' and @type='text'])[1]"));
        flipkart.sortbyPopularity(By.xpath("//div[contains(text(),'Popularity')]"));
        Thread.sleep(3000);
      List <WebElement> ratings =  flipkart.getratings(By.xpath("//div[contains(@class,'MKiFS6')]"));

        int count =0;
        for (WebElement rating : ratings){
            String text = rating.getText();
            double value = Double.parseDouble(text);

            if (value<=4.0){
                count++;
            }

        }
         System.out.println("the count is " +count);
        
    }

    @Test (description = "TC02 - iPhone")
     public void testCase02() throws InterruptedException, IOException{
        Wrappers fliptwo = new Wrappers(driver);
        fliptwo.navigation("https://www.flipkart.com/");
       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        
        fliptwo.searchProduct("iPhone", By.xpath("(//input[@name='q' and @type='text'])[1]"));
         List <WebElement> results =  driver.findElements(By.xpath("//div[contains(@class,'RG5Slk')]"));
         List <WebElement> discount = driver.findElements(By.xpath("//span[contains(text(),'% off')]"));
           
         wait.until(ExpectedConditions.visibilityOfAllElements(results));
         wait.until(ExpectedConditions.visibilityOfAllElements(discount));

         for (int i=0; i <results.size(); i++){
            String title = results.get(i).getText();
            String discounttext = discount.get(i).getText();
            System.out.println(title + "-->" + discounttext );
        }
    }
    @Test (description = "TC03 - Coffee mug")
     public void testCase03(){
          Wrappers flipthree = new Wrappers(driver);
        flipthree.navigation("https://www.flipkart.com/");
       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        
        flipthree.searchProduct("Coffee Mug", By.xpath("(//input[@name='q' and @type='text'])[1]"));
        flipthree.customerRatings(By.xpath("(//input[@type='checkbox']//following::div[@class='ybaCDx'])[1]"));

    By forcoffee =  By.xpath("//div[@data-id]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(forcoffee));

List<WebElement> resultsforcoffee =  driver.findElements(forcoffee);

    int sizehere = driver.findElements(forcoffee).size();
TreeMap <Integer, String > sorted = new TreeMap <> (Collections.reverseOrder());

for(int i = 1; i <= sizehere; i++) {

      String base = "(//div[@data-id])[" + i + "]";

    String title = driver.findElement(
            By.xpath(base + "//a[@title]"))
            .getAttribute("title");

    String imageUrl = driver.findElement(
            By.xpath(base + "//img"))
            .getAttribute("src");

    String reviewtext = driver.findElement(
            By.xpath(base + "//span"))
            .getText();

    reviewtext = reviewtext.replaceAll("[^0-9]", "");

    if(reviewtext.isEmpty()) continue;

    int reviews = Integer.parseInt(reviewtext);

    sorted.put(reviews + i,
            "Title: " + title +
            "\nImage: " + imageUrl +
            "\nReviews: " + reviews +
            "\n-------------------");
}

    //used to display only 5 counts
    int count = 0;
    for (Map.Entry <Integer, String> entry : sorted.entrySet()){
        System.out.println(entry.getValue());
        count++;
         if(count == 5) {
            break;
        }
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
