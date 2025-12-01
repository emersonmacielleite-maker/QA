package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import org.openqa.selenium.WebDriver;
import pages.formularioPage;
import support.Web;

public class primeiroCasoDeTeste {

    private WebDriver navegador;

    @Before
    public void cenarioUm(){
        navegador = Web.createChrome();
    }

    @Dado("que possuo usuario e senha")
    public void quePossuoUsuarioESenha() {
        new formularioPage(navegador).preencherNome("Emerson");
    }
    @Quando("clico")
    public void clico() {
        new formularioPage(navegador).preencherEmail("emerson@teste");
    }
    @Então("resultado apresenta OK")
    public void resultadoApresentaOK() {
        new formularioPage(navegador).preencherPhone("+5511970440355");
    }

    @Dado("que tenho usuario e senha")
    public void queTenhoUsuarioESenha() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Dado("preencho errado")
    public void preenchoErrado() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Quando("clico em salva")
    public void clicoEmSalva() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Então("aparece a mensagem de erro")
    public void apareceAMensagemDeErro() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @After
    public void tearDown(){
        navegador.quit();
    }

}
