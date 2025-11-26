package round2.automation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchProductTest {

    public static WebDriver driver;

    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Dell\\Downloads\\chromedriver-win64\\chromedriver.exe");
        driver=new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test(groups = "search")
    public void openWebsite() {
        driver.get("https://automationexercise.com/");
        System.out.println("Page title is: " + driver.getTitle());
    }

    @Test(dependsOnMethods = {"openWebsite"}, groups = "search")
    public void ClickProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ClickProduct = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//i[contains(@class,'material-icons') and contains(@class,'card_travel')]")
            )
        );
        ClickProduct.click();
    }

   @Test(dependsOnMethods = {"ClickProduct"}, groups = "search")
    public void ClicksearchBox() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Type in search box
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(By.id("search_product")));
        searchBox.sendKeys("shirt");

        // Scroll to make search button visible
        WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("submit_search")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", searchBtn);

        // Click search button
        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();

        // Verify search results
        WebElement verification = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Searched Products')]")
            )
        );
        Assert.assertTrue(verification.isDisplayed(),"Search result not displayed");
        java.util.List<WebElement>products = driver.findElements(By.xpath("//div[@class='productinfo text-center']"));
        Assert.assertTrue(products.size()>0,"No products found");
         System.out.println(" Search results are displayed and products found!");
        
    }

    @AfterClass
    public void teardown() {
        
        }
  }
