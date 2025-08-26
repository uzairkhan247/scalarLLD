package DesignPatterns.Factory;

import DesignPatterns.Factory.components.Button.Button;
import DesignPatterns.Factory.components.Button.WindowsButton;
import DesignPatterns.Factory.components.Menu.Menu;
import DesignPatterns.Factory.components.Menu.WindowsMenu;

public class WindowsUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Menu createMenu() {
        return new WindowsMenu();
    }
}
