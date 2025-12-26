package t.august_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {
  public static void main(String[] args) {
    System.out.println("Hello World!");
    ChromeDriver driver=new ChromeDriver();
    driver.get("https://www.facebook.com/login.php");
    //linktext
   // driver.findElement(By.linkText("Forgotten account?")).click();
    
    //partiallinktext
    driver.findElement(By.partialLinkText("Forgotten")).click();
  }
}
