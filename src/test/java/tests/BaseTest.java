package tests;

import com.codeborne.selenide.Configuration;
import helpers.TestDataLoader;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    public static void setUp() {
        Configuration.baseUrl = TestDataLoader.get("base.url");
        Configuration.browserSize = TestDataLoader.get("base.browserSize");
    }
}
