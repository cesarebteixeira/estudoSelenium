package br.prefeitura.rio.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait.pollingEvery(Duration.ofMillis(100));
    }
    
    public void esperarPaginaCarregar(By elemento, int timeoutSegundos, int pollingMillis) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSegundos));

        wait.pollingEvery(Duration.ofMillis(pollingMillis));

        wait.until(ExpectedConditions.visibilityOfElementLocated(elemento));
    }

    //espera padrão
    protected WebElement esperarVisibilidade(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected WebElement esperarClicavel(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }
    
    // 🔹 Espera customizada
    protected void esperarVisibilidade(By by, int timeoutSegundos, int pollingMillis) {
        WebDriverWait waitCustom = new WebDriverWait(driver, Duration.ofSeconds(timeoutSegundos));
        waitCustom.pollingEvery(Duration.ofMillis(pollingMillis));
        waitCustom.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    // 🔹 Espera lista carregar (muito útil!)
    protected void esperarListaCarregar(By by, int quantidadeMinima, int timeoutSegundos, int pollingMillis) {
        WebDriverWait waitCustom = new WebDriverWait(driver, Duration.ofSeconds(timeoutSegundos));
        waitCustom.pollingEvery(Duration.ofMillis(pollingMillis));
        waitCustom.until(ExpectedConditions.numberOfElementsToBeMoreThan(by, quantidadeMinima));
    }

    // 🔹 Ações
    protected void clicar(By by) {
        esperarClicavel(by).click();
    }

    protected void digitar(By by, String texto) {
        WebElement elemento = esperarVisibilidade(by);
        if (!elemento.isEnabled()) {
            throw new IllegalStateException("Elemento encontrado, mas não está habilitado para digitação: " + by);
        }
        elemento.click();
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
    public void esperarPaginaCarregar(By elementoEsperado) {
        esperarVisibilidade(elementoEsperado);
    }
}