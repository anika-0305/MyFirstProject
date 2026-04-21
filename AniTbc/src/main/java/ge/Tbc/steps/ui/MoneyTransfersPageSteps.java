package ge.Tbc.steps.ui;

import com.microsoft.playwright.Page;
import ge.Tbc.pages.MoneyTransfersPage;


public class MoneyTransfersPageSteps extends MoneyTransfersPage {
    private final Page page;

    public MoneyTransfersPageSteps(Page page) {
        super(page);
        this.page = page;
    }

    public MoneyTransfersPageSteps clickRemittanceFreeCalculationButton() {
        remittanceFreeCalculationButton.isVisible();
        remittanceFreeCalculationButton.click();
        return this;
    }

    public MoneyTransfersPageSteps enterAmount(String value) {
        amountInput.fill(value);
        return this;
    }

    public MoneyTransfersPageSteps clickfirstDropdown() {
        firstDropdown.isVisible();
        firstDropdown.click();
        return this;

    }

        public MoneyTransfersPageSteps clickSelectCurrency() {
            firstDropdown.isVisible();
            firstDropdown.click();
            return this;

        }

    public MoneyTransfersPageSteps clickSecondDropdown() {
        secondDropDown.isVisible();
        secondDropDown.click();
        return this;

    }

    public MoneyTransfersPageSteps clickSelectCountry() {
        selectCountry.isVisible();
        selectCountry.click();
        return this;

    }

    public MoneyTransfersPageSteps verifyResultDisplayed() {
        resultElement.isVisible();
        return this;
    }

}


//
//public class BlogPageSteps {
//    private final BlogPage blogPage;
//    private List<String> uiMenuNames;
//
//    public BlogPageSteps(Page page) {
//        this.blogPage = new BlogPage(page);
//    }
//
//    public BlogPageSteps navigateToBlogPage() {
//        blogPage.navigate();
//        return this;
//    }
//
//    public BlogPageSteps getMenuTabs(){
//        blogPage.tabItems.first().waitFor();
//        uiMenuNames = blogPage.tabItems.allInnerTexts();
//        return this;
//    }
//
//    public BlogPageSteps assertMenuNamesMatch(List<String> menuNames){
//        uiMenuNames.remove(0);
//        Assert.assertEquals(uiMenuNames, menuNames);
//        return this;
//    }
//}

