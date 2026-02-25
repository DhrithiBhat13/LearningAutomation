package Pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private Page page;
    private final String timelink="//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name']";

    public HomePage(Page page){
        this.page=page;
    }
    public void clickTimeLink(){
        page.click(timelink);
    }
}
