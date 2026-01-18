package com;

public class Policy
{
    private int policyId;
    private int premium;

    public void setPolicyId(int p){
        this.policyId=p;
    }

    public void setPremium(int age){
        if(age<25){
            this.premium=5000;
        }else if(age<40){
            this.premium=3000;
        }else{
            this.premium=2000;
        }
    }

    public int getPremium(){
        return this.premium;
    }
}
