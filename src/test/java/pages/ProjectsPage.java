package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.visible;

public class ProjectsPage extends BasePage {

    private final SelenideElement PROJECTS_TITLE = $x("//h1[text()='Projects']");

    public ProjectsPage shouldBeVisible() {
        PROJECTS_TITLE.shouldBe(visible);
        return this;
    }
}
