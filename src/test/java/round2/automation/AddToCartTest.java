package round2.automation;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

public class AddToCartTest {

    WebDriver driver;

    @BeforeClass
    public void init() {
        // Access driver created in SearchProductTest
        driver = SearchProductTest.driver;
    }

    @Test(dependsOnGroups = "search")
    public void addToCartAndVerify() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click the "Add to Cart" button of the first product
        WebElement addToCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//a[contains(text(),'Add to cart')])[1]")
                )
        );
        addToCartButton.click();

        // Wait for popup modal & click "View Cart"
        WebElement viewCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//u[contains(text(),'View Cart')]")
                )
        );
        viewCartBtn.click();
        
        // Now we are on Cart Page

        
        // ASSERT PRODUCT NAME
       
        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[@href='/product_details/1']")
                )
        );

        String actualName = productName.getText();
        String expectedName = "Blue Top";  // Product used on this site

        Assert.assertEquals(actualName, expectedName, "Product name in cart is incorrect!");
        System.out.println("✔ Product name is correct: " + actualName);

       
        // ASSERT PRODUCT PRICE
       
        WebElement productPrice = driver.findElement(
                By.xpath("//td[@class='cart_price']/p")
        );

        String actualPrice = productPrice.getText();  
        String expectedPrice = "Rs. 400";

        Assert.assertEquals(actualPrice, expectedPrice, "Product price in cart is incorrect!");
        System.out.println(" Product price is correct: " + actualPrice);
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
