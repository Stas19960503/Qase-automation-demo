package tests;

import org.junit.jupiter.api.Test;
import pages.SignInPage;

public class PrivacyAcceptTest extends BaseTest {

    @Test
    void clickAcceptOnPrivacyPopup() {
        new SignInPage()
                .openPage()
                .acceptPrivacy();
    }
}
