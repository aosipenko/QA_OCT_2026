package org.prog.session14.cucumber.enums;

import lombok.Getter;
import org.openqa.selenium.By;

public enum GooglePageElements {
    SEARCH_BAR(By.name("q"), "asdasd"), //
    COOKIES_BUTTON_ACCEPT(By.xpath("//button"), "asdasdasd"),
    COOKIES_BUTTON_DECLINE(By.xpath("//button"), "asdasdjhagsdjhgasdg"),
    COOKIES_LINK(By.xpath("//a"), "asdhkgajsg");

    @Getter
    private By selector;
    @Getter
    private String s;

    GooglePageElements(By selector, String s) {
        this.selector = selector;
    }
}
