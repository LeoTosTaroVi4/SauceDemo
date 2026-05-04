import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.HashMap;

public class LocatorTest {

    /*
    3. Создать новый Java-класс, в нем для ресурса
https://www.saucedemo.com/ составить список локаторов, можно искать на
ВСЕХ страницах приложения (driver.findElement(<локатор>)) для КАЖДОГО из
примеров локаторов ниже:
     */


    @Test
    public void checkLocator() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        WebDriver driver = new ChromeDriver(options);

        // открываем страницу с указаным url
        driver.get("https://www.saucedemo.com/");
        //Поиск логина • id
        WebElement username = driver.findElement(By.id("user-name"));
        //Ввод логина
        username.sendKeys("standard_user");

        //Поиск пароля • name
        WebElement password = driver.findElement(By.name("password"));
        //Ввод пароля
        password.sendKeys("secret_sauce");
        //Ищем кнопку по имени класса и кликаем
        WebElement login = driver.findElement(By.className("submit-button"));
        login.click();

        //• tagname
        driver.findElement(By.tagName("button"));

        //• linktext
        driver.findElement(By.linkText("Sauce Labs Onesie"));

        //• linktext
        driver.findElement(By.partialLinkText("Onesie"));

        // • xpath:  - поиск по атрибуту, например By.xpath("//tag[@attribute='value']");
        driver.findElement(By.xpath("//a[@data-test='item-0-title-link']"));
        // • xpath:  - поиск по тексту, например By.xpath("//tag[text()='text']");
        driver.findElement(By.xpath("//div[text()='7.99']"));
        //  • xpath: - поиск по частичному совпадению атрибута, например By.xpath("//tag[contains(@attribute,'text')]");
        driver.findElement(By.xpath("//a[contains(@data-test,'1-title')]"));
        //  • xpath: - поиск по частичному совпадению текста, например By.xpath("//tag[contains(text(),'text')]");
        driver.findElement(By.xpath("//div[contains(text(), 'Onesie')]"));
        //  • xpath: - ancestor, например //*[text()='Enterprise Testing']//ancestor::div
        driver.findElement(By.xpath("//*[text()='Add to cart']//ancestor::div"));
        //  • xpath: - descendant
        driver.findElement(By.xpath("//div[@class='primary_header']//descendant::div"));
        //  • xpath: - following
        driver.findElement(By.xpath("//*[@data-test='inventory-container']//*/following::div[@class='pricebar']"));
        //  • xpath: - parent
        driver.findElement(By.xpath("//*[@data-test='inventory-container']/parent::*"));
        //  • xpath: - preceding
        driver.findElement(By.xpath("//*[@data-test='inventory-container']/preceding::*"));

        // css: - .class
        driver.findElement(By.cssSelector(".inventory_container"));
        // css: - .class1.class2
        driver.findElement(By.cssSelector(".btn.btn_primary.btn_small.btn_inventory"));
        // css: - .class1 .class2 (c пробелом)
        driver.findElement(By.cssSelector(".header_container .primary_header"));
        // css: - id
        driver.findElement(By.cssSelector("#item_0_title_link"));
        // css: - tagname
        driver.findElement(By.cssSelector("footer"));
        // css: - tagname.class
        driver.findElement(By.cssSelector("div.page_wrapper"));
        // css: - [attribute=value]
        driver.findElement(By.cssSelector("[lang=en]"));
        // css: - [attribute~=value]
        driver.findElement(By.cssSelector("[alt~=Labs]"));
        // css: - [attribute|=value]
        driver.findElement(By.cssSelector("[data-test|=active]"));
        // css: - [attribute^=value]
        driver.findElement(By.cssSelector("[data-test^=active]"));
        // css: - [attribute$=value]
        driver.findElement(By.cssSelector("[data-test$=option]"));
        // css: - [attribute*=value]
        driver.findElement(By.cssSelector("[data-test*=opt]"));

        //Закрываем браузер
        driver.quit();
    }
}