package com.sddevops.selenium_maven_eclipse;
import org.openqa.selenium.By;
//import necessary Selenium WebDriver classes
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import java.util.List;
 
public class NewTest {
  //declare Selenium WebDriver
  private WebDriver webDriver;		
  
  @Test
  public void checkWebpageTitle() {
      // Task1
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/");
      Assert.assertEquals(webDriver.getTitle(), "Selenium");
  }

  @Test
  public void checkButtonText() {
      // Task2
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/");
      WebElement button = webDriver.findElement(By.id("intro-button"));
      Assert.assertEquals(button.getText(), "Click to go to new page with timer");
  }

  @Test
  public void checkLoginContainerClassExist() {
      // Task3
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/");
      WebElement loginContainer = webDriver.findElement(By.className("login-container"));
      Assert.assertTrue(loginContainer.isDisplayed());
  }
  
  @Test
  public void checkButtonNavigate() {
      // Task4

	  
	  
	  webDriver.navigate().to("https://selenium-testing-nu.vercel.app/");

      // Click the top-left button
      WebElement button = webDriver.findElement(By.id("intro-button"));
      button.click();

      // Check that we navigated to the correct new page
      Assert.assertEquals(webDriver.getCurrentUrl(),
              "https://selenium-testing-nu.vercel.app/new-page.html");
  }
  
  @Test
  public void checkTwoFormFieldsExist() {
	  //Task5
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/");
      List<WebElement> formFields = webDriver.findElements(By.className("form-group"));
      Assert.assertEquals(formFields.size(), 2);
  }

  @Test
  public void checkProgressBarByIdExist() {
      // Task8
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/new-page.html");

      // Locate the progress bar using its id: progress-bar
      WebElement progressBar = webDriver.findElement(By.id("progress-bar"));

      // Assert that the progress bar exists
      Assert.assertNotNull(progressBar);
  }
  
  @Test
  public void checkProgressBarByClassExist() {
      // Task9
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/new-page.html");

      // Locate the progress bar using its class via CSS selector
      WebElement progressBar = webDriver.findElement(By.cssSelector(".progress-bar.bg-info"));

      // Assert that the progress bar exists
      Assert.assertNotNull(progressBar);
  }

  @Test
  public void checkInitialProgressBar() {
      // Task10
      webDriver.navigate().to("https://selenium-testing-nu.vercel.app/new-page.html");

      // Locate the progress bar (using CSS selector from Task 9)
      WebElement progressBar = webDriver.findElement(By.cssSelector(".progress-bar.bg-info"));

      // Check that the progress bar text is empty at 0%
      Assert.assertTrue(progressBar.getText().isEmpty());
  }
  
  @BeforeTest
  public void beforeTest() {
	  //Setting system properties of ChromeDriver
	  //to amend directory path base on your local file path
	  String chromeDriverDir = "C:\\Users\\a_azm\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";
 
	  System.setProperty("webdriver.chrome.driver", chromeDriverDir);
 
	  //initialize FirefoxDriver at the start of test
	  webDriver = new ChromeDriver();  
  }
   
  @AfterTest
  public void afterTest() {
	  //Quit the ChromeDriver and close all associated window at the end of test
	  //webDriver.close();			
  }
 
}