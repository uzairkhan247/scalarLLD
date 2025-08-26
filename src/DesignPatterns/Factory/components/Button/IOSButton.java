package DesignPatterns.Factory.components.Button;

public class IOSButton implements Button{
    @Override
    public void clickButton() {
        System.out.println("Clicking Ios Button");
    }
}
