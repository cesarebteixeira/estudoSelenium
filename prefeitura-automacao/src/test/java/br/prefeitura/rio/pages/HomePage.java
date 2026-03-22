package br.prefeitura.rio.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import br.prefeitura.rio.base.BasePage;

public class HomePage extends BasePage {



    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void acessarHome() {
        driver.get("https://pref.rio");
    }
    
    // locators
//  private By campoBusca = By.xpath("//a[@href='/busca']");
  private By botaoCursos = By.xpath("//span[contains(text() ,'Ver cursos')]");
// private By categoriaTransporte = By.xpath("//span[text()='Transporte']");
  private By categoriaTransporte = By.xpath("(//a[@href='/servicos/categoria/transporte'])[2]");
  private By tituloSecaoServicos = By.xpath("//h3[contains(text(),'Serviços')]");
  private By areaBuscaVisivel = By.xpath("//*[contains(normalize-space(.),'Do que você precisa')]");
  private By inputBusca = By.xpath("//input[contains(@placeholder,'Do que você precisa') or contains(@aria-label,'Do que você precisa')]");
  private By cardVerCursos = By.xpath("//span[normalize-space()='Ver cursos']/ancestor::div[@role='button'][1]");
  private By campoBusca = By.xpath("//span[text()='Do que você precisa?']");
  private By campoBusca2 = By.xpath("//input[@placeholder='Do que você precisa?']");
//🔹 Categorias de cursos
  private By listaCategorias = By.xpath("//div[contains(@class,'categoria')]");

//🔹 Cards de cursos
  private By cardsCursos = By.xpath("//div[contains(@class,'card')]");
/*
    public void esperarPaginaCarregar() {
   //     esperarVisibilidade(campoBusca);
    	
     //aqui são comandos para validar se o elemnto está visivel ou não
    	List<WebElement> elementos = driver.findElements(By.xpath("(//a[@href='/servicos/categoria/transporte'])[2]"));
        System.out.println("Quantidade: " + elementos.size());
        
        for (WebElement el : elementos) {
            System.out.println("Texto: " + el.getText());
            System.out.println("Visível: " + el.isDisplayed());
            System.out.println("Habilitado: " + el.isEnabled());
        }
    	 esperarVisibilidade(areaDeBusca);
    }
  */
//    public void esperarPaginaCarregar(By elemento, int timeoutSegundos, int pollingMillis) {

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSegundos));
//
//       wait.pollingEvery(Duration.ofMillis(pollingMillis));
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(elemento));
 //   }
    
 
  // fluxos
    public void esperaPaginaHomeCarregar() {
    	esperarPaginaCarregar(campoBusca, 10, 100);
    	
    }

    public void esperarPaginaBuscaCarregar() {
    	esperarPaginaCarregar(campoBusca2, 10, 100);
    	
    }
    
    
    public void clicarCampoDeBusca() {
    	
    	clicar(campoBusca);
    }
    public boolean campoBuscaEstaVisivel() {
        return elementoEstaVisivel(campoBusca2);
    }

    public void buscarServico(String texto) {
        digitar(campoBusca2, texto);
    }

    public void clicarEmCursos() {
        clicar(botaoCursos);
    }

    public void clicarCategoriaTransporte() {
        clicar(categoriaTransporte);
    }

    public boolean secaoServicosVisivel() {
        return elementoEstaVisivel(tituloSecaoServicos);
    }
    
    public void abrirCursos() {
        clicar(botaoCursos);
    }

    public void aguardarPaginaCursos() {
        // espera estrutura da página
        esperarVisibilidade(listaCategorias, 20, 100);

        // espera lista de cursos carregar
        esperarListaCarregar(cardsCursos, 0, 20, 100);
    }
    
    
}