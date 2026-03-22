package br.prefeitura.rio.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

  //  public BaseTest(WebDriver driver) {
  //      this.driver = driver;
  ///      this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
   //     this.wait.pollingEvery(Duration.ofMillis(100));
  //  }

    protected WebElement esperarVisibilidade(By by) {  //By by localizador do eleemnto
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by)); 
        //Espere até que o elemento exista no DOM e esteja visível (displayed = true) ou seja visivel para o usuário
        //Ele encontra o elemento naquele momento e devolve um objeto WebElement pronto para uso
    }

    protected WebElement esperarClicavel(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    protected void clicar(By by) {
        esperarClicavel(by).click();
    }

    protected void digitar(By by, String texto) {
        WebElement elemento = esperarVisibilidade(by);
        elemento.clear();
        elemento.sendKeys(texto);
    }

    protected String obterTexto(By by) {
        return esperarVisibilidade(by).getText();
    }

    protected String obterAtributo(By by, String atributo) {
        return esperarVisibilidade(by).getAttribute(atributo);
    }

    protected boolean elementoEstaVisivel(By by) {
        try {
            return esperarVisibilidade(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.pollingEvery(Duration.ofMillis(100));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
}