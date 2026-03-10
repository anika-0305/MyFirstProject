package ge.Tbc.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {
    public Locator personalButton, consumerButton, moneyTransfersButton, offersButton;


    public HomePage(Page page) {

        this.personalButton = page.getByText("ჩემთვის").nth(0);
        this.consumerButton = page.getByText("სამომხმარებლო").nth(0);
        this.moneyTransfersButton = page.getByText("ფულადი გზავნილები").nth(0);
        this.offersButton = page.getByText("შეთავაზებები").nth(0);
    }
}
