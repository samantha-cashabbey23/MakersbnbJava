package com.makers.makersbnb;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import javax.swing.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class LandingPageTest {
    static Playwright playwright;
    static Browser browser;
    BrowserContext context;
    Page page;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @AfterAll
    static void closeBrowser() {
        playwright.close();
    }

    @BeforeEach
    void createContextAndPage() {
        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    void closeContext() {
        context.close();
    }

    @Test
    public void usersAreWelcomedToTheApp() {
        page.navigate("http://localhost:8080");
        Locator pageh1 = page.locator("h1");
        Locator pageh3 = page.locator("h3");
        assertThat(pageh1).containsText("Welcome to MakersBnB!");
        assertThat(pageh3).containsText( " 3 spaces are waiting to be discovered");
    }

    @Test
    public void emailAddressShownToUsers() {
        page.navigate("http://localhost:8080/contactus");
        Locator pageBody = page.locator("body");
        assertThat(pageBody).containsText("info@makers.com");
    }
    @Test
    public void listOfTeamMembersVisible() {
        page.navigate("http://localhost:8080/team");
        Locator pageBody = page.locator("body");
        assertThat(pageBody).containsText("Our Team");
        assertThat(pageBody).containsText("Our Team");
    }
    @Test
    public void listofbookingsvisibleonlanding() {
        page.navigate("http://localhost:8080");
        Locator pageh2 = page.locator("h2");
        assertThat(pageh2).containsText("123 bookings were made last week");
    }
    @Test
    public void termsofconditionpagemessage() {
        page.navigate("http://localhost:8080/termsandconditions");
        Locator pagebody = page.locator("body");
        assertThat(pagebody).containsText("Coming Soon! In the meantime, please behave yourselves.");
    }
    @Test
    public void userseeslistofallspaces(){
        page.navigate("http://localhost:8080/spaces");
        Locator pagebody = page.locator("body");
        assertThat(pagebody).containsText("Nature");
        assertThat(pagebody).containsText("Sea");
        assertThat(pagebody).containsText("Sand");
    }
    @Test
    public void addnewteammembers(){
        page.navigate("http://localhost:8080/team/new");
        System.out.println(page.url());
        Locator pageh1 = page.locator("h1");
        assertThat(pageh1).containsText("Add a new staff member");
    }





}
