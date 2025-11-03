import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement toggleButton = driver.findElement(By.xpath("//*[@id='input-example']/button"));
        String initialButtonText = toggleButton.getText();

        toggleButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

        if (message.getText().equals("It's enabled!")) {
            System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");
        } else {
            System.out.println("შეყვანის ველი არ გააქტიურდა და ტექსტი არ ჩანს");
        }

        String updatedButtonText = toggleButton.getText();
        if (!initialButtonText.equals(updatedButtonText) && updatedButtonText.equals("Disable")) {
            System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");
        } else {
            System.out.println("ღილაკის ტექსტი არ შეცვლილა");
        }

        WebElement inputField = driver.findElement(By.xpath("//*[@id='input-example']/input"));
        inputField.sendKeys("Bootcamp");
        inputField.clear();

        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        WebElement colA = driver.findElement(By.id("column-a"));
        WebElement colB = driver.findElement(By.id("column-b"));

        Point colAPosition = colA.getLocation();
        Point colBPosition = colB.getLocation();

        if (colAPosition.getY() == colBPosition.getY()) {
            System.out.println("სვეტები A და B წარმატებით არიან გასწორებული");
        } else {
            System.out.println("სვეტები A და B არ არიან გასწორებული");
        }

        driver.quit();
    }
}
