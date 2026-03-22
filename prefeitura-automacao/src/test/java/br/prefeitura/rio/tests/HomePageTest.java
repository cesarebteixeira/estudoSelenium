package br.prefeitura.rio.tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import br.prefeitura.rio.base.BaseTest;
import br.prefeitura.rio.pages.HomePage;

public class HomePageTest extends BaseTest {

    

	@Test(enabled = false)
    public void deveCarregarPaginaInicialComSucesso() {

        HomePage home = new HomePage(driver);

        home.acessarHome();
        home.esperaPaginaHomeCarregar();

        Assert.assertTrue(home.campoBuscaEstaVisivel(), "Campo de busca não está visível");
        Assert.assertTrue(home.secaoServicosVisivel(), "Seção de serviços não está visível");
    }

	@Test(enabled = false)
    public void deveBuscarServico() {

        HomePage home = new HomePage(driver);

        home.acessarHome();
        home.esperaPaginaHomeCarregar();
        home.clicarCampoDeBusca();
        home.esperarPaginaBuscaCarregar();

        home.buscarServico("IPTU");
        

        // Aqui futuramente podemos validar sugestão/autocomplete
    }

    @Test(enabled = false)
    public void deveAcessarCategoriaTransporte() {

        HomePage home = new HomePage(driver);

        home.acessarHome();
        home.esperaPaginaHomeCarregar();

        home.clicarCategoriaTransporte();

        // depois podemos validar navegação
    }
    
    @Test
    public void deveListarCursos() {
    	HomePage home = new HomePage(driver);

        home.esperaPaginaHomeCarregar();

        home.abrirCursos();

        home.aguardarPaginaCursos();
    }
    
}