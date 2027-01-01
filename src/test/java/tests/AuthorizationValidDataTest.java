package tests;

import org.junit.jupiter.api.Test;
import pages.ProjectsPage;
import pages.SignInPage;

import static helpers.TestDataLoader.get;

public class AuthorizationValidDataTest extends BaseTest {

    @Test
    void authorizationWithValidData() {
        new SignInPage()
                .openPage()
                .acceptPrivacy()
                .setEmail(get("user.login"))
                .setPassword(get("user.password"))
                .clickSignIn();

        new ProjectsPage().shouldBeVisible();
    }
}
