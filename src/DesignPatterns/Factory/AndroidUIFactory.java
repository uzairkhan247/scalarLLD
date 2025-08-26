package DesignPatterns.Factory;

import DesignPatterns.Factory.components.Button.AndroidButton;
import DesignPatterns.Factory.components.Button.Button;
import DesignPatterns.Factory.components.Menu.AndroidMenu;
import DesignPatterns.Factory.components.Menu.Menu;

public class AndroidUIFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new AndroidButton();
    }

    @Override
    public Menu createMenu() {
        return new AndroidMenu();
    }
}
