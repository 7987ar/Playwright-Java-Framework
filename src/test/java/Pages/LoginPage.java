package Pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    // Constructor
    public LoginPage(Page page) {
        this.page = page;
    }

    // Locators
    private String username = "#user-name";
    private String password = "#password";
    private String loginBtn = "#login-button";

    // Actions
    public void login(String user, String pass) {
        page.fill(username, user);
        page.fill(password, pass);
        page.click(loginBtn);
    }
}

//Page Object Model is a design pattern where we separate UI locators and actions into a separate class to improve maintainability and reusability.