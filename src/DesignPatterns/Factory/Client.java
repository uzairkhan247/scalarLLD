package DesignPatterns.Factory;

import DesignPatterns.Factory.components.Button.Button;
import DesignPatterns.Factory.components.Menu.Menu;

public class Client {
    public static void main(String[] args){
        Flutter flutter = new Flutter();
        UIFactory uiFactory = flutter.getUIFactory(SupportedPlatforms.IOS);
        Button button = uiFactory.createButton();

        Menu menu = uiFactory.createMenu();

        button.clickButton();
        menu.showMenu();
    }
}
