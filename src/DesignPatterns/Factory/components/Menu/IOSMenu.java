package DesignPatterns.Factory.components.Menu;

public class IOSMenu implements Menu{
    @Override
    public void showMenu() {
        System.out.println("Show IOS Menu");
    }
}
