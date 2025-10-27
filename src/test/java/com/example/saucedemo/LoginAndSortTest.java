package com.example.saucedemo;

import com.example.saucedemo.pages.InventoryPage;
import com.example.saucedemo.pages.LoginPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LoginAndSortTest extends BaseTest {

    @Test(priority = 1)
    public void testLoginSuccess() {
        System.out.println("Test: login success");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        // Verifikasi
        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isLoaded(), "Inventory page not loaded after login");
    }

    @Test(priority = 2)
    public void testSortAtoZ() {
        System.out.println("Test: sort products A->Z");
        // Reuse login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isLoaded(), "Inventory page not loaded");

        inv.selectSortAtoZ();

        List<WebElement> elems = inv.getProductNameElements();
        List<String> actual = new ArrayList<>();
        for (WebElement e : elems) {
            actual.add(e.getText().trim());
        }

        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        Assert.assertEquals(actual, expected, "Products are not sorted A->Z");
    }
}
