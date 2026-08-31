package tests;

import com.codeborne.selenide.Condition;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

@Epic("Web UI Testing")
@Feature("Google Search")
public class GoogleSearchTest {

    @Test
    @Story("Поиск информации в Google")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка поиска информации через поисковую систему Google")
    void googleSearchTest() {

        openGoogle();

        enterSearchQuery("Selenide");

        checkSearchResults();
    }

    @Step("Открыть Google")
    private void openGoogle() {
        open("https://www.google.com");
    }

    @Step("Ввести поисковый запрос: {query}")
    private void enterSearchQuery(String query) {
        $("[name='q']")
                .setValue(query)
                .pressEnter();
    }

    @Step("Проверить результаты поиска")
    private void checkSearchResults() {
        $("body")
                .shouldHave(Condition.text("Selenide"));
    }
}
