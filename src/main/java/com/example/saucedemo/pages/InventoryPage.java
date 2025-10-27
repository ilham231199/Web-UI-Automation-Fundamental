package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private By inventoryContainer = By.id("inventory_container");
    private By productNames = By.className("inventory_item_name");
    private By sortDropdown = By.className("product_sort_container");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded() {
        return driver.findElement(inventoryContainer).isDisplayed();
    }

    public void selectSortAtoZ() {
        WebElement dropdown = driver.findElement(sortDropdown);
        dropdown.click();
        driver.findElement(By.cssSelector("option[value='az']")).click();
    }

    public List<WebElement> getProductNameElements() {
        return driver.findElements(productNames);
    }
}
