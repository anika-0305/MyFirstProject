package ge.Tbc.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OffersPage {
    public Locator readMoreButton, mastercard, resultEmptyState, filterBtn, offerCards;

    public OffersPage(Page page) {
        this.readMoreButton = page.locator(".primary .ng-star-inserted").nth(0);
        this.mastercard = page.getByText("მასტერქარდი").nth(0);
        this.resultEmptyState = page.locator(".offers__empty-state-title");
        this.filterBtn = page.locator(".filter__button.ng-star-inserted").nth(1);
        this.offerCards = page.locator(".tbcx-pw-card");
    }
}
