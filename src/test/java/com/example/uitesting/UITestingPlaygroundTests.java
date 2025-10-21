package com.example.uitesting;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

public class UITestingPlaygroundTests extends BaseTest {

    // 1. Sample App - Login
    @Test
    void sampleAppLoginTest() {
        driver.get(BASE_URL + "/sampleapp");
        String userName = "TestUser";
        driver.findElement(By.cssSelector("input[name='UserName']")).sendKeys(userName);
        driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("pwd");
        driver.findElement(By.cssSelector("#login")).click();
        WebElement statusLabel = driver.findElement(By.cssSelector("#loginstatus"));
        assertEquals("Welcome, " + userName + "!", statusLabel.getText(), "Сообщение о входе неверное.");
    }

    // 2. Sample App - Logout
    @Test
    void sampleAppLogoutTest() {
        driver.get(BASE_URL + "/sampleapp");
        driver.findElement(By.cssSelector("input[name='UserName']")).sendKeys("TestUser");
        driver.findElement(By.cssSelector("input[name='Password']")).sendKeys("pwd");
        driver.findElement(By.cssSelector("#login")).click();
        driver.findElement(By.cssSelector("#login")).click();
        WebElement statusLabel = driver.findElement(By.cssSelector("#loginstatus"));
        assertEquals("User logged out.", statusLabel.getText(), "Сообщение о выходе неверное.");
    }

    // 3. Dynamic ID
    @Test
    void dynamicIdTest() {
        driver.get(BASE_URL + "/dynamicid");
        WebElement button = driver.findElement(By.cssSelector(".btn-primary"));
        assertDoesNotThrow(button::click, "Клик по кнопке с динамическим ID не должен вызывать ошибку.");
    }

    // 4. Class Attribute
    @Test
    void classAttributeTest() {
        driver.get(BASE_URL + "/classattr");
        WebElement blueButton = driver.findElement(By.xpath("//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-primary ')]"));
        blueButton.click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        alert.accept();
        assertTrue(alertText.contains("primary"), "Текст алерта должен содержать 'primary'.");
    }

    // 5. Hidden Layers
    @Test
    void hiddenLayersTest() {
        driver.get(BASE_URL + "/hiddenlayers");
        WebElement greenButton = driver.findElement(By.cssSelector("#greenButton"));
        greenButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("blueButton")));
        assertThrows(ElementClickInterceptedException.class, greenButton::click,
                "Второй клик по зеленой кнопке должен быть перехвачен другим элементом.");
    }

    // 6. Load Delay
    @Test
    void loadDelayTest() {
        driver.get(BASE_URL + "/loaddelay");
        WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn-primary")));
        assertTrue(button.isDisplayed(), "Кнопка должна быть видимой после задержки.");
    }

    // 7. AJAX Data
    @Test
    void ajaxDataTest() {
        driver.get(BASE_URL + "/ajax");
        driver.findElement(By.cssSelector("#ajaxButton")).click();
        WebElement content = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content p")));
        assertEquals("Data loaded with AJAX get request.", content.getText(), "Текст после AJAX запроса неверный.");
    }

    // 8. Text Input
    @Test
    void textInputTest() {
        driver.get(BASE_URL + "/textinput");
        String newText = "Hello";
        WebElement inputField = driver.findElement(By.cssSelector("#newButtonName"));
        inputField.sendKeys(newText);
        WebElement updatingButton = driver.findElement(By.cssSelector("#updatingButton"));
        updatingButton.click();
        assertEquals(newText, updatingButton.getText(), "Текст на кнопке должен был обновиться.");
    }

    // 9. Scrollbars
    @Test
    void scrollbarsTest() {
        driver.get(BASE_URL + "/scrollbars");
        WebElement hiddenButton = driver.findElement(By.cssSelector("#hidingButton"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hiddenButton);
        assertDoesNotThrow(hiddenButton::click, "Клик по кнопке после скролла не должен вызывать ошибку.");
    }

    // 10. Overlapped Element
    @Test
    void overlappedElementTest() {
        driver.get(BASE_URL + "/overlapped");
        WebElement nameInput = driver.findElement(By.cssSelector("#name"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nameInput);
        String textToEnter = "abc";
        nameInput.sendKeys(textToEnter);
        assertEquals(textToEnter, nameInput.getAttribute("value"), "Значение в поле ввода неверное.");
    }

    // 11. Visibility
    @Test
    void visibilityTest() {
        driver.get(BASE_URL + "/visibility");
        WebElement removedButton = driver.findElement(By.cssSelector("#removedButton"));
        WebElement zeroWidthButton = driver.findElement(By.cssSelector("#zeroWidthButton"));
        WebElement overlappedButton = driver.findElement(By.cssSelector("#overlappedButton"));
        WebElement transparentButton = driver.findElement(By.cssSelector("#transparentButton"));
        WebElement invisibleButton = driver.findElement(By.cssSelector("#invisibleButton"));
        WebElement notdisplayedButton = driver.findElement(By.cssSelector("#notdisplayedButton"));
        WebElement offscreenButton = driver.findElement(By.cssSelector("#offscreenButton"));

        driver.findElement(By.cssSelector("#hideButton")).click();

        wait.until(ExpectedConditions.stalenessOf(removedButton));
        
        assertFalse(zeroWidthButton.isDisplayed(), "Кнопка с нулевой шириной не должна быть видимой.");
        assertFalse(overlappedButton.isDisplayed(), "Перекрытая кнопка не должна быть видимой.");
        assertFalse(transparentButton.isDisplayed(), "Прозрачная кнопка не должна быть видимой.");
        assertFalse(invisibleButton.isDisplayed(), "Кнопка с visibility:hidden не должна быть видимой.");
        assertFalse(notdisplayedButton.isDisplayed(), "Кнопка с display:none не должна быть видимой.");
        assertFalse(offscreenButton.isDisplayed(), "Кнопка за пределами экрана не должна быть видимой.");
        
        assertTrue(driver.findElements(By.cssSelector("#removedButton")).isEmpty(), "Удаленная кнопка не должна присутствовать в DOM.");
    }

    // 12. Click
    @Test
    void clickTest() {
        driver.get(BASE_URL + "/click");
        WebElement button = driver.findElement(By.cssSelector("#badButton"));
        
        Actions actions = new Actions(driver);
        actions.moveToElement(button).click().build().perform();
        
        wait.until(ExpectedConditions.attributeContains(By.cssSelector("#badButton"), "class", "btn-success"));
        
        assertTrue(driver.findElement(By.cssSelector("#badButton")).getAttribute("class").contains("btn-success"), 
            "Класс кнопки должен измениться на 'btn-success'.");
    }

    // 13. Progress Bar
    @Test
    void progressBarTest() {
        driver.get(BASE_URL + "/progressbar");
        WebElement startButton = driver.findElement(By.cssSelector("#startButton"));
        WebElement stopButton = driver.findElement(By.cssSelector("#stopButton"));
        WebElement progressBar = driver.findElement(By.cssSelector("#progressBar"));
        startButton.click();
        wait.until(d -> Integer.parseInt(d.findElement(By.cssSelector("#progressBar")).getAttribute("aria-valuenow")) >= 75);
        stopButton.click();
        int finalValue = Integer.parseInt(progressBar.getAttribute("aria-valuenow"));
        assertTrue(finalValue >= 75, "Значение прогресс-бара должно быть >= 75.");
    }
    
    // 14. Mouse Over
    @Test
    void mouseOverTest() {
        driver.get(BASE_URL + "/mouseover");
        WebElement link = driver.findElement(By.cssSelector(".text-primary"));
        WebElement clickCount = driver.findElement(By.cssSelector("#clickCount"));
        Actions actions = new Actions(driver);
        actions.moveToElement(link).click().click().perform();
        assertEquals("2", clickCount.getText(), "Счетчик кликов должен показывать '2'.");
    }

    // 15. Shadow DOM
    @Test
    void shadowDomTest() {
        driver.get(BASE_URL + "/shadowdom");
        WebElement guidGeneratorHost = driver.findElement(By.tagName("guid-generator"));
        SearchContext shadowRoot = guidGeneratorHost.getShadowRoot();
        WebElement textInput = shadowRoot.findElement(By.cssSelector("#editField"));
        WebElement generateButton = shadowRoot.findElement(By.cssSelector("#buttonGenerate"));
        generateButton.click();
        assertTrue(textInput.getAttribute("value").length() > 0, "Поле ввода в Shadow DOM должно содержать сгенерированный текст.");
    }
}

