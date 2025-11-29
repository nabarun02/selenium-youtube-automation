package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    ChromeDriver driver;

    public Wrappers(ChromeDriver driver){
        this.driver = driver;
    }

    public void scrollDownInSectionToElement(String sectionPath, String elementPath){

        try{

            int i = 0;

            WebElement section = driver.findElement(By.xpath(sectionPath));

            WebElement element = driver.findElement(By.xpath(elementPath));

            JavascriptExecutor js = (JavascriptExecutor) driver;

            while(i < 5){
                
                if(element.isDisplayed()){
                 
                    element.click();
                    break;
                
                }

                else{

                    js.executeScript("arguments[0].scrollBy(0, 300);", section);
                    
                    Thread.sleep(500);
                
                }
            }

        }

        catch(Exception e){

            System.out.println("Failed to scroll/click on the element : " + e.getMessage());

        }

    }

    //section[contains(@class, 'ytabout__content')]
    public String getElementMessage(String xPath){

        try{

            WebElement element = driver.findElement(By.xpath(xPath));

            String text = element.getText();

            return text;

        }

        catch(Exception e){
            
            System.out.println("Failed to fetch the element text : " + e.getMessage());

            return "";

        }
    }

}
