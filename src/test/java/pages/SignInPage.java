package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;
import static helpers.TestDataLoader.get;

public class SignInPage extends BasePage {

    // --- Локаторы страницы входа ---
    private final SelenideElement QASE_LOGO =
            $x("//h1[text()='Login to your account']/preceding-sibling::div//*[name()='svg']");
    private final SelenideElement LOGIN_TITLE =
            $x("//h1[text()='Login to your account']");
    private final SelenideElement GOOGLE_ICON =
            $("a[href*='google'] svg");
    private final SelenideElement SSO_KEY_ICON =
            $("a[href*='sso/login'] svg[data-icon='key']");

    private final SelenideElement EMAIL_INPUT =
            $("input[name='email']");
    private final SelenideElement PASSWORD_INPUT =
            $("input[name='password']");
    private final SelenideElement SIGN_IN_BUTTON =
            $x("//button[@type='submit' and .//span[normalize-space()='Sign In']]");

    private final SelenideElement SHOW_PASSWORD_BUTTON =
            $("button[title='Show password']");
    private final SelenideElement HIDE_PASSWORD_BUTTON =
            $("button[title='Hide password']");
    private final SelenideElement REMEMBER_ME_CHECKBOX =
            $x("//label[.//span[text()='Remember me']]");
    private final SelenideElement REMEMBER_ME_CHECKED =
            $("input[name='remember']:checked");
    private final SelenideElement REMEMBER_ME_UNCHECKED =
            $("input[name='remember']:not(:checked)");

    private final SelenideElement OR_DIVIDER =
            $x("//form//div[normalize-space()='or']");
    private final SelenideElement GOOGLE_LOGIN_BUTTON =
            $("a[href*='oauth/link/google']");
    private final SelenideElement SSO_LOGIN_BUTTON =
            $("a[href*='/sso/login']");

    private final SelenideElement NO_ACCOUNT_TEXT =
            $x("//form/following-sibling::p");
    private final SelenideElement CREATE_ACCOUNT_LINK =
            $x("//p/a[normalize-space()='Create an account']");

    // --- Хост Shadow DOM для Privacy Settings ---
    private final SelenideElement PRIVACY_SHADOW_HOST = $("#usercentrics-root");

    // --- Открытие страницы ---
    public SignInPage openPage() {
        open(get("base.url") + get("base.url.login"));
        return this;
    }

    // --- Нажатие Accept внутри Shadow DOM ---
    public SignInPage acceptPrivacy() {
        // Ждём появления хоста Shadow DOM
        PRIVACY_SHADOW_HOST.shouldBe(Condition.visible, Duration.ofSeconds(10));

        // Кликаем по кнопке Accept внутри Shadow DOM через shadowCss
        $(shadowCss("#accept", "#usercentrics-root"))
                .shouldBe(Condition.clickable, Duration.ofSeconds(10))
                .click();

        // Ждём, пока окно Privacy Settings исчезнет
        PRIVACY_SHADOW_HOST.shouldNot(Condition.visible, Duration.ofSeconds(10));
        return this;
    }

    // --- Основные действия ---
    public SignInPage setEmail(String email) {
        EMAIL_INPUT.setValue(email);
        return this;
    }

    public SignInPage setPassword(String password) {
        PASSWORD_INPUT.setValue(password);
        return this;
    }

    public void clickSignIn() {
        SIGN_IN_BUTTON.shouldBe(Condition.clickable, Duration.ofSeconds(5));
        SIGN_IN_BUTTON.click();
    }

    // --- Пароль ---
    public SignInPage clickShowPassword() {
        SHOW_PASSWORD_BUTTON.click();
        return this;
    }

    public SignInPage clickHidePassword() {
        HIDE_PASSWORD_BUTTON.click();
        return this;
    }

    // --- Remember me ---
    public SignInPage clickRememberMe() {
        REMEMBER_ME_CHECKBOX.click();
        return this;
    }

    public SignInPage shouldRememberMeBeChecked() {
        REMEMBER_ME_CHECKED.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldRememberMeBeUnchecked() {
        REMEMBER_ME_UNCHECKED.shouldBe(Condition.visible);
        return this;
    }

    // --- Сторонние провайдеры ---
    public SignInPage clickGoogleLogin() {
        GOOGLE_LOGIN_BUTTON.click();
        return this;
    }

    public SignInPage clickSsoLogin() {
        SSO_LOGIN_BUTTON.click();
        return this;
    }

    // --- Переход к регистрации ---
    public void clickCreateAccount() {
        CREATE_ACCOUNT_LINK.click();
    }

    // --- Проверки видимости ---
    public SignInPage shouldHaveLoginTitle() {
        LOGIN_TITLE.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldHaveQaseLogo() {
        QASE_LOGO.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldHaveGoogleIcon() {
        GOOGLE_ICON.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldHaveSsoKeyIcon() {
        SSO_KEY_ICON.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldHaveOrDivider() {
        OR_DIVIDER.shouldBe(Condition.visible);
        return this;
    }

    public SignInPage shouldHaveNoAccountText() {
        NO_ACCOUNT_TEXT.shouldBe(Condition.visible);
        return this;
    }
}
