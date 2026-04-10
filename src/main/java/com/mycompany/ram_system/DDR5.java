package com.mycompany.ram_system;


public class DDR5 extends Ram {
    double Bus;

    public DDR5(String CompanyName) {
        super(CompanyName);
    }
   public DDR5(String CompanyName , double bus) {
        super(CompanyName);
        if(bus>=4800 || bus<=8800){
            Bus=bus;
        }
        else {
            System.out.println("NOT DDR5");
        }
    }
   public double getBus(){
       return Bus;
   }
   
}
