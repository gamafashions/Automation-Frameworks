package PageObjectManager;

import PageObjects.LoginPage;


public class PageManager {
	// define a page object manager class as Singleton class
	private static ThreadLocal<PageManager> instance = ThreadLocal.withInitial(PageManager::new);

    public LoginPage loginPage;

    private PageManager() {
        loginPage = new LoginPage();
    }

    public static PageManager getInstance() {
        return instance.get();
    }
	
	
}
