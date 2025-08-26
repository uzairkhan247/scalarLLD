package DesignPatterns.Factory;

import DesignPatterns.Factory.components.Button.Button;
import DesignPatterns.Factory.components.Button.IOSButton;
import DesignPatterns.Factory.components.Menu.IOSMenu;
import DesignPatterns.Factory.components.Menu.Menu;

public class IOSUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new IOSButton();
    }

    @Override
    public Menu createMenu() {
        return new IOSMenu();
    }
}
