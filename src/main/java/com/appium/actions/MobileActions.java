package com.appium.actions;

import com.appium.driver.DriverManager;
import org.openqa.selenium.interactions.Pause;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.remote.SupportsContextSwitching;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.Set;

public class MobileActions {

    private static AppiumDriver driver() {
        return DriverManager.getDriver();
    }

    // =========================
    // WAIT METHODS
    // =========================

    private static SupportsContextSwitching contextDriver() {
        return (SupportsContextSwitching) DriverManager.getDriver();
    }

    public static WebElement waitForVisible(By locator, int seconds) {
        return new WebDriverWait(driver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator, int seconds) {
        return new WebDriverWait(driver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForInvisibility(By locator, int seconds) {
        return new WebDriverWait(driver(), Duration.ofSeconds(seconds))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static void waitAndClick(By locator, int seconds) {
        waitForClickable(locator, seconds).click();
    }

    public static void waitAndType(By locator, String text, int seconds) {
        WebElement element = waitForVisible(locator, seconds);
        element.clear();
        element.sendKeys(text);
    }

    // =========================
    // GESTURE METHODS
    // =========================

    public static void tap(WebElement element) {
        Point point = element.getLocation();

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                point.getX(),
                point.getY()
        ));

        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver().perform(Collections.singletonList(tap));
    }

    public static void swipe(int startX, int startY, int endX, int endY) {

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY
        ));

        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(700),
                PointerInput.Origin.viewport(),
                endX,
                endY
        ));

        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver().perform(Collections.singletonList(swipe));
    }

    public static void scrollDown() {
        Dimension size = driver().manage().window().getSize();

        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);

        int endX = size.width / 2;
        int endY = (int) (size.height * 0.2);

        swipe(startX, startY, endX, endY);
    }

    public static void longPress(WebElement element) {
        Point point = element.getLocation();

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);

        longPress.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                point.getX(),
                point.getY()
        ));

        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new Pause(finger, Duration.ofSeconds(2)));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver().perform(Collections.singletonList(longPress));
    }

    // =========================
    // TOAST METHODS
    // =========================

    public static String getToastMessage() {
        try {
            WebElement toast = driver().findElement(
                    AppiumBy.xpath("//android.widget.Toast")
            );
            return toast.getAttribute("name");
        } catch (Exception e) {
            return "Toast not found";
        }
    }

    // =========================
    // CONTEXT METHODS
    // =========================

    public static void switchToNative() {
        contextDriver().context("NATIVE_APP");
    }

    public static void switchToWebView() {
        Set<String> contexts = contextDriver().getContextHandles();

        for (String context : contexts) {
            if (context.contains("WEBVIEW")) {
                contextDriver().context(context);
                break;
            }
        }
    }

    public static void printContexts() {
        Set<String> contexts = contextDriver().getContextHandles();

        for (String context : contexts) {
            System.out.println(context);
        }
    }
}