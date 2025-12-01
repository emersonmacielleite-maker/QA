package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class formularioPage extends basePage{
    public formularioPage(WebDriver navegador) {
        super(navegador);
    }

    public formularioPage preencherNome(String nome){
        navegador.findElement(By.id("name")).sendKeys(nome);

        return this;
    }

    public formularioPage preencherEmail(String email){
        navegador.findElement(By.id("email")).sendKeys(email);

        return this;
    }

    public formularioPage preencherPhone(String phone){
        navegador.findElement(By.id("phone")).sendKeys(phone);

        return this;
    }

    public formularioPage preencherFormulario(String nome, String email, String phone){
        preencherNome(nome);
        preencherEmail(email);
        preencherPhone(phone);

        return this;
    }
}
