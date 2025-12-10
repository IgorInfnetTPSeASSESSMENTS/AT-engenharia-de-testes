package exercicio04;

import exercicio04.pages.AccountPage;
import exercicio04.pages.HomePage;
import exercicio04.pages.SignupLoginPage;
import exercicio04.utils.DriverFactory;
import exercicio04.utils.ScreenshotUtil;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest {
    private WebDriver driver;
    private HomePage homePage;
    private SignupLoginPage signupLoginPage;
    private AccountPage accountPage;

    // Credenciais dinâmicas
    private static String emailDinamico;
    private static final String senha = "123456";

    @BeforeEach
    void setup() {
        driver = DriverFactory.getDriver();
        driver.get("https://automationexercise.com");
        homePage = new HomePage(driver);
        signupLoginPage = new SignupLoginPage(driver);
        accountPage = new AccountPage(driver);
    }

    @Test
    @Order(1)
    void testCadastroDinamico() {
        try {
            // Gerar e-mail dinâmico
            emailDinamico = "testeqa" + System.currentTimeMillis() + "@example.com";

            // Cadastro inicial
            homePage.goToSignupLogin();
            signupLoginPage.enterSignupDetails("Teste QA", emailDinamico);
            signupLoginPage.clickSignup();

            // Preencher formulário completo de cadastro
            signupLoginPage.fillAccountInformation(
                    "Mr", senha, "1", "1", "1990",
                    true, true,
                    "Igor", "Silva",
                    "Rua Teste 123", "Apto 1",
                    "United States", "California", "Los Angeles",
                    "90001", "1234567890"
            );

            // Clicar em Continue para voltar à home
            signupLoginPage.clickContinueAfterSignup();

            // Logout após cadastro
            accountPage.logout();

        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "cadastro_failure");
            Assertions.fail("Falha no cadastro dinâmico: " + e.getMessage());
        }
    }

    @Test
    @Order(2)
    void testLoginValido() {
        try {
            homePage.goToSignupLogin();
            signupLoginPage.login(emailDinamico, senha);
            Assertions.assertTrue(accountPage.isLogoutVisible(), "Login falhou: Logout não encontrado");
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "login_valido_failure");
            Assertions.fail("Falha no login válido: " + e.getMessage());
        }
    }

    @Test
    @Order(3)
    void testLoginInvalido() {
        try {
            homePage.goToSignupLogin();
            signupLoginPage.login(emailDinamico, "senhaerrada");
            Assertions.assertTrue(signupLoginPage.isLoginErrorDisplayed(), "Mensagem de erro não exibida para login inválido");
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "login_invalido_failure");
            Assertions.fail("Falha no login inválido: " + e.getMessage());
        }
    }

    @Test
    @Order(4)
    void testLoginFalhaParaScreenshot() {
        try {
            homePage.goToSignupLogin();

            // Dados inválidos
            String emailInvalido = "naoexiste@example.com";
            String senhaInvalida = "senhaErrada123";

            signupLoginPage.login(emailInvalido, senhaInvalida);

            // Forçar falha proposital para demonstrar screenshot
            throw new RuntimeException("Teste proposital de falha para capturar screenshot");

        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, "login_falha_demo");
            Assertions.fail("Falha proposital capturada: " + e.getMessage());
        }
    }

    @AfterEach
    void tearDown() {
        DriverFactory.quitDriver();
    }
}
