package support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Web {
    public static WebDriver createChrome(){

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\emers\\driver\\chromedriver.exe");
        WebDriver navegador = new ChromeDriver();

        navegador.manage().window().maximize();
        navegador.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        navegador.get("https://testautomationpractice.blogspot.com/");

        return navegador;
    }
}
