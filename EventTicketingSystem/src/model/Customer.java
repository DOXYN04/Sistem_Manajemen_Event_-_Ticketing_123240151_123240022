package model;

public class Customer extends User {

    @Override
    public void dashboard() {
        System.out.println("Dashboard Customer");
    }
}