package DesignPatterns.Factory;

import DesignPatterns.Factory.components.Button.Button;
import DesignPatterns.Factory.components.Menu.Menu;

public interface UIFactory {
    Button createButton();
    Menu createMenu();
}
