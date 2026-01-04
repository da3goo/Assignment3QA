import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.function.Function;

public class Main extends Controller {

    @Test// //
    public void testAdvancedWaits() {
        test.info("Starting Waits Test");

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.cssSelector("#start button")).click();

        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("loading")));
        test.pass("Explicit Wait successful: Loading bar disappeared");

        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);

        WebElement finishText = fluentWait.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.cssSelector("#finish h4"));
            }
        });

        Assert.assertEquals(finishText.getText(), "Hello World!");
        test.pass("Fluent Wait successful: Text found");
    }

    @Test
    public void testActionsClass() throws InterruptedException {
        test.info("Starting Actions Test");

        driver.get("https://the-internet.herokuapp.com/hovers");
        WebElement img1 = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
        Thread.sleep(3000);

        Actions actions = new Actions(driver);
        actions.moveToElement(img1).perform();

        WebElement caption = driver.findElement(By.xpath("(//div[@class='figcaption'])[1]/h5"));
        Assert.assertTrue(caption.isDisplayed());
        Thread.sleep(3000);
        test.pass("Action: Hover works");

        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        WebElement rightClickBtn = driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));
        WebElement doubleClickBtn = driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me To See Alert')]"));

        actions.contextClick(rightClickBtn).perform();
        Thread.sleep(3000);

        test.pass("Action: Right Click works");

        driver.findElement(By.tagName("body")).click();

        actions.doubleClick(doubleClickBtn).perform();

        Alert alert = driver.switchTo().alert();
        Thread.sleep(3000);
        Assert.assertEquals(alert.getText(), "You double clicked me.. Thank You..");
        Thread.sleep(3000);
        alert.accept();
        Thread.sleep(3000);
        test.pass("Action: Double Click works");
        Thread.sleep(3000);

    }

    @Test
    public void testSelectDropdown() throws InterruptedException {
        test.info("Starting Select Test");

        driver.get("https://the-internet.herokuapp.com/dropdown");
        Thread.sleep(3000);

        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select select = new Select(dropdownElement);

        select.selectByIndex(1);
        Thread.sleep(3000);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 1");
        Thread.sleep(3000);
        test.pass("Select: Selected by Index");

        select.selectByVisibleText("Option 2");
        Thread.sleep(3000);
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Option 2");
        Thread.sleep(3000);
        test.pass("Select: Selected by Text");

        select.selectByValue("1");
        Thread.sleep(3000);
        test.pass("Select: Selected by Value");
    }
}