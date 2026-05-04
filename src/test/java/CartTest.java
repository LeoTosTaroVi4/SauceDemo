import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;

public class CartTest {
    //        1. Продолжаем в проекте SauceDemo
    //        2. Закончить поиск локаторов после практики
    //        3. Создать отдельный Java-класс с тестом, сценарий:
    //        a. Залогиниться
    //        b. Добавить товар в корзину
    //        c. Перейти в корзину
    //        d. Проверить (assertEquals) стоимость товара и его имя в корзине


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
        SoftAssert softAssert = new SoftAssert();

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

        //записываем продукт и цену
        WebElement name = driver.findElement(By.linkText("Sauce Labs Onesie"));
        WebElement price = driver.findElement(By.xpath("//div[text()='7.99']"));
        //Клик на продукт
        driver.findElement(By.xpath("//*[@id=\"item_2_title_link\"]")).click();
        //ДОБАВЛЕНИЕ В КОЗИНУ
        driver.findElement(By.xpath("//*[@id=\"add-to-cart\"]")).click();
        //Переход в корзину
        driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
        //Проверяем соответствие названия
        WebElement name2 = driver.findElement(By.cssSelector("div.inventory_item_name"));
        WebElement price2 = driver.findElement(By.xpath("//div[@class='inventory_item_price']"));
        softAssert.assertEquals(name2, "Sauce Labs Onesie");
        softAssert.assertEquals(price2, "$7.99");
        //Закрываем браузер
        driver.quit();
    }
}