package com.example.uitesting;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Базовый класс, который настраивает и закрывает WebDriver для каждого теста.
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected final String BASE_URL = "http://uitestingplayground.com";

    @BeforeEach
    public void setUp() {
        // Автоматически настраивает ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Инициализирует драйвер
        driver = new ChromeDriver();

        // Устанавливает явное ожидание (5-10 секунд, как в задании)
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Разворачивает окно на весь экран для консистентности
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        // Закрывает браузер и завершает сессию после каждого теста
        if (driver != null) {
            driver.quit();
        }
    }
}
