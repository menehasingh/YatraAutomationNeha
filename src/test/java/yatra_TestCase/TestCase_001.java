package yatra_TestCase;

import io.qameta.allure.Attachment;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import utils.ScreenshotUtil;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.*;
import java.nio.file.*;
import java.time.Duration;
import java.time.YearMonth;
import java.time.LocalDate;
import java.util.List;



public class TestCase_001 {
	WebDriver driver;
	WebDriverWait wait;

    @BeforeClass
    public void setup() {
       ChromeOptions options = new ChromeOptions();
       options.addArguments("--start-maximized");
       options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    @Test(priority = 1)
    @Description("Open Yatra and close login popup")
    public void openYatra() {
        driver.get("https://www.yatra.com/");
//      By loginPopupLocator=By.xpath("//div[contains(@class,"style_popup")][1]");
//		try {
//		WebElement popUpElement=wait.until(ExpectedConditions.visibilityOfElementLocated(loginPopupLocator));
//		WebElement crossWebElement=popUpElement.findElement(By.xpath(".//img[@alt="cross"]"));
//		crossWebElement.click();
//		}
//		catch(Exception e)
//		{
//			System.out.println("Popup not shown in screen!!");
//		}
        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Login / Signup']")));
        
        Actions actions = new Actions(driver);
        actions.moveToElement(loginBtn).click().perform(); 

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mobile-number")));
        emailField.sendKeys("menehasingh38@gmail.com");
        
        WebElement loginButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@class='style_btnRed__wlTvW']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);

        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']")));
        passwordField.sendKeys("Shiksha@123");

        WebElement loginButtonPasswordPage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='style_btnRed__wlTvW']")));
        actions.moveToElement(loginButtonPasswordPage).click().perform();
		}
    @Test(priority = 2)
    @Description("Verify that One Way is selected")
    public void verifyOneWayTripIsSelected() {
        driver.findElement(By.xpath("//span[text()='Flights']")).click();
        WebElement oneWay = driver.findElement(By.xpath("//h4[text()='One Way']"));
        Assert.assertTrue(oneWay.isSelected(), "One Way should be selected by default");
    }
    @Test(priority = 3)
    @Description("Enter flight Departure From amd going From")
    public void enterSourceAndDestination() {
        WebElement departureValue=driver.findElement(By.xpath("//p[text()='Departure From']"));
        departureValue.click();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("CCU");
        driver.findElement(By.xpath("//div[text()='Kolkata, (CCU)']")).click();
        WebElement GoingTo=driver.findElement(By.xpath("//p[text()='Going To']"));
        GoingTo.click();
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("BOM");
        driver.findElement(By.xpath("//div[text()='Mumbai, (BOM)']")).click();

    }

    @Test(priority = 4)
    @Description("Select lowest fare date in August")
    public void selectCheapestDateInAugust() throws InterruptedException {
      WebElement datelocator= driver.findElement(By.xpath("//div[@aria-label='Departure Date inputbox'  and @role='button']"));
      WebElement DateButton = wait.until(ExpectedConditions.elementToBeClickable(datelocator));
      datelocator.click();
      while (true) {
		    WebElement monthLabel = driver.findElement(By.xpath("//div[@aria-label='month  2025-08']")); 
		    if (monthLabel.getText().contains("August 2025")) {
		        break;
		    }
		    
		}

		List<WebElement> dateElements = driver.findElements(By.xpath("//div[@role='option']"));

		String lowestPriceDate = "";
		int lowestPrice = Integer.MAX_VALUE;

		for (WebElement dateElement : dateElements) {
		    String priceText = dateElement.findElement(By.cssSelector(".price")).getText().replaceAll("[^0-9]", "");
		    int price = Integer.parseInt(priceText);

		    if (price < lowestPrice) {
		        lowestPrice = price;
		        lowestPriceDate = dateElement.getAttribute("data-date"); 
		    }
		}

		for (WebElement dateElement : dateElements) {
		    if (dateElement.getAttribute("data-date").equals(lowestPriceDate)) {
		        dateElement.click();
		        break;
		    }
		}

    }

    @Test(priority = 5)
    @Description("Set traveller details")
    public void setTravellers() {
       WebElement travelbtn= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-labelledby='traveler-label']")));
       Actions actions = new Actions(driver);
       actions.moveToElement(travelbtn).click().perform(); 

        driver.findElement(By.xpath("(//li[contains(@aria-label,'Select age 3')][normalize-space()='3'])[1]")).click();
		driver.findElement(By.xpath("(//li[contains(@aria-label,'Select age 2')][normalize-space()='2'])[2]")).click();
		driver.findElement(By.xpath("(//li[contains(@aria-label,'Select age 3')][normalize-space()='3'])[3]")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Done']")).click();
		
    }

    @Test(priority = 6)
    @Description("Click search and list results")
    public void clickSearchAndDisplayResults() throws IOException {
    	driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='flight-det full-width']"))); 

		List<WebElement> flightCards = driver.findElements(By.xpath("//div[@class='flight-det full-width']")); 

		for (WebElement card : flightCards) {
		    String airline = card.findElement(By.xpath("//div[@class='fs-14 airline-name no-pad col-8']")).getText(); 
		    String departureTime = card.findElement(By.xpath("//div[@class='depart-details']/p[@class='fs-20 bold mob-time']")).getText();
		    String arrivalTime = card.findElement(By.xpath("//div[@class='arrival-details text-right']/p[@class='fs-20 bold mob-time']")).getText(); 
		    String price = card.findElement(By.xpath("//div[@class='br-fare-block selected']/div[@class='fare-block-head']/p[2]")).getText();

		    System.out.println("Airline: " + airline);
		    System.out.println("Departure: " + departureTime);
		    System.out.println("Arrival: " + arrivalTime);
		    System.out.println("Price: " + price);
		    System.out.println("-----------------------------");
		}

		String savePath = System.getProperty("user.dir") + "/screenshots/yatra";
        ScreenshotUtil.capture(driver, "FlightSearchResult", savePath);

        

    }

    @AfterClass
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }

 
    

    

    
        
    



    
    





}
