package ex_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        FirefoxDriver firefox1 = new FirefoxDriver();
        firefox1.manage().window().fullscreen();

        String web = "http://217.74.37.176/?route=account/register&language=ru-ru";

        firefox1.get(web);

        WebElement firstname = firefox1.findElement(By.id("input-firstname"));
        firstname.sendKeys("Иван");

        WebElement lastname = firefox1.findElement(By.id("input-lastname"));
        lastname.sendKeys("Иванов");

        WebElement email = firefox1.findElement(By.id("input-email"));
        email.sendKeys("IvanIvanov@");

        
        Thread.sleep(5000);
        firefox1.close();
    }
}