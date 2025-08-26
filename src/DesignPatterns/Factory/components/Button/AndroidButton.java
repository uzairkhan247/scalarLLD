package DesignPatterns.Factory.components.Button;

public class AndroidButton implements Button{

    @Override
    public void clickButton() {
        System.out.println("Clicking android button");
    }
}
