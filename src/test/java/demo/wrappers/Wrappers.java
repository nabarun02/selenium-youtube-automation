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
import java.util.List;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    ChromeDriver driver;

    JavascriptExecutor js = (JavascriptExecutor) driver;

    String siteUrl = "https://www.youtube.com/";

    public Wrappers(ChromeDriver driver){
        this.driver = driver;
    }

    public void navigateToSite(){

        if(!driver.getCurrentUrl().equals(siteUrl)){

            driver.get(siteUrl);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));

        }
    }

    public boolean clickByXpath(String xPath){

        try{

            WebElement element = driver.findElement(By.xpath(xPath));
            element.click();

            return true;

        }

        catch(Exception e){

            System.out.println("Failed to click on the element : " + e.getMessage());

            return false;

        }
    }

    //method for scrolling down into a section to reach a particular element
    public boolean scrollDownInSectionToElement(String sectionPath, String elementPath){

        try{

            int i = 0;

            WebElement section = driver.findElement(By.xpath(sectionPath));

            WebElement element = driver.findElement(By.xpath(elementPath));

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

            return true;

        }

        catch(Exception e){

            System.out.println("Failed to scroll/click on the element : " + e.getMessage());

            return false;

        }

    }

    //section[contains(@class, 'ytabout__content')]
    //fetch the element text
    public String getElementMessage(String xPath){

        try{
            
            WebElement element = driver.findElement(By.xpath(xPath));

            js.executeScript("arguments[0].scrollIntoView(true)", element);

            String text = element.getText().trim();

            return text;

        }

        catch(Exception e){
            
            System.out.println("Failed to fetch the element text : " + e.getMessage());

            return "";

        }
    }

    public String getElementText(String xPath){

        try{

            WebElement element = driver.findElement(By.xpath(xPath));

            return element.getText().trim();
            
        }
        
        catch(Exception e){

            System.out.println("Failed to fetch the element text : " + e.getMessage());

            return "";
        }
    }

    //method to click right arrow until it reaches the end of content
    public boolean clickUntilEnd(String xPath){

        try{

            WebElement sideArrow = driver.findElement(By.xpath(xPath));

            while(sideArrow.isDisplayed()){
                sideArrow.click();
            }

            return true;

        }

        catch(Exception e){

            System.out.println("Failed to reach the end of content : " + e.getMessage());

            return false;

        }

    }

    //method to print news body, title and likes sum
    public void printNewsBodyTitle(String xPath){

        try{

            long likes = 0;

            List<WebElement> elements = driver.findElements(By.xpath(xPath));

            for(WebElement element : elements){

                String title = element.findElement(By.xpath("xPath")).getText().trim();
                String body = element.findElement(By.xpath("xPath")).getText().trim();

                likes = likes + Integer.parseInt(driver.findElement(By.xpath("xPath")).getText().trim());

                System.out.println(title + " " + body);

            }

            System.out.println(likes);

        }

        catch(Exception e){

            System.out.println("Failed to fetch details : " + e.getMessage());

        }

    }

    

}
