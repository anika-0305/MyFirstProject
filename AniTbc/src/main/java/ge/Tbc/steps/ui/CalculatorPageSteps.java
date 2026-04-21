package ge.Tbc.steps.ui;

import com.microsoft.playwright.Page;
import ge.Tbc.pages.CalculatorPage;


public class CalculatorPageSteps extends CalculatorPage {
    private final Page page;

    public CalculatorPageSteps(Page page) {
        super(page);
        this.page = page;
    }

    public CalculatorPageSteps enterAmount(String value) {
        amountInput.fill(value);
        return this;
    }

    public CalculatorPageSteps enterMonthValue(String value) {
        monthInput.fill(value);
        return this;
    }

    public CalculatorPageSteps verifyResultDisplayed() {
        resultElement.isVisible();
        return this;
    }

    public String getIncrementalValue() {
        return resultElement.textContent();
    }
}
