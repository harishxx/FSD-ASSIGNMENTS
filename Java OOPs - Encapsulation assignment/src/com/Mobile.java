package com;

public class Mobile
{
    private String brand;
    private int price;

    public void setBrand(String b){
        this.brand=b;
    }

    public void setPrice(int p){
        this.price=p;
    }

    public int getPrice(){
        int gst=this.price*18/100;
        return this.price+gst;
    }
}
