package com.mycompany.ram_system;


public class DDR4 extends Ram {
    double Bus;

    public DDR4(String CompanyName) {
        super(CompanyName);
    }
   public DDR4(String CompanyName , double bus) {
        super(CompanyName);
        if(bus>=2400 || bus<=4400){
            Bus=bus;
        }
        else {
            System.out.println("NOT DDR4");
        }
    }
   public double getBus(){
       return Bus;
   }
   
}
