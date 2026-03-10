package ge.Tbc.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoanPage {
    public Locator termsButton, applyButton;

    public LoanPage(Page page) {

        this.termsButton = page.locator(".primary.size-l").nth(0);
        this.applyButton = page.locator(".primary.size-l").nth(0);

    }
}
