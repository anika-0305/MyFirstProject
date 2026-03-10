package ge.Tbc.steps;

import com.microsoft.playwright.Page;
import ge.Tbc.pages.LoanPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class LoanPageSteps extends LoanPage {
    private final Page page;

    public LoanPageSteps(Page page) {
        super(page);
        this.page = page;
    }

    public LoanPageSteps clickTermsButton() {
        termsButton.isVisible();
        termsButton.click();
        return this;
    }

    public LoanPageSteps clickApplyButton() {
        applyButton.isVisible();
        applyButton.click();
        return this;
    }

//    public LoanPageSteps assert.....() {
//        .....isVisible();
//        assertThat(....).containsURL("tbccredit.ge");
//        return this;
//    }

}