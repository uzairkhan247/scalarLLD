package DesignPatterns.Factory.components.Button;

public class WindowsButton implements Button{
    @Override
    public void clickButton() {
        System.out.println("Clicking windows button");
    }
}
