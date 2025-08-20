import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.time.Instant;
import org.openqa.selenium.NoSuchElementException;
import java.util.concurrent.TimeUnit;


public class navigationTest {
    private WebDriver driver;

    @BeforeEach
    public void setup(){
        // agragando chromeDriver Manual
        //System.setProperty("webdriver.chrome.driver", "C:\\Users\\psanmartin\\IdeaProjects\\seleniumBasic\\src\\test\\resources\\chromedriver.exe");
        // agregando ChromeDriver desde internet
        WebDriverManager.chromedriver().setup(); // Descarga y configura automáticamente el driver

        driver= new ChromeDriver();
    }
    @AfterEach
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void navigateToGoogle() throws InterruptedException {

        driver.get("https://emx-mo-websites-a-01.azurewebsites.net/EdenredSSO/Account/LogOn");


        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#onetrust-accept-btn-handler")).click();
        driver.findElement(By.cssSelector("#UserName")).click();
        driver.findElement(By.cssSelector("#UserName")).sendKeys("pruebaapipiter140@yopmail.com");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#ButtonLogin")).click();
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("#TallyHawk")).click();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#TallyHawk")).sendKeys("TERregional2025*");
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#ButtonLogin")).click();
        Thread.sleep(3000);
    }
    // Se creo prueba para ver que se integre correctamente webDriverManager online
    @Test
    public void testWebDriver(){
        WebDriverManager.chromedriver().setup(); // Descarga y configura automáticamente el driver
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
    }

    @Test
    public void workWithSelectors() throws InterruptedException {

        driver.get("http://www.automationpractice.pl/index.php?");
        Thread.sleep(1000);
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("a[title='Women']")).click();
        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");

        WebElement select= driver.findElement(By.cssSelector("#selectProductSort"));
        Select selectWeb = new Select(select);

        //Selecciona por valor
        selectWeb.selectByValue("name:desc");
        //Selecciona por texto visible
        /*selectWeb.selectByVisibleText("Price: Highest first");*/
        // Selecciona una opcion
        /*selectWeb.selectByIndex(5);
        Thread.sleep(2000);*/
        /*selectWeb.selectByIndex(1);
        Thread.sleep(2000);
        selectWeb.selectByIndex(2);
        Thread.sleep(2000);*/
    }

    @Test
    public void implicitWaitExample(){
        driver.get("https://www.google.com");
        driver.manage().timeouts().implicitlyWait(10L, TimeUnit.SECONDS);
        Instant start = Instant.now();
        try{
            driver.findElement(By.id("#prueba"));
        }catch (Exception e) {
            Instant end = Instant.now();
            Duration longDuration = Duration.between(start, end);
            System.out.println("*******");
            System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
        }
        start = Instant.now();
        try{
            driver.findElement(By.id("#prueba2"));
        }catch (Exception e) {
            Instant end = Instant.now();
            Duration longDuration = Duration.between(start, end);
            System.out.println("*******");
            System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
        }
    }
    @Test
    public void defaultimplicitWaitExample() {
        driver.get("https://www.google.com");
        Instant start = Instant.now();
        try{
            driver.findElement(By.id("#prueba"));
        }catch (Exception e) {
            Instant end = Instant.now();
            Duration longDuration = Duration.between(start, end);
            System.out.println("*******");
            System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
        }
    }

    @Test
    public void explicitWaitExample() {
        driver.get("https://www.google.com");
        Instant start = Instant.now();
        driver.manage().timeouts().implicitlyWait(10L, TimeUnit.SECONDS); // Desactiva el tiempo de espera implícito

        try {
            driver.findElement(By.id("#prueba"));
        } catch (Exception e) {
            Instant end = Instant.now();
            Duration longDuration = Duration.between(start, end);
            System.out.println("*******");
            System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
        }

        Instant start2 = Instant.now();
        WebDriverWait wait = new WebDriverWait(driver, 5);
        // Espera explícita para un elemento que no existe
        // Esto lanzará una excepción si el elemento no se encuentra en 5 segundos
        // si hay un espera implicita y este es mayor a la Explicita, el tiempo de espera implicita se respeta
        // si no hay espera implicita, se respeta el tiempo de espera explicita
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("#prueba2")));
        } catch (Exception e) {
            Instant end = Instant.now();
            Duration longDuration = Duration.between(start2, end);
            System.out.println("*******");
            System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
        }
    }
    @Test
    public void explicitWaitExample2() {
        driver.get("https://www.google.com");

        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("#prueba2")));

    }

    // Ejemplo de uso de FluentWait
    // FluentWait es una espera más flexible que permite definir el tiempo de espera, el intervalo de sondeo y qué excepciones ignorar.
    // Es útil cuando se necesita esperar por condiciones más complejas o cuando se desea ignorar ciertas excepciones durante la espera.
    // En este ejemplo, se espera hasta que un elemento esté presente en el DOM, ignorando la excepción NoSuchElementException.
    // Si el elemento no se encuentra en el tiempo especificado, se lanzará una excepción.
    // FluentWait es útil para situaciones donde se necesita un control más granular sobre las esperas, como en casos de elementos que pueden aparecer o desaparecer dinámicamente
    // o cuando se requiere un manejo específico de excepciones.
    // En este caso, se espera hasta que un elemento esté presente en el DOM, ignorando la excepción NoSuchElementException.
    // Si el elemento no se encuentra en el tiempo especificado, se lanzará una excepción.
    // ontrol más granular sobre las esperas, como en casos de elementos que pueden aparecer o desaparecer dinámicamente
    @Test
    public void fluentWaitExample() {
        driver.get("https://www.google.com");

        FluentWait fluentWait = new FluentWait(driver);
        fluentWait.withTimeout(Duration.ofSeconds(10L)); // Tiempo máximo de espera
        fluentWait.pollingEvery(Duration.ofSeconds(2L)); // Intervalo de sondeo
        fluentWait.ignoring(NoSuchElementException.class); // Ignora excepciones
        Instant start = Instant.now();
        try {
            fluentWait.until(ExpectedConditions.presenceOfElementLocated(By.id("#prueba")));
        } catch (Exception ex) {
            System.out.println("****Exception:" + ex.getMessage());
        }
        Instant.now();Instant end = Instant.now();
        Duration longDuration = Duration.between(start, end);
        System.out.println("*******");
        System.out.println("Time 1 " + longDuration.getSeconds() + "seconds");
    }
}
