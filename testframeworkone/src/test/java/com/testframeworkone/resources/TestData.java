package com.testframeworkone.resources;

import org.testng.annotations.DataProvider;

import java.util.HashMap;

public class TestData {

    @DataProvider(name = "getData")
    public Object[][] getData() {
        HashMap<String, String> map1 = new HashMap<>();
        map1.put("email", "raza12101@gmail.com");
        map1.put("password", "Raza@123");
        map1.put("product", "ZARA COAT 3");

        HashMap<String, String> map2 = new HashMap<>();
        map2.put("email", "anshika@gmail.com");
        map2.put("password", "Iamking@000");
        map2.put("product", "ADIDAS ORIGINAL");

        return new Object[][]{{map1}, {map2}};
    }
}
